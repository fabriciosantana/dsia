# Contexto consolidado do projeto [IDP] DSIA

Data de consolidação: 23/12/2026. Este arquivo contém o contexto relevante ao curso; consulte AGENTS.md para as instruções completas e PLANO_ENSINO.md para a sequência de aulas.

## 1. Situação

O professor planeja uma disciplina presencial de verão para a graduação no IDP em Brasília, voltada a estudantes que já programam e conhecem Git/GitHub. O período é 18–29/01/2027, de segunda a sexta, 08h05–11h40, carga institucional de 40 horas, 10 dias e 20 encontros. Cada estudante ou dupla constrói um produto real e incremental ao longo dos encontros, não uma série de exercícios isolados.

## 2. Tese autoral e vocabulário

A camada programável de abstração descrita por Andrej Karpathy em 26/12/2025 reorganiza a atividade do desenvolvedor: o trabalho passa por formular o objetivo, organizar contexto, ferramentas e limites e julgar a solução em vez de simplesmente digitar código. A tese não é que a engenharia clássica desapareceu; testes, arquitetura, decomposição, especificação, integração, manutenção e responsabilidade tornam-se ainda mais importantes.

- **Agente**: sistema que usa um modelo, contexto, ferramentas, ciclo de execução e estado para agir em busca de um objetivo. Modelo != agente.
- **Context engineering**: engenharia de contexto; seleção, organização, compressão, recuperação e atualização das informações que sustentam decisões do agente.
- **Smart zone / dumb zone**: vocabulário pedagógico de Matt Pocock para comparar comportamento com contexto adequado e comportamento degradado; não confundir com limiares empíricos universais.
- **Compaction / handoff**: compactação resume contexto dentro do fluxo; handoff transfere informação essencial para outro agente/sessão por artefatos duráveis. Este pacote é um exemplo de handoff.
- **Spec-driven development**: desenvolvimento orientado a especificação; converte intenção em requisitos e critérios verificáveis, expõe ambiguidades e decompõe trabalho.
- **Harness engineering**: engenharia da infraestrutura que circunda o modelo, incluindo ferramentas, estado, execução, permissões, feedback, validação e observabilidade; resultado confiável depende do sistema inteiro.
- **Skills, hooks, slash commands, MCP e LSP**: capacidades reutilizáveis, gatilhos de automação, comandos, protocolo de conexão a ferramentas e serviços de linguagem. MCP é Model Context Protocol; LSP é Language Server Protocol.
- **Agent-ready repo**: repositório inteligível e operável com instruções, dependências reproduzíveis, testes, CI, documentação útil, limites de ação e observabilidade.
- **Software factory**: processo controlado de transformação de intenção/ticket em mudança verificável, revisável, implantável e monitorável, com gates e autoridade humana.
- **AFK/Ralph**: padrões de execução prolongada ou iterativa com autonomia limitada; não implicam liberar acesso irrestrito.
- **Safety / security / privacidade**: prevenção de dano acidental; defesa contra adversário; governança de acesso, uso e retenção de dados, respectivamente.

O humano responde por intenção, julgamento, gosto e responsabilidade. O agente executa. Evitar tratar volume de código como qualidade ou produtividade.

## 3. Fundamentos curriculares já definidos

