# Plano de ensino — Desenvolvimento de Software Orientado a Agentes de IA

| Identificação | Dados da disciplina |
|---|---|
| Instituição | IDP — Graduação, curso de verão 2027.1 |
| Professor | Fabricio Fernandes Santana |
| Modalidade e local | Presencial, Brasília |
| Período | 18 a 29 de janeiro de 2027, de segunda a sexta-feira |
| Horário | 08h05 às 11h40 |
| Carga horária informada | 40 horas em 10 dias e 20 encontros |

**Versão de trabalho consolidada em 24/12/2026**, a partir do plano de 22/12/2026 e da versão de trabalho do repositório. Calendário, temas, pré-requisitos, projeto incremental, valores e pesos de avaliação estão definidos. A redação institucional, a distribuição do tempo, os entregáveis específicos e as leituras são propostas para validação.

> **Carga horária a confirmar com o IDP.** Os 20 blocos somam 33h20 de atividades. As dez manhãs somam 35h50, incluindo os intervalos. Antes do protocolo institucional, confirmar a convenção de hora-aula e o tratamento do intervalo. A carga informada permanece em 40 horas.

## 1. Ementa

Fundamentos dos modelos de linguagem e arquitetura de agentes de código. Contexto, memória, ferramentas e ciclos de execução. Engenharia de contexto, especificações verificáveis e decomposição de tarefas. Modos de operação, permissões, extensões e protocolos de integração. Infraestrutura de execução, testes automatizados, integração contínua e revisão de código. Ciclo de vida do software com agentes, delegação, paralelismo e automação da entrega e da operação. Avaliação empírica de qualidade, custo e confiabilidade. Prevenção de danos, segurança, privacidade, governança e responsabilidade humana. Construção incremental, entrega e defesa de um produto de software real com evidências versionadas.

## 2. Objetivos de aprendizagem

Ao final da disciplina, o estudante deverá ser capaz de demonstrar as competências abaixo no próprio projeto.

| Competência | Evidência proposta | Dias |
|---|---|---|
| Explicar o papel do modelo, da memória, do contexto, das ferramentas e dos subagentes e identificar erros e custos | Análise de uma sessão real, com decisões do modelo e efeitos das ferramentas | 1, 7 |
| Selecionar, organizar e atualizar informações relevantes para uma tarefa | Comparação de execuções com e sem contexto selecionado, mapa do código e registro de transferência entre sessões | 2 |
| Converter intenção em especificação executável, plano e tarefas pequenas | Perguntas, decisões, critérios de aceitação e tarefas vinculadas à especificação | 3 |
| Graduar a autonomia do agente e conter ações indevidas | Permissões mínimas, ambiente isolado e pontos de aprovação antes de ações irreversíveis | 3, 4, 8 |
| Preparar um repositório para agentes e integrar extensões próprias | Instruções, glossário, decisões de arquitetura, extensão reutilizável e servidor de ferramentas | 2, 4, 6 |
| Construir e testar a infraestrutura que orienta e verifica a execução | Testes, integração contínua, análise de segurança e revisão de uma correção | 5, 8 |
| Conduzir uma funcionalidade do planejamento à manutenção | Rastreabilidade entre intenção, especificação, plano, mudança, validação, entrega e operação | 6, 9 |
| Delegar, coordenar, integrar e revisar tarefas independentes | Comparação do esforço de execução, integração e revisão com e sem paralelismo | 7 |
| Medir qualidade, confiabilidade, tempo e custo e justificar quando dispensar o agente | Suíte de casos, medições repetidas, análise de falhas e comparação com alternativa simples | 1, 2, 7, 8, 9 |
| Defender o produto e assumir responsabilidade pelo código e pelo processo | Demonstração, evidências versionadas e defesa oral das decisões e contenções | 10 |

## 3. Pré-requisitos e ferramentas

- Programação sólida em pelo menos uma linguagem e experiência com Git e GitHub, em linha com o perfil do CS146S.
- Notebook próprio, conta no GitHub e acesso a pelo menos um agente de código, como Claude Code, Codex, Copilot, Cursor ou OpenCode. Os laboratórios usam o ambiente local e os repositórios dos estudantes.
- A turma pode usar linguagens e ferramentas diferentes. O professor demonstra equivalências sempre que viável. O conteúdo essencial é trabalhado em aula e em leituras abertas, sem exigir agente pago nem a compra dos cursos de referência.

