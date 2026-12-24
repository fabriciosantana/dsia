# Coding Agent em Java

Portabilidade de `../coding_agent_from_scratch.py` para o encontro 1, sobre a anatomia do agente.

## Execução

**O agente grava sem confirmação em qualquer caminho permitido pelo sistema operacional.** Para a aula, use um ambiente isolado e descartável com arquivos fictícios. Uma pasta separada por si só não impede acesso aos demais arquivos.

Use JDK 25 ou superior e Maven 3.9+. A partir da raiz do repositório, execute

```sh
cd lectures/coding-agent
mvn clean verify
java -jar target/coding-agent.jar
```

Antes de iniciar o JAR, defina `OPENAI_API_KEY` no ambiente do processo. O Java não carrega arquivos `.env` automaticamente. O modelo padrão é `gpt-5.6-terra`, herdado do Python. Configure `OPENAI_MODEL` com um modelo disponível na sua conta se necessário. Os testes dispensam credenciais.

Para uma demonstração, peça “Crie saudacao.txt com o texto Olá, leia o arquivo e confirme o conteúdo”. Observe as chamadas e confira o conteúdo do arquivo criado. Encerre com Ctrl+C ou fim de entrada.

## Como acompanhar o ciclo

1. `Main` conecta o terminal, o modelo e as ferramentas.
2. `CodingAgent` monta as instruções a partir dos objetos `Tool` e mantém o histórico em memória. A interface `LanguageModel` permite substituir `OpenAiClient` por um modelo simulado nos testes.
3. `ToolCall` interpreta linhas como `tool: read_file({"filename":"saudacao.txt"})`. JSON inválido é ignorado. Quando há chamadas válidas, o agente exibe e registra apenas essas chamadas, descartando comentários do modelo até receber o resultado das ferramentas.
4. `FileTools` implementa leitura, listagem e edição. A edição substitui a primeira ocorrência literal. Um `old_str` vazio cria ou sobrescreve o arquivo. O agente envia cada resultado como `tool_result(...)` e consulta o modelo novamente.

## Comportamento e privacidade

- Caminhos relativos partem do diretório de execução. As ferramentas aceitam caminhos absolutos, `..`, `~` e `~/`, seguem links simbólicos e podem acessar `.env` e `.git`.
- O caminho padrão é `.`. Se omitidos, `old_str` e `new_str` valem texto vazio. Uma chamada de edição com apenas o caminho pode esvaziar um arquivo existente.
- O ciclo continua enquanto o modelo solicitar ferramentas. Uma ferramenta desconhecida ou falha de entrada e saída encerra a execução. Use Ctrl+C para interromper um ciclo longo.
- Cada rodada pode gerar custos. O histórico enviado à OpenAI inclui caminhos, listagens e o conteúdo integral dos arquivos lidos.
