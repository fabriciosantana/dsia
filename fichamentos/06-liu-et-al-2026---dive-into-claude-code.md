# 06 — Dive into Claude Code

**Referência:** Liu et al. (2026) — Dive into Claude Code
**Tipo/situação:** preprint / relatório técnico no arXiv; não encontrei indicação de publicação em periódico ou conferência revisada por pares. A página do arXiv chama o trabalho de “Tech report”.
**Fonte primária:** versão v3 do arXiv: https://arxiv.org/abs/2604.14228v3. DOI emitido para o registro arXiv: https://doi.org/10.48550/arXiv.2604.14228.
**PDF local consultado:** [`06 - Liu et al (2026) - Dive into Claude Code.pdf`](../referencias/06%20-%20Liu%20et%20al%20(2026)%20-%20Dive%20into%20Claude%20Code.pdf)
**Dias e encontros sugeridos:** D1 (E1–2), D2 (E3–4), D4 (E7–8), D5 (E9–10), D8 (E15–16)

## Problema e objetivo

Estudar a arquitetura concreta de um agente de código para entender como princípios de desenho sustentam valores humanos.

## Principais ideias e conceitos

Cinco valores: autoridade humana; safety, security e privacidade; confiabilidade; ampliação; adaptação contextual. Mapeamento de mecanismos como permissões, compactação, skills, hooks, MCP, plugins, subagentes e logs.

## Contribuições e evidências

Análise arquitetural que organiza cinco valores humanos em 13 princípios de desenho e compara Claude Code, OpenClaw e Hermes Agent. O artigo repete uma estimativa comunitária de que 1,6% do código seria lógica de decisão e 98,4% infraestrutura; não apresenta esse percentual como medição própria reproduzível.

## Limitações e cuidados

Preprint e análise de implementações em mudança; proporção depende da versão e classificação e não deve ser extrapolada.

## Aplicação na disciplina (proposta didática)

Referência central da disciplina: identificar mecanismos e associá-los aos cinco valores. Exercício: revisar permissões e eventos de um agente.

## Verificação em 30/12/2026

- Fonte primária consultada: PDF arXiv v3, salvo localmente. SHA-256: `342327ca7c0b1fe4e4ebbe04fecf9c1624eff113eaddb3067eba8bb3859fddad`.
- Edição consultada: v3, revisada em 10/10/2026; 55 páginas no PDF baixado.
- Histórico de submissão e revisão exibido na fonte: Tue, 14 Apr 2026 17:59:37 UTC (573 KB); Thu, 2 Jul 2026 17:12:13 UTC (585 KB); Sat, 10 Oct 2026 17:26:32 UTC (602 KB).
- Primeira submissão, sem equivalência com a revisão consultada: 2026/04/14.
- Título conferido: Dive into Claude Code: The Design Space of Today's and Future AI Agent Systems.
- Título conferido: Dive into Claude Code: The Design Space of Today’s and Future AI Agent Systems.
- Situação editorial: preprint / relatório técnico. A página arXiv não informa aceite ou publicação em veículo revisado por pares. O DOI 10.48550/arXiv.2604.14228 identifica o registro arXiv, não comprova publicação editorial.
- Autores conferidos: Jiacheng Liu; Xiaohan Zhao; Xinyi Shang; Zhiqiang Shen. Liu e Zhao são indicados como contribuições iguais; Shen é o autor correspondente.
- Mudança de escopo na v3: comparação arquitetural com dois sistemas de código aberto, OpenClaw e Hermes Agent (resumo, PDF p. 1; discussão na seção 10). A síntese inicial mais curta não mencionava Hermes.
- A conferência deste turno cobre metadados, quadro de princípios, estimativa de composição do código e metodologia declarada. Não equivale a leitura crítica integral de todas as seções e referências.

### Auditoria dos resultados quantitativos

- Treze princípios de desenho: confirmados na tabela 1, PDF p. 4, e no resumo da p. 1. São uma síntese analítica dos autores, não treze resultados experimentais.
- Percentuais 1,6%/98,4%: no PDF p. 6, os autores atribuem a proporção a “community analysis of the extracted source”; voltam a repeti-la na p. 33. O apêndice p. 52 classifica alegações reconstruídas a partir de análise comunitária como Tier C. O artigo não identifica ali uma fonte específica nem fornece procedimento de contagem reproduzível para essa estimativa.
- Contexto da análise de código descrita pelos autores: o apêndice, PDF p. 52, informa snapshot Claude Code v2.1.88 e corpus de aproximadamente 1.884 arquivos / 512 mil linhas TypeScript. Esses números caracterizam o corpus analisado; não estabelecem, por si, o denominador ou o método usado para estimar 1,6%/98,4%.
- Limite: a arquitetura representa um snapshot e depende de funcionalidades e *feature flags*. O próprio apêndice p. 52 diz que a análise estática não confirma intenção interna, prevalência em execução, flags de produção ou comportamento não publicado. A v3 também contrasta snapshots específicos de OpenClaw e Hermes; não é um padrão universal.

**Selo:** versão, autoria, situação de preprint e os 13 princípios foram conferidos no original. O percentual 1,6%/98,4% está localizado, mas é uma estimativa comunitária de Tier C sem método reproduzível descrito; não usar como medida quantitativa estabelecida. Se aparecer em aula, identificá-lo expressamente como estimativa citada pelo artigo e explicar essa limitação.