## 4. Metodologia e projeto integrador

Cada aluno ou dupla escolhe um problema real de escopo compatível com duas semanas e desenvolve **um único produto nos dez dias**. A cada aula, aplica uma nova prática ao mesmo código, testa o resultado, registra o uso da IA e explica as decisões a um colega. O desenho se inspira no projeto *Accountable* do AI SDLC e na centralidade do projeto final do CS146S.

A publicação de Andrej Karpathy de 26/12/2025 orienta a discussão sobre a nova camada programável da profissão. A tese da disciplina é que o agente executa e o humano responde por **intenção, julgamento, gosto e responsabilidade**. Como alerta pedagógico inspirado no AI Hero, agentes podem aumentar a desordem do sistema. A turma enfrenta esse risco com linguagem de domínio, módulos profundos que encapsulam complexidade atrás de interfaces simples, testes e solicitações de integração de mudanças (*pull requests*, PRs) pequenas e revisáveis.

O fluxo de trabalho inspirado no AI Hero liga perguntas sobre o domínio à retrospectiva da mudança. As etapas são `grill-with-docs → to-spec → to-tickets → implement → code-review → retro`. As ferramentas mudam com frequência. O aluno deve conseguir transferir as práticas de contexto, especificação, validação e revisão entre agentes.

### 4.1 Organização diária

Cada manhã reúne dois encontros de 100 minutos, das 08h05 às 09h45 e das 10h00 às 11h40, com intervalo de 15 minutos. Cada bloco combina objetivo verificável, exposição curta, demonstração, atividade prática e conferência da evidência versionada. No último dia, ambos os blocos são dedicados às defesas e à retrospectiva. Os dois blocos alimentam um marco diário e compartilham uma leitura principal. São dez marcos de avaliação no período.

### 4.2 Cinco valores transversais

Os cinco valores de Liu et al., *Dive into Claude Code* (06), orientam todos os laboratórios. Os dias indicados dão maior destaque a cada valor.

| Valor | Pergunta para a defesa | Evidência observável | Dias de ênfase |
|---|---|---|---|
| Autoridade decisória humana | Quem decide, aprova e responde pelo resultado? | Registro da revisão, do responsável e da autorização antes de ações irreversíveis | 1, 3, 6, 10 |
| *Safety*, *security* e privacidade | O que pode falhar por acidente, por ação adversária ou pelo uso indevido dos dados? | Limites de execução, proteção de credenciais, simulações controladas e registro dos dados acessados, enviados e retidos | 3, 5, 8 |
| Execução confiável | Como sabemos que funcionou e continua funcionando? | Testes reproduzíveis, comparação entre execuções e registro das falhas | 5, 8, 9 |
| Ampliação de capacidades | O que se tornou viável e a que custo? | Comparação da capacidade e do tempo total, incluindo integração, revisão e retrabalho | 6, 7, 9 |
| Adaptabilidade contextual | Como o agente se ajusta ao domínio, ao repositório e à equipe? | Instruções e fluxos portáveis, com justificativa das escolhas e dos ajustes locais | 2, 4 |

## 5. Programa e cronograma

Cada encontro reúne conteúdo, prática e evidência no repositório. As fontes de desenho orientam a preparação do professor. Os números remetem ao [catálogo acadêmico](REFERENCIAS.md) e preservam a distinção entre referências principais e complementares de apoio. A seção 7.1 apresenta a seleção proposta para discussão com a turma.

### Semana 1 — Fundamentos e ciclo individual

### Dia 1 — 18/01, segunda-feira

#### Encontro 1 — A profissão refatorada

**Conteúdo.** Mapear a camada descrita por Karpathy, incluindo agentes, subagentes, instruções (*prompts*), contexto, memória, modos, permissões, ferramentas e extensões.

**Atividade e critério de saída.** Comparar uma tarefa manual e assistida e identificar as decisões humanas.

**Laboratório.** Comparar a execução manual e assistida de uma tarefa e registrar a intenção do produto.

**Evidência do encontro.** Intenção e comparação documentada da tarefa.

#### Encontro 2 — Anatomia do agente de código

**Conteúdo.** Distinguir um modelo de linguagem de grande porte (LLM) do agente que o utiliza. Examinar unidades de texto (*tokens*), janela de contexto, amostragem, alucinações, degradação do contexto e custo. Seguir o ciclo modelo → ferramenta → observação. Discutir níveis de adoção e expectativas do mercado.

