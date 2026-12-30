# 04 — ReAct: Synergizing Reasoning and Acting in Language Models

**Referência:** Yao et al. (2023) — ReAct: Synergizing Reasoning and Acting in Language Models
**Tipo/situação verificada:** Publicado em ICLR 2023, com revisão por pares.
**Fonte primária/manuscrito:** versão publicada em ICLR 2023: https://openreview.net/pdf?id=WE_vluYUL-X; versão arXiv v3: https://arxiv.org/abs/2210.03629v3
**PDF local consultado:** [`04 - Yao et al (2023) - ReAct.pdf`](../referencias/04%20-%20Yao%20et%20al%20(2023)%20-%20ReAct.pdf) (cópia arXiv v3)
**Dias e encontros sugeridos:** D1 (E1–2)

## Problema e objetivo

Combinar raciocínio e ação/interação externa para resolver tarefas que exigem adaptação ao ambiente.

## Principais ideias e conceitos

Intercalar etapas de decisão, ação e observação; usar feedback de ferramentas/ambiente para ajustar próximos passos.

## Contribuições e evidências

No resumo, os autores relatam melhora absoluta de 34% na taxa de sucesso em ALFWorld e de 10% em WebShop em relação aos métodos comparados. São resultados de tarefas interativas específicas, não uma medida de desempenho em engenharia de software.

## Limitações e cuidados

Os experimentos originais não são tarefas de engenharia de software; os resultados não transferem diretamente para agentes atuais.

## Aplicação na disciplina (proposta didática)

Demonstrar ciclo objetivo → ferramenta → observação → próximo passo usando uma operação segura no repositório.

## Verificação em 30/12/2026

- Fontes primárias consultadas: PDF publicado em ICLR 2023 (OpenReview) e PDF arXiv v3, salvo localmente.
- Edição local consultada: arXiv v3, com cabeçalho “Published as a conference paper at ICLR 2023”. SHA-256: `f285b0971ae4a790e402fb93966bed3adde2cf0a04977d08b2b40d6ab0cace69`.
- Histórico de submissão e revisão exibido na fonte: Thu, 6 Oct 2022 01:00:32 UTC (538 KB); Sun, 27 Nov 2022 22:55:54 UTC (538 KB); Fri, 10 Mar 2023 01:00:17 UTC (1,256 KB).
- Primeira submissão, sem equivalência com a revisão consultada: 2022/10/06.
- Título conferido: ReAct: Synergizing Reasoning and Acting in Language Models.
- Autores conferidos: Yao, Shunyu; Zhao, Jeffrey; Yu, Dian; Du, Nan; Shafran, Izhak; Narasimhan, Karthik; Cao, Yuan.
- Situação editorial: Publicado em veículo com revisão por pares.
- Veículo ou referência editorial informada: ICLR 2023. Conferência da publicação em https://openreview.net/pdf?id=WE_vluYUL-X
- DOI editorial: não identificado nos metadados consultados.
- Identificação bibliográfica, autores e situação editorial conferidos. Não foi localizado DOI editorial; OpenReview identifica o artigo publicado.

### Auditoria dos resultados quantitativos

- Resumo, PDF p. 3: os autores relatam melhora **absoluta** de 34% em ALFWorld e 10% em WebShop em relação aos métodos de imitação/aprendizado por reforço então comparados. O PDF publicado em OpenReview apresenta a mesma afirmação na p. 2.
- ALFWorld, PDF p. 8, tabela 3: média de sucesso de 71% no melhor de seis ensaios de ReAct, contra 45% no melhor de seis para Act e 37% no melhor de oito para BUTLER. O texto informa vantagem relativa sobre Act entre 33% e 90% nos seis ensaios controlados, média de 62%. Não confundir essas medidas relativas com a melhora absoluta de 34% do resumo.
- WebShop, PDF p. 8, tabela 4: ReAct obteve 40,0% de taxa de sucesso; Act, 30,1%; IL, 29,1%; IL+RL, 28,7%. O texto descreve a diferença de 10% como absoluta frente à melhor taxa anterior.
- Limite de interpretação: benchmarks e baselines do artigo, com prompting few-shot e modelos disponíveis à época; não sustentam uma expectativa de ganho em tarefas de codificação ou em agentes atuais.

**Selo:** metadados, contexto e números acima localizados no original (páginas 3 e 8 do PDF local; páginas 2 e 8 da edição publicada). Podem ser usados em aula com esses qualificadores e atribuição. A leitura integral crítica da argumentação e dos apêndices ainda não foi concluída.
