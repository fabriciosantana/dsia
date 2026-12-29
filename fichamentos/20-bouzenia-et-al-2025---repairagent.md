# 20 — RepairAgent: An Autonomous, LLM-Based Agent for Program Repair

**Referência:** Bouzenia et al. (2025) — RepairAgent: An Autonomous, LLM-Based Agent for Program Repair  
**Tipo/situação verificada:** Publicado em ICSE 2025, com revisão por pares.  
**Fonte primária/manuscrito:** https://arxiv.org/abs/2403.17134  
**PDF esperado:** `20 - Bouzenia et al (2025) - RepairAgent.pdf`  
**Dias e encontros sugeridos:** D5 (E9–10)

## Problema e objetivo

Automatizar reparo de programas oferecendo ao modelo ferramentas e estrutura de execução.

## Principais ideias e conceitos

Middleware de estados finitos, ferramentas de interação e prompts dinâmicos; localizar, compreender, corrigir e validar bugs.

## Contribuições e evidências

164 bugs em Defects4J na avaliação relatada, dos quais 39 não haviam sido corrigidos por técnicas anteriores analisadas.

## Limitações e cuidados

Problemas, linguagem, ferramentas e oráculos de teste específicos; corrigir testes não garante correção semântica.

## Aplicação na disciplina (proposta didática)

Montar loop de reparo conduzido por teste falho, com estados e limite de iterações.

## Verificação acadêmica antes da publicação

- [ ] Conferir versão, autoria e dados bibliográficos no PDF local.
- [ ] Confirmar resultados, comparadores e contexto no texto integral; registrar páginas/seções.
- [ ] Distinguir resultados dos autores e aplicações propostas pelo professor.

Síntese preliminar em paráfrase, reconstruída da pesquisa anterior com os originais disponíveis online, resumos e seções selecionadas. Não é transcrição nem atestado de leitura integral.

## Verificação em 28/12/2026

- Fonte primária consultada: https://arxiv.org/abs/2403.17134v2
- Edição consultada: v2 (edição fixada nesta auditoria).
- Histórico de submissão e revisão exibido na fonte: Mon, 25 Mar 2024 19:17:43 UTC (1,154 KB); Mon, 28 Oct 2024 17:33:27 UTC (518 KB).
- Primeira submissão, sem equivalência com a revisão consultada: 2024/03/25.
- Título conferido: RepairAgent: An Autonomous, LLM-Based Agent for Program Repair.
- Autores conferidos: Bouzenia, Islem; Devanbu, Premkumar; Pradel, Michael.
- Situação editorial: Publicado em veículo com revisão por pares.
- Veículo ou referência editorial informada: ICSE 2025. Conferência da publicação em https://ieeexplore.ieee.org/abstract/document/11029914
- DOI editorial: não identificado nos metadados consultados.
- Leitura integral e correspondência da síntese à edição consultada: pendentes.

### Auditoria dos resultados quantitativos

- 164 bugs em Defects4J na avaliação relatada, dos quais 39 não haviam sido corrigidos por técnicas anteriores analisadas.

Todos os resultados quantitativos listados aguardam localização de página, tabela ou figura no original antes do uso em slides. Nenhum número está liberado por este selo.