**Atividade e critério de saída.** Rastrear uma chamada de ferramenta até o resultado.

**Laboratório.** Dissecar uma sessão, identificar chamadas de ferramentas e criar o repositório com AGENTS.md preliminar.

**Evidência do encontro.** Registro da sessão, repositório e AGENTS.md inicial.

**Marco diário 1.** Intenção do produto, repositório inicial, `AGENTS.md` preliminar, registro da tarefa e comparação dos resultados. Os diagramas de [classes](lectures/coding-agent-java/doc/classes.svg) e [sequência](lectures/coding-agent-java/doc/sequencia.svg) do agente Java apoiam a demonstração.

**Fontes de desenho.** CS146S semana 1. AI Hero (LLM Fundamentals, contexto). AI SDLC (níveis de adoção).

**Referências de apoio.** Principais (04, 05, 06). Complementares (01, 02, 03, 12).

### Dia 2 — 19/01, terça-feira

#### Encontro 3 — Contexto como recurso escasso

**Conteúdo.** Tratar a janela de contexto como recurso limitado. Comparar contexto útil e degradado (*smart zone* e *dumb zone*, termos pedagógicos de Matt Pocock, sem limiar universal).

**Atividade e critério de saída.** Medir o uso do contexto em duas execuções da mesma tarefa.

**Laboratório.** Executar o mesmo problema com e sem contexto selecionado e medir qualidade, custo e iterações.

**Evidência do encontro.** Tabela comparativa de execuções.

#### Encontro 4 — Engenharia de contexto na prática

**Conteúdo.** Distinguir compactação da conversa de *handoff*, a transferência de informações essenciais para outra sessão ou agente. Usar divulgação progressiva para apresentar detalhes sob demanda e explorar o código existente antes de propor mudanças.

**Atividade e critério de saída.** Preparar e testar o handoff em nova sessão.

**Laboratório.** Explorar o código, revisar AGENTS.md e testar o handoff em nova sessão.

**Evidência do encontro.** Mapa do código, AGENTS.md revisado e handoff validado.

**Marco diário 2.** Mapa do código, `AGENTS.md` mínimo, registro de *handoff* e resultados do experimento controlado.

**Fontes de desenho.** AI Hero (contexto e AGENTS.md no *AI Coding Crash Course*). CS146S semana 2. AI Coder.

**Referências de apoio.** Principais (13, 14, 15). Complementares (06, 16).

### Dia 3 — 20/01, quarta-feira

#### Encontro 5 — Intenção e especificação

**Conteúdo.** Praticar desenvolvimento orientado a especificações (*spec-driven development*). Passar da intenção à especificação e ao plano com critérios verificáveis. Usar perguntas sistemáticas (*grilling*) para expor ambiguidades.

**Atividade e critério de saída.** Escrever critérios de aceitação para uma intenção ambígua.

**Laboratório.** Aplicar grill-with-docs e registrar perguntas, respostas e critérios de aceitação.

**Evidência do encontro.** SPEC.md com perguntas, decisões e critérios de aceitação.

#### Encontro 6 — Decomposição, modos e permissões

**Conteúdo.** Dividir o trabalho em tarefas rastreáveis (*tickets*) de uma sessão e testar o caminho completo com uma pequena implementação vertical (*tracer bullet*). Distinguir modo de planejamento, execução e aprovação.

**Atividade e critério de saída.** Decompor a especificação e aprovar permissões por ticket.

**Laboratório.** Versionar o plano e tickets, definir permissões e testar uma pequena implementação vertical.

**Evidência do encontro.** Plano e tickets vinculados à spec, com permissões explícitas.

**Marco diário 3.** `SPEC.md`, critérios de aceitação, plano, lista priorizada de tickets, perguntas e decisões versionadas.

**Fontes de desenho.** AI Hero (fluxo grill-with-docs → to-spec → to-tickets). AI SDLC (intent/spec/plan). CS146S (spec-driven development).

**Referências de apoio.** Principais (07, 17). Complementares (18).

### Dia 4 — 21/01, quinta-feira

#### Encontro 7 — Skills, hooks e comandos

**Conteúdo.** Distinguir instruções reutilizáveis e instaláveis (*skills*), gatilhos determinísticos (*hooks*), comandos iniciados por barra (*slash commands*) e pacotes de extensões (*plugins*). Identificar o que é portável entre agentes e como configurar um hook para uma verificação local.

