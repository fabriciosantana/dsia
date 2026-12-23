param(
    [string]$Origem = 'D:\Users\ffsant\Downloads\DSIA - Referencias academicas',
    [string]$Destino = (Join-Path (Split-Path -Parent $PSScriptRoot) 'referencias')
)

$ErrorActionPreference = 'Stop'
$manifesto = Join-Path (Split-Path -Parent $PSScriptRoot) 'referencias\manifesto.csv'

function Test-Pdf([string]$Arquivo) {
    if (-not (Test-Path -LiteralPath $Arquivo -PathType Leaf)) { return $false }
    $stream = [IO.File]::OpenRead($Arquivo)
    try {
        if ($stream.Length -lt 100) { return $false }
        $header = New-Object byte[] 5
        [void]$stream.Read($header, 0, 5)
        if ([Text.Encoding]::ASCII.GetString($header) -ne '%PDF-') { return $false }
        $len = [int][Math]::Min(8192, $stream.Length)
        $tail = New-Object byte[] $len
        [void]$stream.Seek(-$len, [IO.SeekOrigin]::End)
        [void]$stream.Read($tail, 0, $len)
        return ([Text.Encoding]::ASCII.GetString($tail).Contains('%%EOF'))
    } finally { $stream.Dispose() }
}

if (-not (Test-Path -LiteralPath $Origem -PathType Container)) {
    throw "Pasta de origem nao encontrada: $Origem. Informe o caminho correto com -Origem."
}
if (-not (Test-Path -LiteralPath $manifesto -PathType Leaf)) {
    throw "Manifesto nao encontrado: $manifesto"
}
$Origem = (Resolve-Path -LiteralPath $Origem).Path
[void](New-Item -Path $Destino -ItemType Directory -Force)
$Destino = (Resolve-Path -LiteralPath $Destino).Path
if ($Origem -eq $Destino) { throw 'Origem e destino devem ser pastas diferentes.' }

$itens = @(Import-Csv -LiteralPath $manifesto -Encoding UTF8)
if ($itens.Count -ne 36) { throw 'Manifesto deve conter exatamente 36 referencias.' }
if (@($itens.NomePDF | Sort-Object -Unique).Count -ne 36) { throw 'Nomes duplicados no manifesto.' }
$resultados = @()
foreach ($item in $itens) {
    $nome = $item.NomePDF
    if ([IO.Path]::GetFileName($nome) -ne $nome -or $nome -notmatch '^\d{2} - .+\.pdf$') {
        throw "Nome inesperado no manifesto: $nome"
    }
    $de = Join-Path $Origem $nome
    $para = Join-Path $Destino $nome
    $status = ''; $hash = ''; $bytes = 0; $obs = ''
    try {
        if (-not (Test-Path -LiteralPath $de -PathType Leaf)) {
            $status = 'Ausente na origem'
            $obs = 'Verificar o nome ou usar o downloader original.'
        } elseif (-not (Test-Pdf $de)) {
            $status = 'Origem invalida'
            $obs = 'Assinatura PDF ou EOF nao encontrado.'
        } else {
            $hash = (Get-FileHash -LiteralPath $de -Algorithm SHA256).Hash
            $bytes = (Get-Item -LiteralPath $de).Length
            if (Test-Path -LiteralPath $para) {
                if ((Test-Path -LiteralPath $para -PathType Leaf) -and
                    (Test-Pdf $para) -and
                    ((Get-FileHash -LiteralPath $para -Algorithm SHA256).Hash -eq $hash)) {
                    $status = 'Ja importado'
                } else {
                    $status = 'Destino divergente'
                    $obs = 'Arquivo existente preservado; revisar manualmente.'
                }
            } else {
                # File.Copy with overwrite=false prevents replacement even in case of a race.
                [IO.File]::Copy($de, $para, $false)
                if ((Test-Pdf $para) -and ((Get-FileHash -LiteralPath $para -Algorithm SHA256).Hash -eq $hash)) {
                    $status = 'Importado'
                } else {
                    $status = 'Falha de verificacao'
                    $obs = 'Inspecionar copia; nenhum arquivo sera removido automaticamente.'
                }
            }
        }
    } catch {
        $status = 'Erro'
        $obs = $_.Exception.Message
    }
    $resultados += [pscustomobject]@{
        ID=$item.ID; NomePDF=$nome; Status=$status; BytesOrigem=$bytes; SHA256Origem=$hash; Observacao=$obs
    }
    Write-Host "[$($item.ID)/36] $status - $nome"
}
$relatorio = Join-Path $Destino ('relatorio-importacao-' + (Get-Date -Format 'yyyyMMdd-HHmmss') + '-' + [Guid]::NewGuid().ToString('N').Substring(0,8) + '.csv')
$resultados | Export-Csv -LiteralPath $relatorio -NoTypeInformation -Encoding UTF8
$resultados | Group-Object Status | Select-Object Name, Count | Format-Table -AutoSize
Write-Host "Relatorio: $relatorio"
Write-Host 'Originais preservados. A verificacao do formato PDF nao confirma o conteudo bibliografico.'
if (@($resultados | Where-Object { $_.Status -notin @('Importado','Ja importado') }).Count -gt 0) {
    Write-Warning 'Ha referencias pendentes. Revise o relatorio.'
    exit 2
}
exit 0
