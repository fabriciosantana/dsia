# Coding Agent em Python

Exemplo do encontro 1 sobre a anatomia de um agente de código. O [script](coding_agent_from_scratch.py) usa a API Responses da OpenAI e executa três ferramentas locais. A [versão Java](../coding-agent-java/README.md) também oferece a opção de usar o Ollama.

## Instalação

Use Python 3.10 ou superior da série 3 e Poetry 2 ou superior. A partir da raiz do repositório, execute

```bash
cd lectures/coding-agent-python
poetry install
```

O Poetry usa as versões registradas em `poetry.lock`. As dependências diretas são `openai` e `python-dotenv`.

## Execução

**O agente pode ler e sobrescrever arquivos sem confirmação em qualquer caminho permitido pelo sistema operacional.** O histórico enviado à OpenAI inclui o conteúdo dos arquivos lidos. Para a aula, use um ambiente isolado com dados fictícios e sem acesso a arquivos sensíveis.

Defina `OPENAI_API_KEY` no ambiente ou em um arquivo `.env` local. O Git ignora o arquivo, mas o agente consegue lê-lo. Prefira configurar a chave no ambiente. No Bash, estes comandos permitem digitá-la sem exibi-la nem gravá-la no histórico do terminal.

```bash
read -rs -p 'Chave da OpenAI: ' OPENAI_API_KEY
echo
export OPENAI_API_KEY
poetry run python coding_agent_from_scratch.py
```

O modelo `gpt-5.6-terra` está definido em `execute_llm_call()`. Verifique se sua conta tem acesso a ele antes da aula. As chamadas podem gerar custos. Encerre com Ctrl+C ou fim de entrada.

## Como acompanhar o ciclo

1. Peça “Liste os arquivos do diretório atual”. Observe se a resposta contém `tool: list_files({"path":"."})`.
2. Localize a função chamada em `TOOL_REGISTRY`. O agente usa `inspect` para incluir as descrições e assinaturas das ferramentas nas instruções do modelo.
3. Acompanhe como `extract_tool_invocations()` identifica a chamada e como `run_coding_agent_loop()` executa a ferramenta e acrescenta `tool_result(...)` ao histórico.
4. Compare a resposta final com a listagem real. O ciclo continua enquanto o modelo solicitar ferramentas, sem limite de rodadas.

As demais ferramentas são `read_file`, que lê o arquivo inteiro, e `edit_file`, que substitui a primeira ocorrência literal. Se `old_str` estiver vazio ou ausente, a edição cria ou sobrescreve o arquivo inteiro.


## Comparação dos modos

Use `poetry run python coding_agent_from_scratch.py` para a demonstração mínima e `poetry run python coding_agent_from_scratch.py --safe` para ativar os controles.

| Valor | Modo mínimo | Modo seguro |
|---|---|---|
| Autoridade humana | Escrita automática | Confirmação no terminal |
| Safety, security e privacidade | Caminhos livres | Diretório atual como limite, bloqueio de caminhos ocultos e arquivos .pem/.key |
| Execução confiável | Rodadas livres | Até 20 consultas e 20 ferramentas por turno, registro de ferramentas e resultados em stderr |
| Ampliação de capacidades | Automação direta | A pessoa pode recusar uma alteração |
| Adaptabilidade | Demonstração da anatomia | Controles opcionais por sessão |

**Exercício.** Em uma pasta descartável, peça a criação de um arquivo e recuse a escrita. Depois tente ler um arquivo fictício em uma pasta irmã. Explique qual risco cada controle mitigou e confira o efeito no sistema de arquivos. Um arquivo permitido ainda pode conter dados sensíveis enviados ao provedor. Use isolamento do sistema operacional para conter processos concorrentes e acessos além das ferramentas do agente.


O modo seguro apresenta a operação e até 400 caracteres do conteúdo resultante antes da aprovação. A listagem omite caminhos bloqueados. São bloqueados componentes ocultos, extensões .pem e .key e os nomes credentials.json, id_rsa, id_ed25519, token.txt e secret.txt. Arquivos com outros nomes podem conter credenciais. O log em stderr registra o nome conhecido da ferramenta e o estado da operação, sem argumentos ou conteúdo. Ferramentas inválidas e operações bloqueadas são devolvidas ao modelo como erro genérico.