**Atividade e critério de saída.** Executar uma skill própria e demonstrar um gatilho.

**Laboratório.** Criar e usar uma skill e demonstrar a configuração de um hook e de um comando.

**Evidência do encontro.** Skill versionada e registro do hook e do comando.

#### Encontro 8 — MCP

**Conteúdo.** Examinar o Model Context Protocol (MCP), contrato de integração com dados e ferramentas externas.

**Atividade e critério de saída.** Consultar um servidor MCP do projeto com permissões mínimas.

**Laboratório.** Criar e consultar um servidor MCP mínimo com dados públicos, documentando permissões e limites.

**Evidência do encontro.** Servidor MCP versionado com demonstração da consulta.

**Marco diário 4.** Skill e servidor MCP versionados, exemplo de execução, permissões e limites documentados.

**Fontes de desenho.** AI Coder (skills, MCP). AI Hero (catálogo de skills). CS146S (MCP, agent skills). AI SDLC (skills/plugins/MCP).

**Referências de apoio.** Principais (06, 16). Complementares (31, 12).

### Dia 5 — 22/01, sexta-feira

#### Encontro 9 — Testes e feedback loops

**Conteúdo.** Construir o *harness*, infraestrutura de ferramentas, estado, permissões, execução, validação e observabilidade que envolve o modelo. Praticar desenvolvimento orientado por testes (TDD) com o ciclo teste que falha → implementação mínima → refatoração.

**Atividade e critério de saída.** Reproduzir e corrigir um defeito com teste automatizado.

**Laboratório.** Reproduzir um defeito real em teste e corrigir pelo ciclo TDD.

**Evidência do encontro.** Teste de regressão e correção.

#### Encontro 10 — CI e revisão de código

**Conteúdo.** Combinar verificação de tipos, análise estática (*lint*), verificações antes do commit e integração contínua (CI). Diagnosticar defeitos e discutir o acúmulo de PRs à espera de revisão humana.

**Atividade e critério de saída.** Demonstrar a falha e a recuperação da CI e revisar o PR.

**Laboratório.** Executar a CI e revisar a mudança com apoio do agente e procura de contraexemplos.

**Evidência do encontro.** CI e revisão do PR com registro do feedback.

**Marco diário 5.** Suíte automatizada, fluxo de CI, PR pequeno e relatório com falha inicial, retorno recebido, correção e revisão.

**Fontes de desenho.** AI Hero (TDD, feedback loops, code-review). AI SDLC (harness engineering). CS146S semanas 6–7 (testes, segurança, review).

**Referências de apoio.** Principais (16, 19, 20, 23). Complementares (05, 21, 22).

### Semana 2 — Ciclo completo e escala

### Dia 6 — 25/01, segunda-feira

#### Encontro 11 — AI SDLC de ponta a ponta

**Conteúdo.** Percorrer o ciclo de vida do desenvolvimento de software com IA (*AI SDLC*) nos seis estágios atribuídos à Anthropic no material de desenho curricular. Planejar (*Plan*), projetar (*Design*), construir (*Build*), testar (*Test*), implantar (*Deploy*) e manter (*Maintain*). Comparar as variantes AWS AI-DLC, Atlassian, Google e OpenAI. Identificar a decisão humana em cada estágio.

**Atividade e critério de saída.** Vincular decisões humanas aos seis estágios da funcionalidade.

**Laboratório.** Mapear as decisões e evidências da funcionalidade nos seis estágios do ciclo.

**Evidência do encontro.** Mapa dos seis estágios e decisões humanas.

#### Encontro 12 — Repositório agent-ready e feature completa

**Conteúdo.** Preparar um repositório operável por agentes (*agent-ready*) com glossário, registros de decisões de arquitetura (ADRs), módulos legíveis, dependências reproduzíveis, testes, CI e limites de ação.

**Atividade e critério de saída.** Percorrer a funcionalidade no repositório e registrar as transições.

**Laboratório.** Verificar a prontidão do repositório e executar uma primeira iteração completa.

**Evidência do encontro.** Checklist de prontidão e evidências da funcionalidade completa.

**Marco diário 6.** Lista de verificação da prontidão, mapa dos seis estágios e evidências de uma primeira iteração completa.

**Fontes de desenho.** AI SDLC (ciclo completo). CS146S (repositórios agent-ready). AI Hero (improve-codebase-architecture).

**Referências de apoio.** Principais (01, 02, 03, 26). Complementares (11).

