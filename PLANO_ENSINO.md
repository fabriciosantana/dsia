# Plano de ensino — versão de trabalho

**Disciplina:** Desenvolvimento de Software Orientado a Agentes de IA  
**Instituição/modalidade:** Graduação IDP, curso de verão, presencial, Brasília  
**Datas:** 18–29 de janeiro de 2027 (segunda a sexta)  
**Horário:** 08h05–11h40; **carga informada:** 40 horas em dez encontros  
**Pré-requisitos:** programação sólida em uma linguagem e Git/GitHub; notebook próprio e ao menos um agente de código.

Nota administrativa: dez encontros de 3h35 correspondem a 35h50 de relógio. Manter 40 horas conforme informado; confirmar com IDP a convenção de hora-aula e eventual intervalo antes de protocolar o plano oficial. 

## Ementa (proposta para redação institucional)

Desenvolvimento de software com agentes de inteligência artificial: fundamentos de modelos de linguagem e arquitetura de agentes, engenharia de contexto, especificação e decomposição de tarefas, ferramentas e protocolos de integração, engenharia de infraestrutura de execução, testes e integração contínua. Ciclo de vida de software orientado a IA, colaboração e paralelismo entre agentes, avaliação empírica, qualidade, segurança, privacidade e governança. Construção incremental de software real com rastreabilidade, supervisão humana e evidência de qualidade.

## Objetivos de aprendizagem (proposta)

Ao término, o aluno deverá ser capaz de: explicar a arquitetura de um agente; selecionar e manter contexto útil; converter intenção em especificação verificável e tickets; desenvolver extensões/integrações com permissões mínimas; construir um harness com testes e feedback; operar o ciclo completo de software; coordenar e revisar agentes; mensurar qualidade, custo e falhas; identificar riscos e conter ações indevidas; defender um produto versionado e o processo que o produziu.

## Cronograma

As datas e temas seguem o professor. Entregáveis e leituras abaixo são propostas de operacionalização, ainda não uma rubrica final. IDs de leitura correspondem a REFERENCIAS.md.

| Encontro | Data | Tema e resultados esperados | Artefato incremental sugerido | Referências principais / complementares |
|---|---|---|---|---|
| 1 | 18/01, seg | A profissão refatorada; LLM, tokens, contexto, loop e ferramentas | Repositório inicial, intenção do produto, comparação execução manual/agente e log de uma tarefa | 04, 05, 06 / 01, 02, 03, 12 |
| 2 | 19/01, ter | Engenharia de contexto; smart/dumb zone, compactação vs handoff, exploração e AGENTS.md | AGENTS.md mínimo, mapa da codebase e handoff; comparar resultados com/sem contexto | 13, 14, 15 / 06, 16 |
| 3 | 20/01, qua | Grilling, intenção, spec, plano, tickets, modos e permissões | SPEC.md, critérios de aceitação e tickets pequenos; registrar perguntas e decisões | 07, 17 / 18 |
| 4 | 21/01, qui | Skills, hooks, slash commands, MCP; distinguir extensões portáveis | Skill própria, servidor MCP mínimo com ferramenta inofensiva, demonstração e limites | 06, 16 / 31, 12 |
| 5 | 22/01, sex | Harness engineering, TDD com agente, CI, feedback e code review | Testes automatizados, pipeline de CI e PR pequeno, relatório de feedback | 16, 19, 20, 23 / 05, 21, 22 |
| 6 | 25/01, seg | AI SDLC: Plan, Design, Build, Test, Deploy, Maintain; repositório agent-ready | Checklist de readiness, mapa dos seis estágios e primeira iteração de ponta a ponta | 01, 02, 03, 26 / 11 |
| 7 | 26/01, ter | Subagentes, paralelismo, background agents, handoff, AFK/Ralph, revisão | Duas tarefas independentes/delegadas ou execução equivalente; comparar custo e integração; handoff de agente | 09, 24, 25, 26 / 12, 29 |
| 8 | 27/01, qua | Qualidade, safety, security, privacidade, métricas e caçador de premissas | PREMISSAS.md; revisão adversarial controlada, suíte de casos e relatório de avaliação | 08, 09, 17, 18, 27, 30, 31 / 28, 29, 32, 33, 35 |
| 9 | 28/01, qui | Software factory, gates e checagens, operação pós-deploy, papel humano | Pipeline ticket → mudança → testes/review → entrega simulada ou aprovada; plano de operação | 10, 11, 01, 07 / 21, 22, 34, 36 |
| 10 | 29/01, sex | Entrega e defesa: produto, processo, métricas, falhas e contenção | Demonstração, repositório e evidências versionadas, defesa individual/dupla | 08, 32, 33, 35, 36 / 27, 28, 29 |

## Metodologia

Exposição dialogada, demonstrações, laboratório guiado e incremento autêntico de produto. O mesmo código recebe novas camadas de engenharia ao longo das duas semanas. Ferramentas não são requisito fixo de marca; quando viável, demonstrar equivalências. Os estudantes devem testar e explicar os artefatos, explicitar o uso da IA, versionar mudanças e revisar o trabalho de pares. 

Modelo de roteiro (proposta de tempo de relógio; ajustar intervalos e atividades quando necessário):

- 08h05–08h20: abertura, conexão com incremento anterior e objetivos.
- 08h20–09h00: fundamentos e evidências acadêmicas.
- 09h00–09h35: demonstração guiada e análise de falhas.
- 09h35–09h50: intervalo.
- 09h50–11h15: laboratório incremental com demonstração/checkpoints.
- 11h15–11h40: revisão, evidências do entregável e fechamento.

Este modelo totaliza 215 min e inclui 15 min de intervalo; não substitui roteiros específicos ainda a produzir.

## Avaliação

| Componente | Peso | Evidências |
|---|---:|---|
| Projeto final — produto + processo + defesa | 50% | produto funcional, repositório, defesa do raciocínio, resultados, falhas e contenção |
| Artefatos dos laboratórios | 30% | registros versionados de cada incremento, testes, specs, reviews, métricas, segurança |
| Exercícios e participação | 20% | discussão de literatura, demonstrações, justificativas e revisão cruzada |

Critérios transversais confirmados: responsabilidade pelo código como próprio; uso de IA declarado e rastreável; PRs pequenos e revisáveis valem mais que volume gerado. Não definir subpesos nem notas sem rubrica aprovada.

## Cinco valores como evidência

- Autoridade humana: gates, revisão e aprovação.
- Safety/security/privacidade: limites de execução, dados e credenciais protegidos, ataques controlados e simulados.
- Execução confiável: testes reproduzíveis, comparação de resultados e registre falhas.
- Ampliação: avaliar capacidade e tempo total incluindo revisão.
- Adaptabilidade: regras e workflows portáveis, justificando escolhas pelo contexto.

## Projeto final (conceito, ainda sem enunciado fechado)

Cada aluno ou dupla seleciona um problema e constrói produto real, pequeno o suficiente para o período. O processo deve ser observável por intenção, spec, tickets, commits/PRs, critérios de aceitação, CI, harness, validação e relatório final. Exigir defesa das decisões humanas e do tratamento de falhas, sem obrigar ferramenta paga.

## Bibliografia e leituras

Ver REFERENCIAS.md e fichamentos/ para o catálogo acadêmico; leitura obrigatória exata, páginas e versões ainda devem ser selecionadas após conferência dos originais. As fontes de desenho curricular não substituem evidência científica.
