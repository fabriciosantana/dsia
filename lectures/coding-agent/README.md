# Coding Agent em Java

Portabilidade de `../coding_agent_from_scratch.py` para o encontro 1, sobre a anatomia do agente.

## Execução

Use JDK 25 ou superior e Maven 3.9+. A partir da raiz do repositório, execute

```sh
cd lectures/coding-agent
mvn clean verify
java -jar target/coding-agent.jar
```

Antes de iniciar o JAR, defina `OPENAI_API_KEY` no ambiente do processo. O Java não carrega arquivos `.env` automaticamente. O modelo padrão é `gpt-5.6-terra`, herdado do Python. Configure `OPENAI_MODEL` com um modelo disponível na sua conta se necessário. Os testes dispensam credenciais.

Para uma demonstração, execute o JAR de dentro de uma pasta descartável usando o caminho absoluto do JAR e a chave no ambiente. Peça “Crie saudacao.txt com o texto Olá, leia o arquivo e confirme o conteúdo”. Confira a chamada e digite `s` para autorizar a gravação. Encerre com Ctrl+C ou fim de entrada.

## Como acompanhar o ciclo

1. `Main` conecta o terminal, o modelo e as ferramentas.
2. `CodingAgent` monta as instruções a partir dos objetos `Tool` e mantém o histórico em memória. A interface `LanguageModel` permite substituir `OpenAiClient` por um modelo simulado nos testes.
3. `ToolCall` interpreta linhas como `tool: read_file({"filename":"saudacao.txt"})`. JSON inválido é ignorado.
4. `FileTools` implementa leitura, listagem e edição. A edição substitui a primeira ocorrência literal. Um `old_str` vazio cria ou sobrescreve o arquivo. O agente envia cada resultado como `tool_result(...)` e consulta o modelo novamente.

## Limites e privacidade

A versão Java limita cada pedido a 20 chamadas ao modelo, exige os argumentos de edição e pede confirmação a cada gravação. Usa o diretório de execução como raiz, sem expansão de `~`, e bloqueia acesso direto a links simbólicos, `.git` e nomes iniciados por `.env`. Essas verificações não garantem isolamento do sistema operacional.

Leituras e listagens são automáticas. O histórico enviado à OpenAI inclui caminhos, nomes e conteúdo integral dos arquivos lidos. Use dados fictícios e mantenha segredos fora da pasta de demonstração. As chamadas reais podem gerar custos.