### Dia 7 — 26/01, terça-feira

#### Encontro 13 — Subagentes e delegação

**Conteúdo.** Decompor e delegar tarefas com contexto, critérios de parada e transferência de resultados.

**Atividade e critério de saída.** Preparar dois tickets independentes com critérios de parada.

**Laboratório.** Preparar dois tickets independentes com contexto, handoff e critérios de parada.

**Evidência do encontro.** Tickets delegáveis e handoff.

#### Encontro 14 — Paralelismo e agentes em segundo plano

**Conteúdo.** Examinar filas de tickets, agentes assíncronos locais ou em nuvem e execução sem acompanhamento contínuo (*AFK*), incluindo ciclos iterativos conhecidos como *Ralph loops*. Definir limites de autonomia e avaliar conflitos, retrabalho e custo de revisão.

**Atividade e critério de saída.** Integrar as mudanças e comparar o custo total de revisão.

**Laboratório.** Executar em paralelo, integrar e revisar as mudanças, comparando com execução sequencial.

**Evidência do encontro.** Mudanças integradas e comparação do custo total.

**Marco diário 7.** Tickets delegados, registro de *handoff*, mudanças integradas, revisão e comparação de custos de execução e integração.

**Fontes de desenho.** AI SDLC semana 2 (paralelismo, cloud agents). CS146S (background agents). AI Hero (Ralph/AFK). AI Coder (background agents).

**Referências de apoio.** Principais (09, 24, 25, 26). Complementares (12, 29).

### Dia 8 — 27/01, quarta-feira

#### Encontro 15 — Safety, security e privacidade

**Conteúdo.** - **Safety** trata do dano acidental ou emergente, como apagar arquivos, entrar em ciclo sem fim ou executar ação irreversível. Usar isolamento, limites, critérios de parada e aprovação humana.
- **Security** trata da ação de um adversário, como instruções maliciosas embutidas em dados (*prompt injection*), servidor MCP malicioso ou exposição de segredos. Aplicar permissões mínimas, varredura de segurança e revisão adversarial controlada.
- **Privacidade** trata de quais dados o agente pode acessar, usar, transmitir e reter. Documentar o fluxo e reduzir a exposição de dados.

**Atividade e critério de saída.** Identificar três categorias de risco e demonstrar uma contenção.

**Laboratório.** Simular de forma controlada um risco de cada categoria e verificar a contenção. O caçador de premissas permanece como proposta aguardando decisão para este encontro. A proposta usa uma spec deliberadamente incompleta e um segundo agente para identificar premissas sem respaldo. O estudante decide o que confirmar, corrigir ou rejeitar e registra em PREMISSAS.md.

**Evidência do encontro.** Registro dos riscos, contenções e revisão adversarial.

#### Encontro 16 — Avaliação, custo e responsabilidade

**Conteúdo.** Avaliar sistemas estocásticos por meio de casos repetidos, métricas e análise de falhas. Medir acerto funcional, confiabilidade, tempo, tokens, revisão e custo total de uma funcionalidade. Discutir integridade acadêmica e profissional, declaração do uso da IA e responsabilidade pelo código.

**Atividade e critério de saída.** Repetir casos e interpretar qualidade, custo e responsabilidade.

**Laboratório.** Repetir casos da suíte e analisar métricas, falhas, custo total e declaração do uso de IA.

**Evidência do encontro.** Relatório com casos, métricas, falhas e uso declarado de IA.

**Marco diário 8.** `PREMISSAS.md`, suíte de casos e relatório de avaliação com métricas, falhas, revisão adversarial e um risco com respectiva contenção por categoria.

**Fontes de desenho.** Liu et al. (2026), *Dive into Claude Code* (valores e princípios de desenho). CS146S (segurança). AI SDLC (codebases grandes, segurança). AI Hero (evals).

**Referências de apoio.** Principais (08, 09, 17, 18, 27, 30, 31). Complementares (28, 29, 32, 33, 35).

### Dia 9 — 28/01, quinta-feira

#### Encontro 17 — Software factory

**Conteúdo.** Organizar uma *software factory*, processo que transforma tickets em mudanças testadas, revisadas, entregues e monitoradas. Comparar o que cada uma das três camadas detecta. A primeira executa verificações determinísticas, a segunda automatiza a revisão da mudança e a terceira exige revisão humana. Definir pontos de controle (*gates*) e evidências para avançar.

