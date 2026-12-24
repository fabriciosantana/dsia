# Plano de Ensino — Desenvolvimento de Software Orientado a Agentes de IA

**Instituição:** IDP — Graduação (curso de verão 2027.1)
**Carga horária:** 40 horas · **Modalidade:** presencial
**Período:** 18 a 29 de janeiro de 2027, segunda a sexta, das 08h05 às 11h40 (10 encontros)
**Professor:** Fabricio Fernandes Santana

> Documento de trabalho preparado em 22/12/2026 a partir de quatro referências de desenho curricular: (1) *AI Coder: Complete Claude Code & Coding Agents Course* (Udemy, Ed Donner/Ligency); (2) *AI SDLC: The AI-Native Software Engineer in the Agentic Era* (Udemy, Ed Donner); (3) *CS146S: The Modern Software Developer* (Stanford, Mihail Eric — themodernsoftware.dev); (4) *AI Hero* (Matt Pocock — aihero.dev), em especial o fluxo de skills e o *AI Coding Crash Course*. A disciplina é uma síntese autoral dessas fontes, não a reprodução de nenhuma delas; os alunos não precisam adquirir os cursos pagos.

---

## 1. Ementa

Desenvolvimento de software na era dos agentes de código: como LLMs e agentes funcionam (loop de ferramentas, contexto, memória); engenharia de contexto e de especificações; uso profissional de agentes de código (Claude Code, Codex, Copilot e congêneres) com modos, permissões e supervisão humana; skills, hooks, plugins e MCP (Model Context Protocol); harness engineering — testes, CI, revisão e guardrails que tornam o trabalho do agente confiável; ciclo de vida de software orientado a agentes (AI SDLC): intenção → especificação → plano → construção → teste → revisão → entrega → operação; agentes em segundo plano, trabalho paralelo e software factory; qualidade, segurança, avaliação e responsabilidade humana sobre código gerado por IA. Projeto final com entrega de software real, revisado e defendido.

## 2. Objetivos de aprendizagem

Ao final da disciplina, o aluno será capaz de:

1. Explicar como um agente de código funciona por dentro — modelo, janela de contexto, loop de ferramentas, subagentes — e onde ele falha (alucinação, degradação de contexto, custo).
2. Definir intenção e especificações executáveis (spec-driven development) que um agente consiga implementar com checkpoints verificáveis.
3. Operar agentes de código com autonomia graduada: modos, permissões, sandbox e aprovação humana antes de ações irreversíveis.
4. Preparar um repositório para agentes (AGENTS.md, glossário de domínio, arquitetura legível) e estender o agente com skills, hooks e servidores MCP próprios.
5. Construir o *harness* de qualidade: testes automatizados, TDD com agente, CI, revisão de código assistida e adversarial, varredura de segurança.
6. Conduzir uma feature de ponta a ponta pelo AI SDLC, com agentes em paralelo quando fizer sentido, mantendo rastreabilidade (spec, plano, tickets, PRs revisáveis).
7. Avaliar criticamente o resultado: medir qualidade, custo e tempo; reconhecer quando **não** usar um agente; assumir responsabilidade pelo código entregue.

## 3. Pré-requisitos e ferramentas

- Programação sólida em ao menos uma linguagem e uso de Git/GitHub (equivalente ao pré-requisito do CS146S).
- Conta no GitHub e acesso a ao menos um agente de código (Claude Code, Codex ou Copilot). A disciplina é agnóstica de ferramenta: os conceitos são ensinados no agente disponível e transferidos entre eles, como fazem o AI Coder e o AI SDLC.
- Notebook próprio; os laboratórios rodam localmente e em repositórios dos alunos.

## 4. Metodologia

Cada encontro combina: (a) exposição curta e densa do conceito; (b) demonstração ao vivo no agente; (c) laboratório guiado em que cada aluno produz um artefato versionado no seu repositório; (d) fechamento com revisão cruzada entre pares. O fio condutor é um **projeto único e incremental** — cada aluno (ou dupla) constrói um produto de software real ao longo dos 10 encontros, aplicando a camada do dia sobre o mesmo código, no espírito do projeto Accountable do AI SDLC e do projeto final do CS146S (que concentra a maior parte da nota). A regra de ouro, repetida em todo encontro, vem do AI Hero: agentes são máquinas de entropia; o antídoto é engenharia clássica — linguagem de domínio, módulos profundos, testes e PRs pequenos e revisáveis.

