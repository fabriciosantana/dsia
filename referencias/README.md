# Referências acadêmicas — arquivos PDF

Esta pasta foi preparada para os 36 documentos da bibliografia. Veja os IDs e nomes exatos em REFERENCIAS.md. Os PDFs não estão incluídos no pacote exportado.

Na raiz do projeto, execute:

```powershell
powershell -NoProfile -ExecutionPolicy RemoteSigned -File ".\scripts\importar_referencias.ps1" -Origem "D:\Users\ffsant\Downloads\DSIA - Referencias academicas"
```

A importação copia somente os 36 nomes esperados, verifica assinatura PDF e final de arquivo, calcula SHA-256, informa arquivos ausentes ou divergentes e não sobrescreve. A validação do formato não confirma o conteúdo bibliográfico.

Se necessário, baixe apenas os faltantes usando o script original (requer internet e curl.exe):

```powershell
powershell -NoProfile -ExecutionPolicy RemoteSigned -File ".\scripts\baixar_referencias_DSIA.ps1" -Destination (Join-Path (Get-Location) "referencias")
```

Não desabilite a verificação TLS. O script original já prevê URLs de fallback. O log anterior mostrou 36 downloads bem-sucedidos. Mantenha os PDFs localmente e respeite as licenças e direitos de acesso.