**Atividade e critério de saída.** Rastrear um ticket pelas três camadas de checagem.

**Laboratório.** Percorrer ticket, mudança, testes e revisão e registrar as três camadas de checagem.

**Evidência do encontro.** Pipeline com evidências das checagens.

#### Encontro 18 — Operação, futuro do papel humano e preparação da entrega

**Conteúdo.** Discutir a operação após a implantação e as escolhas que dependem de intenção, julgamento, gosto e responsabilidade.

**Atividade e critério de saída.** Simular a operação e definir resposta a falhas.

**Laboratório.** Simular a entrega ou demonstrar implantação autorizada, planejar a operação e preparar a defesa.

**Evidência do encontro.** Plano de operação e entrega demonstrável.

**Marco diário 9.** Fluxo executável com evidências das três verificações, aprovações e plano de operação após a entrega.

**Fontes de desenho.** AI Hero (Software Factories). CS146S (software factory, futuro). AI SDLC (capstone).

**Referências de apoio.** Principais (10, 11, 01, 07). Complementares (21, 22, 34, 36).

### Dia 10 — 29/01, sexta-feira

#### Encontro 19 — Defesas do projeto final I

**Conteúdo.** Demonstrar o produto em funcionamento e reconstruir o processo que levou à entrega.

**Atividade e critério de saída.** Demonstrar o produto e defender as escolhas com evidências.

**Defesa.** Apresentar e defender os projetos do primeiro grupo, com perguntas a cada integrante.

**Evidência do encontro.** Demonstração e defesa individual dos integrantes do primeiro grupo.

#### Encontro 20 — Defesas do projeto final II e retrospectiva

**Conteúdo.** Interpretar as métricas, apresentar uma falha do agente e explicar a decisão humana que conteve o erro.

**Atividade e critério de saída.** Concluir as defesas e documentar a retrospectiva da turma.

**Defesa.** Concluir as defesas e discutir as falhas, decisões humanas e retrospectiva da turma.

**Evidência do encontro.** Defesas restantes e retrospectiva com métricas, erros e contenções.

**Marco diário 10.** Produto acessível para demonstração, repositório versionado, relatório final, métricas e defesa oral do produto e do processo.

**Fontes de desenho.** Modelo de projeto final do CS146S e projeto de conclusão (*capstone*) do AI SDLC.

**Referências de apoio.** Principais (08, 32, 33, 35, 36). Complementares (27, 28, 29).

## 6. Avaliação e projeto final

| Componente | Peso | Evidências consideradas |
|---|---:|---|
| Projeto final — produto, processo e defesa | **50%** | Software funcional e acessível, rastreabilidade da entrega, defesa oral das escolhas, métricas, falhas e contenções |
| Artefatos dos laboratórios | **30%** | Incrementos versionados, `AGENTS.md`, especificação, tickets, skill, servidor MCP, testes, CI, revisões, `PREMISSAS.md` e relatórios de risco e avaliação |
| Exercícios e participação | **20%** | Experimento de contexto, discussão de literatura, demonstrações, justificativas, revisão cruzada entre pares e retrospectivas |

Os artefatos produzidos nos dois encontros de cada dia compõem um dos **10 marcos diários** do componente de laboratórios (30%). O professor acompanha as evidências por encontro e avalia o conjunto diário.

### 6.1 O que demonstrar na defesa

- **Produto.** Apresentar o problema e demonstrar o software real funcionando contra os critérios de aceitação. O produto deve estar acessível para avaliação. A implantação em ambiente externo depende de autorização. O fluxo de entrega pode ser demonstrado por simulação.
- **Processo.** Mostrar no repositório como uma intenção passou por especificação, plano, tickets, commits e PRs até a entrega. Apresentar o *harness*, os testes, a CI, as revisões, a validação e o plano de operação.
- **Julgamento.** Usar o relatório final para explicar resultados, custos e limitações. Identificar onde o agente errou, como o erro foi detectado e contido e quais decisões ficaram sob responsabilidade humana.

### 6.2 Critérios transversais

Cada estudante responde pelo código como se o tivesse escrito à mão. O uso de IA deve ser declarado e rastreável nos artefatos. PRs pequenos, verificáveis e revisáveis valem mais que o volume de código gerado. A avaliação considera o tempo de revisão e as evidências de qualidade.

Os pesos acima estão definidos. O enunciado final, a rubrica detalhada, eventuais subpesos e as regras específicas de submissão e defesa individual ou em dupla dependem de aprovação.