Os cinco valores humanos que Liu et al. (2026), em *Dive into Claude Code*, identificam como motivadores da arquitetura de um agente de código servem como critérios transversais da disciplina — cada encontro e cada artefato são lidos contra eles:

| Valor | Pergunta que o aluno deve responder no projeto | Onde aparece |
|---|---|---|
| Autoridade decisória humana | Quem decide, quem aprova e quem responde pelo resultado? | Encontros 1, 3, 6 e 10 |
| Safety, security e privacidade | O que pode dar errado sem adversário (*safety*), com adversário (*security*) e com os dados (*privacidade*)? | Encontros 3, 5 e 8 |
| Execução confiável | Como sabemos que funcionou — e que continua funcionando? | Encontros 5, 8 e 9 |
| Ampliação de capacidades | O que o agente permite fazer que antes não era viável, e a que custo? | Encontros 6, 7 e 9 |
| Adaptabilidade contextual | Como o agente se ajusta ao repositório, ao domínio e à equipe? | Encontros 2 e 4 |

## 5. Programa por encontro

### Semana 1 — Fundamentos e o ciclo individual

**Encontro 1 (seg, 18/01) — A profissão refatorada e a anatomia do agente**
A nova camada programável de abstração (Karpathy): agentes, subagentes, prompts, contexto, memória, permissões, ferramentas, skills, hooks, MCP. Como um LLM funciona o suficiente para programar com ele: tokens, janela de contexto, amostragem, por que erra. Anatomia de um agente de código: o loop modelo → ferramenta → observação. Níveis de adoção de agentes e o que o mercado espera (AI SDLC).
*Laboratório:* dissecar uma sessão real de agente; montar o repositório do projeto e o primeiro AGENTS.md.
*Fontes:* CS146S sem. 1; AI Hero (LLM Fundamentals, contexto); AI SDLC (níveis de adoção).

**Encontro 2 (ter, 19/01) — Engenharia de contexto**
Contexto como recurso escasso: smart zone × dumb zone, o que consome a janela, compactação × handoff, progressive disclosure. AGENTS.md: o que pertence e o que não pertence ao arquivo de instruções. Exploração de codebase com agente sem reinventar o que existe.
*Laboratório:* experimento controlado — mesmo problema com e sem contexto curado, comparando qualidade, custo e iterações.
*Fontes:* AI Hero (crash course: contexto, AGENTS.md); CS146S sem. 2; AI Coder.

**Encontro 3 (qua, 20/01) — Intenção, especificação e decomposição**
Spec-driven development: intenção → spec → plano com critérios de sucesso. *Grilling*: usar o agente para interrogar a ideia até o requisito ficar nítido antes de codar. Decompor em tickets do tamanho de uma sessão, com tracer bullets. Modos e permissões: plan mode, autonomia graduada, aprovação humana.
*Laboratório:* grill-with-docs do projeto; spec e backlog de tickets versionados.
*Fontes:* AI Hero (fluxo principal: grill-with-docs → to-spec → to-tickets); AI SDLC (intent/spec/plan); CS146S (spec-driven development).

**Encontro 4 (qui, 21/01) — Skills, hooks, slash commands e MCP**
Estender o agente: skills como instruções reutilizáveis e instaláveis; hooks como gatilhos determinísticos; plugins. MCP: o contrato entre agente e sistemas externos; construir um servidor MCP próprio expondo uma fonte real de dados/ferramentas.
*Laboratório:* uma skill própria e um servidor MCP mínimo, ambos versionados e usados pelo agente do aluno.
*Fontes:* AI Coder (skills, MCP); AI Hero (catálogo de skills); CS146S (MCP, agent skills); AI SDLC (skills/plugins/MCP).