- Karpathy: mapa de competências da nova camada. Localizar e verificar a publicação original antes de citar literalmente.
- Stanford, CS146S: The Modern Software Developer (Mihail Eric, https://themodernsoftware.dev/): referência acadêmico-curricular pública.
- Matt Pocock, AI Hero (https://aihero.dev/): fluxo intenção/discussão/documentação → specification → tickets → implementação → revisão → retrospectiva; TDD e feedback.
- Ed Donner, Udemy, AI Coder: Complete Claude Code & Coding Agents Course e AI SDLC: The AI-Native Software Engineer in the Agentic Era: inspiração operacional e ciclo Plan, Design, Build, Test, Deploy, Maintain; professor inscrito; não reproduzir conteúdos pagos.
- Liu et al. Dive into Claude Code (ref. 06): fundamenta os cinco valores e serve de estudo arquitetural. Trata-se de artigo de pesquisa; conferir versão e situação editorial antes de apresentar como revisado por pares.

As fontes acima informam uma síntese autoral; não transformam a disciplina em tutorial de uma marca.

## 4. Valores transversais

Autoridade decisória humana; safety, security e privacidade; execução confiável; ampliação de capacidades; adaptabilidade contextual. Para cada aula/laboratório, indicar como pelo menos um se materializa em uma decisão ou artefato observável. Em todas as atividades, pedir rastreabilidade do uso do agente, evidência de validação e justificativa do humano.

## 5. Decisões da pesquisa bibliográfica

A pesquisa anterior selecionou 36 referências numeradas. O script original baixou 36 arquivos, com fallback quando alguns servidores devolveram 403 ou falha de revogação TLS. O log informado pelo professor registrou “Downloaded 36”, pasta `D:\Users\ffsant\Downloads\DSIA - Referencias academicas`, relatório `resultado-download-20261223-120302.csv`. A conclusão é que o usuário tem os arquivos; a integridade individual e o texto dos PDFs não foram revalidados neste handoff.

Foram elaborados fichamentos preliminares em português, com problema, ideias, contribuições, evidências, ressalvas e associação às aulas, organizados em REFERENCIAS.md e fichamentos/. A pesquisa anterior utilizou fontes acadêmicas online, abstracts e seções selecionadas; não afirmou leitura integral página a página. As citações de cada material didático devem ser verificadas no PDF antes de incorporar dados, frases ou resultados.

### Síntese transversal da pesquisa

1. Arquitetura: modelo, loop, ferramenta, memória, interface e permissões são componentes diferentes. ReAct (04), SWE-agent (05), OpenHands (12), Dive into Claude Code (06), Harness Engineering (16).
2. Contexto: posição e relevância da informação afetam desempenho; instruções longas não asseguram melhoria. Lost in the Middle (13), ACE (14), AGENTS.md (15).
3. Intenção: especificar implica explicitar ambiguidades, perguntar, decompor e definir aceitação. Spec-driven (07), Ask or Assume (17), ClarifySDK (18).
4. Harness: comparar alternativas simples e agentic, isolar contribuição da infraestrutura, usar testes e feedback. Agentless (19), RepairAgent (20), Beyond the Model (21), trabalhos de Google (22) e Meta (23).
5. Multiagentes: divisão de papéis não garante coordenação; diagnósticos e verificação são necessários. MetaGPT (24), ChatDev (25), revisão (26), MAST (09).
6. Avaliação: acurácia funcional, custo, latência, confiabilidade, qualidade do processo e generalização. AI Agents That Matter (08), SWE-bench (27), SWE-Bench Pro (28), METR (29).
7. Segurança: separe dados de instruções, controle acesso e avalie ataques indiretos. AgentDojo (30), privilégios MCP (31).
8. Produtividade e qualidade: evidência depende de tipo de ferramenta, tarefa, experiência, contexto e métricas. METR (32), experimentos Cui (33), AIDev (34), AI IDEs (35), Agentic Much (36).
9. Processo e governança: responsabilidade, auditabilidade, validação e controle de transições. Hassan (01, 10, 11), surveys (02, 03), spec (07).
10. Conclusão: autonomia não é objetivo isolado. A meta é uma mudança de software confiável, revisável e sustentada por evidência sob responsabilidade humana.

## 6. Acordos vs. propostas

O calendário, temas dos encontros, fio condutor, pesos 50/30/20, valores e pré-requisitos seguem as instruções explícitas do professor. A organização deste repositório, mapeamento de leituras por encontro, entregáveis semanais sugeridos e sequência de produção são recomendações. Não foram definidos linguagem/toolchain obrigatória, tamanho da turma, disponibilidade de contas/créditos, formato final de submissão institucional, rubrica detalhada ou enunciado único de produto. Não inventar essas decisões.

## 7. Próximo passo

Validar leituras nucleares para cada encontro e elaborar os roteiros completos (com tempo, falas, demonstração, laboratório, evidências e critérios). Fechar rubrica antes de publicar o plano aos alunos.
