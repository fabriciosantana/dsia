# Coding Agent em Java

Portabilidade de [coding_agent_from_scratch.py](../coding-agent-python/coding_agent_from_scratch.py) para o encontro 1, sobre a anatomia do agente.

## Execução

**O agente grava sem confirmação em qualquer caminho permitido pelo sistema operacional.** Para a aula, use um ambiente isolado e descartável com arquivos fictícios. Uma pasta separada por si só não impede acesso aos demais arquivos.

Use JDK 25 ou superior e Maven 3.9+. A partir da raiz do repositório, execute

```sh
cd lectures/coding-agent-java
mvn clean verify
```

### Ollama local

```sh
java -jar target/coding-agent.jar ollama
```

O cliente usa a [API de chat do Ollama](https://docs.ollama.com/api/chat) em `http://localhost:11434/api/chat` e o modelo `bonsai-2:4b`. Dispensa `OPENAI_API_KEY`. Para trocar o modelo, defina `OLLAMA_MODEL` com um nome de `ollama list`. O modelo precisa seguir o protocolo textual das ferramentas. Confira se aparece a linha `tool:` antes de confiar na resposta sobre arquivos.

### OpenAI

```sh
java -jar target/coding-agent.jar openai
```

Sem argumento, o programa também seleciona a OpenAI. Defina `OPENAI_API_KEY` no ambiente. Use `OPENAI_MODEL` para substituir o padrão `gpt-5.6-terra`, herdado do Python. O programa lê as variáveis com `System.getenv()`. Os testes usam modelos simulados e um servidor HTTP temporário, sem credenciais.

### Demonstração

Para uma demonstração, peça “Crie saudacao.txt com o texto Olá, leia o arquivo e confirme o conteúdo”. Observe as chamadas e confira o conteúdo do arquivo criado. Encerre com Ctrl+C ou fim de entrada.

## Diagramas UML

- [Diagrama de classes](doc/classes.svg) · [Fonte PlantUML](doc/classes.puml) — relações entre o agente, os clientes dos modelos e as ferramentas.
- [Diagrama de sequência](doc/sequencia.svg) · [Fonte PlantUML](doc/sequencia.puml) — fluxo de sucesso de um pedido de listagem, da seleção do provedor à resposta final. O nome do arquivo é ilustrativo.

Para atualizar as imagens a partir de `lectures/coding-agent`, execute `plantuml -tsvg doc/*.puml`.

## Como acompanhar o ciclo

1. `Main` conecta o terminal, o modelo e as ferramentas.
2. `CodingAgent` monta as instruções a partir dos objetos `Tool` e mantém o histórico em memória. A interface `LanguageModel` permite alternar entre `OpenAiClient`, `OllamaClient` e modelos simulados.
3. `ToolCall` interpreta linhas como `tool: read_file({"filename":"saudacao.txt"})`. JSON inválido é ignorado. Quando há chamadas válidas, o agente exibe e registra apenas essas chamadas, descartando comentários do modelo até receber o resultado das ferramentas.
4. `FileTools` implementa leitura, listagem e edição. A edição substitui a primeira ocorrência literal. Um `old_str` vazio cria ou sobrescreve o arquivo. O agente envia cada resultado como `tool_result(...)` e consulta o modelo novamente.

## Comportamento e privacidade

- Caminhos relativos partem do diretório de execução. As ferramentas aceitam caminhos absolutos, `..`, `~` e `~/`, seguem links simbólicos e podem acessar `.env` e `.git`.
- O caminho padrão é `.`. Se omitidos, `old_str` e `new_str` valem texto vazio. Uma chamada de edição com apenas o caminho pode esvaziar um arquivo existente.
- O ciclo continua enquanto o modelo solicitar ferramentas. Uma ferramenta desconhecida ou falha de entrada e saída encerra a execução. Use Ctrl+C para interromper um ciclo longo.
- Chamadas à OpenAI podem gerar custos. O histórico enviado ao provedor selecionado inclui caminhos, listagens e o conteúdo integral dos arquivos lidos.


## Comparação dos modos

Use `java -jar target/coding-agent.jar ollama` para a demonstração mínima e `java -jar target/coding-agent.jar ollama --safe` para ativar os controles.

| Valor | Modo mínimo | Modo seguro |
|---|---|---|
| Autoridade humana | Escrita automática | Confirmação no terminal |
| Safety, security e privacidade | Caminhos livres | Diretório atual como limite, bloqueio de caminhos ocultos e arquivos .pem/.key |
| Execução confiável | Rodadas livres | Até 20 consultas e 20 ferramentas por turno, registro de ferramentas e resultados em stderr |
| Ampliação de capacidades | Automação direta | A pessoa pode recusar uma alteração |
| Adaptabilidade | Demonstração da anatomia | Controles opcionais por sessão |

**Exercício.** Em uma pasta descartável, peça a criação de um arquivo e recuse a escrita. Depois tente ler um arquivo fictício em uma pasta irmã. Explique qual risco cada controle mitigou e confira o efeito no sistema de arquivos. Um arquivo permitido ainda pode conter dados sensíveis enviados ao provedor. Use isolamento do sistema operacional para conter processos concorrentes e acessos além das ferramentas do agente.


O modo seguro apresenta a operação e até 400 caracteres do conteúdo resultante antes da aprovação. A listagem omite caminhos bloqueados. São bloqueados componentes ocultos, extensões .pem e .key e os nomes credentials.json, id_rsa, id_ed25519, token.txt e secret.txt. Arquivos com outros nomes podem conter credenciais. O log em stderr registra o nome conhecido da ferramenta e o estado da operação, sem argumentos ou conteúdo. Ferramentas inválidas e operações bloqueadas são devolvidas ao modelo como erro genérico.