## 7. Bibliografia e referências de desenho

A bibliografia reúne leituras para discussão, obras complementares e fontes de preparação docente. O [catálogo de 36 referências acadêmicas](REFERENCIAS.md) e os [fichamentos preliminares](fichamentos/) permitem aprofundar os temas. As fontes de desenho curricular orientam a metodologia. Afirmações empíricas devem ser sustentadas pelos estudos originais.

### 7.1 Leituras dos dias — propostas para discussão em sala

A proposta é selecionar uma leitura principal por dia. Quando há mais de um texto na linha, o conjunto reúne candidatos e materiais de apoio para a mesma discussão. A seleção obrigatória, os trechos, as páginas e as versões ainda dependem de conferência dos originais. Verificar autoria, ano, veículo e situação editorial, em especial dos *preprints*, além da publicação original de Karpathy antes de qualquer citação literal.

| Dia | Textos candidatos e materiais de apoio | Finalidade |
|---|---|---|
| Dia 1 (E1–2) | KARPATHY, Andrej. Publicação sobre a nova camada de abstração do programador (26 dez. 2025). HASSAN, Ahmed E. et al. *Agentic Software Engineering: Foundational Pillars*. arXiv:2509.06216, 2025 | Tese e mapa da disciplina |
| Dia 2 (E3–4) | LIU, Nelson F. et al. *Lost in the Middle: How Language Models Use Long Contexts*. TACL, 2024 | Evidência empírica da engenharia de contexto |
| Dia 3 (E5–6) | DIAZ, Jessica et al. *Spec-Driven Development for Agentic Software Engineering*. arXiv:2609.00252, 2026 (*preprint*) | Especificação como artefato executável |
| Dia 4 (E7–8) | GLOAGUEN, Thibaud et al. *Evaluating AGENTS.md*. arXiv:2602.11988, 2026 (*preprint*). MODEL CONTEXT PROTOCOL. Especificação oficial (modelcontextprotocol.io) | Avaliação crítica do arquivo que os alunos escrevem e estudo do protocolo MCP |
| Dia 5 (E9–10) | BARBASTE, Paul et al. *Harness Engineering: Anatomy, Architecture and Evolution*. arXiv:2609.00006, 2026 (*preprint*) | Harness como disciplina de engenharia |
| Dia 6 (E11–12) | LIU, Jiacheng et al. *Dive into Claude Code*. arXiv:2604.14228, 2026 (*preprint*) | Cinco valores humanos e princípios de desenho |
| Dia 7 (E13–14) | CEMRI, Mert et al. *Why Do Multi-Agent LLM Systems Fail?* arXiv:2503.13657, 2025 | Analisar falhas de coordenação e os limites do paralelismo |
| Dia 8 (E15–16) | DEBENEDETTI, Edoardo et al. *AgentDojo*. arXiv:2406.13352, 2024. LI, Zhihao et al. *We Urgently Need Privilege Management in MCP*. arXiv:2507.06250, 2025 | Segurança contra adversários e privilégios em MCP |
| Dia 9 (E17–18) | KAPOOR, Sayash et al. *AI Agents That Matter*. arXiv:2407.01502, 2025. XIA, Chunqiu Steven et al. *Agentless*. FSE, 2025 | Custo, simplicidade e quando não usar agente |
| Dia 10 (E19–20) | BECKER, Joel et al. *Measuring the Impact of AI on Experienced Open-Source Developer Productivity*. METR, 2025 | Produtividade percebida × medida e fechamento empírico |

**Leitura transversal de avaliação para os dias 8 e 9.** JIMENEZ, Carlos E. et al. *SWE-bench*. ICLR, 2024 — com discussão dos limites de benchmarks (variantes não comparáveis, contaminação, testes falhos) e menção a DENG, Xiang et al. *SWE-Bench Pro*. arXiv:2509.16941, 2025.

### 7.2 Bibliografia complementar