**Encontro 5 (sex, 22/01) — Harness engineering: testes e feedback loops**
Por que o agente precisa de loops de feedback rápidos: testes automatizados, TDD com agente (red-green-refactor), type checking, lint, pre-commit, CI. Diagnóstico de bugs com agente. Revisão de código: o gargalo novo — PRs de agentes esperando revisão; revisão assistida e adversarial.
*Laboratório:* suíte de testes + CI no projeto; o agente corrige uma falha real guiado apenas pelo loop.
*Fontes:* AI Hero (TDD, feedback loops, code-review); AI SDLC (harness engineering); CS146S sem. 6–7 (testes, segurança, review).

### Semana 2 — O ciclo completo e a escala

**Encontro 6 (seg, 25/01) — AI SDLC de ponta a ponta**
Os seis estágios (Plan, Design, Build, Test, Deploy, Maintain — Anthropic) e as variantes AWS AI-DLC, Atlassian, Google e OpenAI: o que muda em cada fase quando agentes executam e humanos respondem por intenção, julgamento, gosto e responsabilidade. Repositório *agent-ready*: glossário, ADRs, arquitetura que o agente entende.
*Laboratório:* conduzir uma feature completa do projeto pelo ciclo, com artefatos de cada estágio.
*Fontes:* AI SDLC (ciclo completo); CS146S (repositórios agent-ready); AI Hero (improve-codebase-architecture).

**Encontro 7 (ter, 26/01) — Subagentes, paralelismo e agentes em segundo plano**
Decomposição e delegação: subagentes, handoff, critério de parada. Agentes assíncronos e em nuvem, trabalho AFK (Ralph loops), filas de tickets. Quando paralelizar compensa — e quando só multiplica entropia e custo de revisão.
*Laboratório:* despachar tickets independentes para agentes em paralelo e integrar o resultado com revisão.
*Fontes:* AI SDLC sem. 2 (paralelismo, cloud agents); CS146S (background agents); AI Hero (Ralph/AFK); AI Coder (background agents).

**Encontro 8 (qua, 27/01) — Qualidade, safety, security, privacidade e avaliação**
Três proteções distintas, que o português colapsa em “segurança”: *safety* contra o dano acidental ou emergente do próprio agente (apagar arquivos, loop sem critério de parada, ação irreversível sem aprovação — contenção por sandbox, limites e aprovação humana); *security* contra o adversário intencional (prompt injection, servidor MCP malicioso, vazamento de segredos — permissões mínimas, varredura, revisão adversarial); *privacidade* sobre quais dados o agente vê, envia e retém. Avaliação de sistemas estocásticos: suítes de casos, métricas, análise de falhas — “funcionou uma vez” não é evidência. Custo: tokens, tempo de revisão e o custo total de uma feature agêntica. Integridade acadêmica e profissional: declarar uso de IA, responder pelo código.
*Laboratório:* análise do projeto nas três frentes (um risco de safety, um de security e um de privacidade, com a contenção de cada um) e relatório de avaliação com casos e métricas.
*Fontes:* Liu et al. (2026), *Dive into Claude Code* (valores e princípios de desenho); CS146S (segurança); AI SDLC (codebases grandes, segurança); AI Hero (evals).

**Encontro 9 (qui, 28/01) — Software factory e o futuro do papel humano**
Da sessão individual à fábrica: pipelines em que tickets entram e mudanças testadas, revisadas e implantadas saem, com evidência em cada etapa; três camadas de checagem (automatizada, revisão automatizada, revisão humana). Operação pós-deploy com IA. O futuro: o que sobra para o engenheiro humano — intenção, julgamento, gosto, responsabilidade.
*Laboratório:* fechar o pipeline do projeto (CI/CD com gates) e preparar a entrega final.
*Fontes:* AI Hero (Software Factories); CS146S (software factory, futuro); AI SDLC (capstone).

**Encontro 10 (sex, 29/01) — Entrega e defesa do projeto final**
Apresentação e defesa: o produto funcionando, o processo (spec, tickets, PRs, harness), as métricas de avaliação e as decisões — incluindo onde o agente errou e como o aluno conteve o erro. Retrospectiva da turma sobre a nova camada da profissão.
*Fontes:* modelo de projeto final do CS146S e capstone do AI SDLC.

