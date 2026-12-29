import io
import contextlib
import os
from pathlib import Path
from tempfile import TemporaryDirectory
import unittest
from unittest.mock import patch

with patch.dict(os.environ, {"OPENAI_API_KEY": "teste"}):
    import coding_agent_from_scratch as agent


class SafeModeTest(unittest.TestCase):
    def setUp(self):
        sandbox = TemporaryDirectory()
        self.addCleanup(sandbox.cleanup)
        original = Path.cwd()
        root = Path(sandbox.name) / "projeto"
        root.mkdir()
        os.chdir(root)
        self.addCleanup(os.chdir, original)
        self.enter_safe = patch.object(agent, "SAFE_MODE", True)
        self.enter_safe.start()
        self.addCleanup(self.enter_safe.stop)

    def test_paths_and_links(self):
        Path("atalho").symlink_to("..", target_is_directory=True)
        for name in ("../fora", "atalho/fora", ".env", "secret.pem"):
            with self.subTest(name=name), self.assertRaises(PermissionError):
                agent.resolve_abs_path(name)

    @patch("builtins.input", return_value="n")
    def test_denial(self, _input):
        self.assertEqual(agent.edit_file_tool("arquivo", "", "texto"), {"action": "denied"})
        self.assertFalse(Path("arquivo").exists())

    def test_round_limit(self):
        with patch.object(agent, "execute_llm_call", return_value='tool: list_files({"path":"."})') as model:
            with patch("builtins.input", side_effect=["listar", EOFError()]):
                agent.run_coding_agent_loop()
        self.assertEqual(model.call_count, agent.MAX_ROUNDS)

    def test_protected_symlink_and_listing(self):
        Path("config.txt").write_text("DADO_FICTICIO")
        for name in (".env", "chave.pem", "private.key"):
            Path(name).symlink_to("config.txt")
            with self.subTest(name=name), self.assertRaises(PermissionError):
                agent.read_file_tool(name)
        names = [x["filename"] for x in agent.list_files_tool(".")["files"]]
        self.assertEqual(names, ["config.txt"])

    def test_approved_write_preview(self):
        out = io.StringIO()
        with patch("builtins.input", return_value="s"), contextlib.redirect_stdout(out):
            agent.edit_file_tool("allowed.txt", "", "conteudo")
        self.assertEqual(Path("allowed.txt").read_text(), "conteudo")
        self.assertIn("conteudo", out.getvalue())
        self.assertEqual(agent.read_file_tool("allowed.txt")["content"], "conteudo")

    def test_unknown_tool_and_logs(self):
        err = io.StringIO()
        Path("allowed.txt").write_text("DADO_FICTICIO")
        replies = ['tool: unknown({})', 'tool: read_file({"filename":"allowed.txt"})', "pronto"]
        with patch.object(agent, "execute_llm_call", side_effect=replies) as model:
            with patch("builtins.input", side_effect=["teste", EOFError()]):
                with contextlib.redirect_stderr(err):
                    agent.run_coding_agent_loop()
        self.assertEqual(model.call_count, 3)
        self.assertIn("falha", err.getvalue())
        self.assertIn("concluída", err.getvalue())
        self.assertNotIn("DADO_FICTICIO", err.getvalue())
        self.assertNotIn("allowed.txt", err.getvalue())

    def test_multiple_tools_are_bounded(self):
        calls = "\n".join('tool: list_files({})' for _ in range(25))
        with patch.object(agent, "execute_llm_call", return_value=calls) as model:
            with patch.object(agent, "list_files_tool", wraps=agent.list_files_tool):
                with patch.dict(agent.TOOL_REGISTRY, {"list_files": unittest.mock.Mock(return_value={})}) as registry:
                    with patch("builtins.input", side_effect=["listar", EOFError()]):
                        agent.run_coding_agent_loop()
                    self.assertEqual(registry["list_files"].call_count, 20)
        self.assertEqual(model.call_count, 1)