**Livro-texto de consulta.** TANTITHAMTHAVORN, Kla. *Agentic Software Engineering: A Practical Guide for the AI-Native Engineer*. 2026. [Edição aberta](https://book.agentic-swe.dev/), consultada em 28/12/2026. No capítulo 7, aplicar a configuração do agente aos dias 2 e 4 (E3–4 e E7–8). Usar os capítulos 8–9 no dia 8 (E15–16) para discutir segurança do código e das ferramentas. O capítulo 12 apoia a defesa das responsabilidades legais e éticas. O autor declara assistência de IA na redação e revisão humana. A edição online é atualizável e livro online sem comprovação de revisão por pares na fonte consultada. Conferir números na fonte primária antes de usá-los em slides.

- YAO, Shunyu et al. *ReAct*. arXiv:2210.03629, 2023 — ancestral conceitual do loop de agente.
- YANG, John et al. *SWE-agent*. arXiv:2405.15793, 2024. WANG, Xingyao et al. *OpenHands*. ICLR, 2025 — arquiteturas de agentes de código.
- LIU, Fang et al. *Large Language Model-Based Agents for Software Engineering: A Survey*. arXiv:2409.02977. WANG, Yanshu et al. *From Code Completion to Agentic Development*. 2026. HE, Junda, TREUDE, Christoph e LO, David. *LLM-Based Multi-Agent Systems for Software Engineering*. arXiv:2404.04834 — surveys de panorama.
- ZHANG, Qizheng et al. *Agentic Context Engineering*. arXiv:2510.04618, 2026 (*preprint*). HU, Haichuan et al. *Beyond the Model: Demystifying Harness Effects*. arXiv:2609.32459, 2026 (*preprint*).
- EDWARDS, Nicholas e SCHUSTER, Sebastian. *Ask or Assume*. arXiv:2603.26233, 2026 (*preprint*). RICHTER, Cedric et al. *ClarifySDK*. arXiv:2612.04314, 2026 (*preprint*) — apoio ao laboratório “O caçador de premissas”.
- BOUZENIA, Islem et al. *RepairAgent*. ICSE, 2025. RONDON, et al. *Evaluating Agent-based Program Repair at Google*. arXiv:2501.07531, 2025. ALSHAHWAN, Nadia et al. *Automated Unit Test Improvement at Meta*. arXiv:2402.09171, 2024 — estudos de caso industriais.
- HONG, Sirui et al. *MetaGPT*. arXiv:2308.00352, 2024. QIAN, Chen et al. *ChatDev*. ACL, 2024 — primeira geração de multiagentes (menção histórica).
- KWA, Thomas et al. *Measuring AI Ability to Complete Long Software Tasks*. arXiv:2503.14499, 2025.
- CUI, Kevin et al. *The Effects of Generative AI on High-Skilled Work*. 2026. LI, ZHANG e HASSAN. *AIDev*. 2026. AGARWAL, HE e VASILESCU. *AI IDEs or Autonomous Agents*. arXiv:2601.13597, 2026. ROBBES, Romain et al. *Agentic Much*. TOSEM, 2026 — evidência de campo e adoção.
- HASSAN, Ahmed E. et al. *The Software Engineering Factory*. arXiv:2611.21623, 2026 (*preprint*). HASSAN, Ahmed E. *Agentic Software Engineering* (livro, agenticse-book.github.io) — referência de preparação do professor.
- OWASP. *Top 10 for LLM Applications* — segurança aplicada (prompt injection, vazamento de dados).
- BRASIL. Lei Geral de Proteção de Dados Pessoais (LGPD), Lei nº 13.709/2018 — base jurídica da discussão de privacidade e dos dados que o agente pode visualizar, enviar e reter.

### 7.3 Referências de desenho curricular

A disciplina é uma síntese autoral. As quatro primeiras fontes orientaram o plano de 22/12/2026. A publicação de Karpathy (26/12/2025) fornece o mapa de competências e *Dive into Claude Code*, de Liu et al. (06), fundamenta os valores transversais e o estudo da arquitetura de agentes.

- DONNER, Ed e LIGENCY. *AI Coder: Complete Claude Code & Coding Agents Course*. Udemy — operação das ferramentas.
- DONNER, Ed. *AI SDLC: The AI-Native Software Engineer in the Agentic Era*. Udemy, atualizado em nov. 2026 — ciclo completo em duas semanas.
- ERIC, Mihail. *CS146S: The Modern Software Developer*. Stanford University (themodernsoftware.dev) — estrutura acadêmica e modelo de projeto final.
- POCOCK, Matt. *AI Hero* (aihero.dev) — processo de engenharia, AGENTS.md, fluxo de skills e *AI Coding Crash Course*.
- ANTHROPIC. *Building Effective Agents*, *AI-native SDLC playbook* e documentação do Claude Code.
- OPENAI. *A Practical Guide to Building Agents* — guardrails em camadas e intervenção humana.
