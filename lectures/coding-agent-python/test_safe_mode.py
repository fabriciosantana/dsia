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
