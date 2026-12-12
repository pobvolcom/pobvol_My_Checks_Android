
# Current path
$MyPath = $PSScriptRoot

# Source file (Excel)
$excelPath = Join-Path $MyPath "testplan_v1.xlsx"

# Target dir
$outputDir = Join-Path $MyPath "testplan-html"

if (!(Test-Path $outputDir)) {
    New-Item -ItemType Directory -Path $outputDir -Force | Out-Null
}

$rows = Import-Excel -Path $excelPath -NoHeader
$dataRows = $rows | Where-Object { $_.P1 -and $_.P1.ToString().StartsWith("TC-") }

Write-Host "Found $($dataRows.Count) test case rows."

foreach ($row in $dataRows) {
    $testId = $row.P1.ToString().Trim()
    $scenario = if ($row.P2) { $row.P2.ToString().Trim() } else { "" }
    $kunde = if ($row.P3) { $row.P3.ToString().Trim() } else { "" }
    $ort = if ($row.P5) { $row.P5.ToString().Trim() } else { "" }
    $objekt = if ($row.P7) { $row.P7.ToString().Trim() } else { "" }
    $checkliste = if ($row.P9) { $row.P9.ToString().Trim() } else { "" }
    $pruefer = if ($row.P11) { $row.P11.ToString().Trim() } else { "" }
    $deeplink = if ($row.P14) { $row.P14.ToString().Trim() } else { "" }
    $status = if ($row.P16) { $row.P16.ToString().Trim() } else { "Offen" }

    $htmlFileName = "$testId.html"
    # Write-Host $htmlFileName
    $htmlFilePath = Join-Path $outputDir $htmlFileName

    $htmlContent = @"
<!DOCTYPE html>
<html lang="de">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>pobvol My Checks - $testId</title>
  <style>
    body {
      font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto, Helvetica, Arial, sans-serif;
      background-color: #121212;
      color: #e0e0e0;
      padding: 24px;
      margin: 0;
    }
    .card {
      background-color: #1e1e1e;
      border-radius: 16px;
      padding: 24px;
      max-width: 600px;
      margin: 0 auto;
      box-shadow: 0 4px 16px rgba(0,0,0,0.5);
      border: 1px solid #333;
    }
    h1 { color: #82CFFD; font-size: 22px; margin-top: 0; }
    .badge {
      display: inline-block;
      padding: 4px 10px;
      border-radius: 8px;
      font-size: 12px;
      font-weight: bold;
      margin-bottom: 16px;
      background-color: #333;
      color: #fff;
    }
    .status-Erledigt { background-color: #2e7d32; }
    .status-Offen { background-color: #f57c00; }
    .row { margin-bottom: 12px; font-size: 14px; }
    .label { font-weight: bold; color: #a0a0a0; }
    .val { color: #ffffff; }
    .btn {
      display: block;
      margin-top: 24px;
      background-color: #FFE082;
      color: #1C1B1F;
      padding: 14px 20px;
      border-radius: 12px;
      text-decoration: none;
      font-weight: bold;
      font-size: 16px;
      text-align: center;
    }
  </style>
</head>
<body>

  <div class="card">
    <span class="badge status-$status">Status: $status</span>
    <h1>Testfall: $testId - $scenario</h1>

    <div class="row"><span class="label">Kunde:</span> <span class="val">$kunde</span></div>
    <div class="row"><span class="label">Pr&uuml;fort:</span> <span class="val">$ort</span></div>
    <div class="row"><span class="label">Pr&uuml;fobjekt:</span> <span class="val">$objekt</span></div>
    <div class="row"><span class="label">Checkliste:</span> <span class="val">$checkliste</span></div>
    <div class="row"><span class="label">Pr&uuml;fer:</span> <span class="val">$pruefer</span></div>

    <a class="btn" href="$deeplink">&#10148; Erfassung in My Checks starten</a>
  </div>

</body>
</html>
"@

    [System.IO.File]::WriteAllText($htmlFilePath, $htmlContent, [System.Text.Encoding]::UTF8)
    Write-Host "Generated: $htmlFileName"
}