## 6. Avaliação

| Componente | Peso | O que é |
|---|---|---|
| Projeto final (produto + processo + defesa) | 50% | Software real entregue e implantado/acessível, com spec, tickets, PRs revisáveis, harness de testes/CI e defesa oral das escolhas |
| Artefatos dos laboratórios | 30% | AGENTS.md, spec/backlog, skill própria, servidor MCP, suíte de testes/CI, relatório de segurança/avaliação — versionados no repositório |
| Exercícios e participação | 20% | Experimento de contexto, revisão cruzada entre pares, retrospectivas |

Critérios transversais: o aluno responde pelo código como se o tivesse escrito à mão; uso de IA é declarado e rastreável nos artefatos; PRs pequenos e revisáveis valem mais que volume de código gerado.

## 7. Bibliografia e referências de desenho

A bibliografia é organizada em três camadas: **leituras dos encontros** (uma principal por encontro, discutida em sala), **bibliografia complementar** (consulta e aprofundamento) e **referências de desenho curricular** (base de preparação do professor; nenhum aluno precisa comprar cursos pagos). Itens marcados como *preprint* devem ter a versão conferida antes do início das aulas.

### 7.1 Leituras dos encontros

| Encontro | Leitura principal | Função |
|---|---|---|
| 1 | KARPATHY, Andrej. Publicação sobre a nova camada de abstração do programador (26 dez. 2025); HASSAN, Ahmed E. et al. *Agentic Software Engineering: Foundational Pillars*. arXiv:2509.06216, 2025 | Tese e mapa da disciplina |
| 2 | LIU, Nelson F. et al. *Lost in the Middle: How Language Models Use Long Contexts*. TACL, 2024 | Evidência empírica da engenharia de contexto |
| 3 | DIAZ, Jessica et al. *Spec-Driven Development for Agentic Software Engineering*. arXiv:2609.00252, 2026 (*preprint*) | Especificação como artefato executável |
| 4 | GLOAGUEN, Thibaud et al. *Evaluating AGENTS.md*. arXiv:2602.11988, 2026 (*preprint*); MODEL CONTEXT PROTOCOL. Especificação oficial (modelcontextprotocol.io) | Avaliação crítica do arquivo que os alunos escrevem; protocolo MCP |
| 5 | BARBASTE, Paul et al. *Harness Engineering: Anatomy, Architecture and Evolution*. arXiv:2609.00006, 2026 (*preprint*) | Harness como disciplina de engenharia |
| 6 | LIU, Jiacheng et al. *Dive into Claude Code*. arXiv:2604.14228, 2026 (*preprint*) | Cinco valores humanos e princípios de desenho |
| 7 | CEMRI, Mert et al. *Why Do Multi-Agent LLM Systems Fail?* arXiv:2503.13657, 2025 | Contrapeso ao paralelismo como fetiche |
| 8 | DEBENEDETTI, Edoardo et al. *AgentDojo*. arXiv:2406.13352, 2024; LI, Zhihao et al. *We Urgently Need Privilege Management in MCP*. arXiv:2507.06250, 2025 | Security de agentes e privilégios em MCP |
| 9 | KAPOOR, Sayash et al. *AI Agents That Matter*. arXiv:2407.01502, 2025; XIA, Chunqiu Steven et al. *Agentless*. FSE, 2025 | Custo, simplicidade e quando não usar agente |
| 10 | BECKER, Joel et al. *Measuring the Impact of AI on Experienced Open-Source Developer Productivity*. METR, 2025 | Produtividade percebida × medida; fechamento empírico |

Leitura transversal de avaliação (Encontros 8–9): JIMENEZ, Carlos E. et al. *SWE-bench*. ICLR, 2024 — com discussão dos limites de benchmarks (variantes não comparáveis, contaminação, testes falhos) e menção a DENG, Xiang et al. *SWE-Bench Pro*. arXiv:2509.16941, 2025.

### 7.2 Bibliografia complementar

- YAO, Shunyu et al. *ReAct*. arXiv:2210.03629, 2023 — ancestral conceitual do loop de agente.
- YANG, John et al. *SWE-agent*. arXiv:2405.15793, 2024; WANG, Xingyao et al. *OpenHands*. ICLR, 2025 — arquiteturas de agentes de código.
- LIU, Fang et al. *Large Language Model-Based Agents for Software Engineering: A Survey*. arXiv:2409.02977; WANG, Yanshu et al. *From Code Completion to Agentic Development*. 2026; HE, Junda; TREUDE, Christoph; LO, David. *LLM-Based Multi-Agent Systems for Software Engineering*. arXiv:2404.04834 — surveys de panorama.
- ZHANG, Qizheng et al. *Agentic Context Engineering*. arXiv:2510.04618, 2026 (*preprint*); HU, Haichuan et al. *Beyond the Model: Demystifying Harness Effects*. arXiv:2609.32459, 2026 (*preprint*).
- EDWARDS, Nicholas; SCHUSTER, Sebastian. *Ask or Assume*. arXiv:2603.26233, 2026 (*preprint*); RICHTER, Cedric et al. *ClarifySDK*. arXiv:2612.04314, 2026 (*preprint*) — apoio ao laboratório “O caçador de premissas”.
- BOUZENIA, Islem et al. *RepairAgent*. ICSE, 2025; RONDON, et al. *Evaluating Agent-based Program Repair at Google*. arXiv:2501.07531, 2025; ALSHAHWAN, Nadia et al. *Automated Unit Test Improvement at Meta*. arXiv:2402.09171, 2024 — estudos de caso industriais.
- HONG, Sirui et al. *MetaGPT*. arXiv:2308.00352, 2024; QIAN, Chen et al. *ChatDev*. ACL, 2024 — primeira geração de multiagentes (menção histórica).
- KWA, Thomas et al. *Measuring AI Ability to Complete Long Software Tasks*. arXiv:2503.14499, 2025.
- CUI, Kevin et al. *The Effects of Generative AI on High-Skilled Work*. 2026; LI, Zhang; HASSAN. *AIDev*. 2026; AGARWAL, He; VASILESCU. *AI IDEs or Autonomous Agents*. arXiv:2601.13597, 2026; ROBBES, Romain et al. *Agentic Much*. TOSEM, 2026 — evidência de campo e adoção.
- HASSAN, Ahmed E. et al. *The Software Engineering Factory*. arXiv:2611.21623, 2026 (*preprint*); HASSAN, Ahmed E. *Agentic Software Engineering* (livro, agenticse-book.github.io) — referência de preparação do professor.
- OWASP. *Top 10 for LLM Applications* — segurança aplicada (prompt injection, vazamento de dados).
- BRASIL. Lei Geral de Proteção de Dados Pessoais (LGPD), Lei nº 13.709/2018 — base jurídica da discussão de privacidade: o que o agente pode ver, enviar e reter.

### 7.3 Referências de desenho curricular

- DONNER, Ed; LIGENCY. *AI Coder: Complete Claude Code & Coding Agents Course*. Udemy — operação das ferramentas.
- DONNER, Ed. *AI SDLC: The AI-Native Software Engineer in the Agentic Era*. Udemy, atualizado em nov. 2026 — ciclo completo em duas semanas.
- ERIC, Mihail. *CS146S: The Modern Software Developer*. Stanford University (themodernsoftware.dev) — espinha acadêmica e modelo de projeto final.
- POCOCK, Matt. *AI Hero* (aihero.dev) — processo de engenharia, AGENTS.md e skills.
- ANTHROPIC. *Building Effective Agents*; *AI-native SDLC playbook*; documentação do Claude Code.
- OPENAI. *A Practical Guide to Building Agents* — guardrails em camadas e intervenção humana.

## 8. Observações

- As ferramentas mudam mensalmente; a disciplina ensina a camada estável (contexto, especificação, harness, avaliação, responsabilidade) usando as ferramentas vigentes como veículo — o aluno sai capaz de trocar de agente sem reaprender o ofício.
- Nenhum aluno precisa comprar os cursos pagos de referência; todo o conteúdo essencial é trabalhado em aula e nas leituras abertas.
