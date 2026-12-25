#
# Script:          pss-import-sql-files.ps1
# Task:            Import sql-files to SQLite database (mychecksdb.sqlite3)
#
# This file is part of the software solution pobvol My Checks, developed in 2026
# Copyright © 2026 Volker Pobloth, pobvol Software Services
#
#---------------------------------------------------------------------------------------

$ErrorActionPreference = "Stop"

# Current path
$MyPath = $PSScriptRoot

# Database file name
$MyDB = Join-Path $MyPath "mychecksdb.sqlite3"

# Dump file name
$MyDBDumpFile = Join-Path $MyPath "mychecksdb_dump.sql"

# Log file name
$strLogfile = Join-Path $MyPath "log.txt"

# SQLite CLI executable
$sqliteExe = "C:\Programme\SQLite\sqlite3.exe"

#---------------------------------------------------------------------------------------
# Logging & Error Handling Helpers
#---------------------------------------------------------------------------------------
Function LogWrite {
    Param (
        [string]$strMessage,
        [switch]$IsError,
        [switch]$BestEffortLog
    )

    $strCurrentDateTime = Get-Date -Format "dd.MM.yyyy HH:mm:ss"
    $strValue = "$strCurrentDateTime  $strMessage"

    if ($IsError) {
        Write-Host $strMessage -ForegroundColor Red
    } else {
        Write-Host $strMessage
    }

    try {
        Add-Content -Path $strLogfile -Value $strValue -Encoding UTF8 -ErrorAction Stop
    } catch {
        $logErr = "ERROR: Could not write to log file '$strLogfile': $($_.Exception.Message)"
        Write-Host $logErr -ForegroundColor Red
        if (-not $BestEffortLog) {
            Write-Host "pobvol My Checks: Processing aborted due to a logging/storage error." -ForegroundColor Red
            exit 1
        }
    }
}

Function Fail-Script {
    Param (
        [Parameter(Mandatory = $true)]
        [string]$ErrorMessage
    )

    LogWrite "ERROR: $ErrorMessage" -IsError -BestEffortLog
    LogWrite "pobvol My Checks: Processing aborted due to an error." -IsError -BestEffortLog
    exit 1
}

#---------------------------------------------------------------------------------------
# Helper Function to Execute sqlite3.exe with Strict Error Detection
#---------------------------------------------------------------------------------------
Function Invoke-Sqlite3 {
    Param (
        [Parameter(Mandatory = $true)]
        [string]$SqliteExePath,
        [Parameter(Mandatory = $true)]
        [string]$DatabasePath,
        [Parameter(Mandatory = $true)]
        [string[]]$SqlCommands
    )

    $psi = New-Object System.Diagnostics.ProcessStartInfo
    $psi.FileName = $SqliteExePath
    $psi.UseShellExecute = $false
    $psi.RedirectStandardOutput = $true
    $psi.RedirectStandardError = $true
    $psi.CreateNoWindow = $true
    $psi.StandardOutputEncoding = [System.Text.Encoding]::UTF8
    $psi.StandardErrorEncoding = [System.Text.Encoding]::UTF8

    $argList = New-Object System.Collections.Generic.List[string]
    $argList.Add("-bail")
    $argList.Add("-cmd")
    $argList.Add('".timeout 5000"')
    $argList.Add('"' + ($DatabasePath -replace '"', '\"') + '"')
    foreach ($cmd in $SqlCommands) {
        $argList.Add('"' + ($cmd -replace '"', '\"') + '"')
    }
    $psi.Arguments = $argList -join " "

    $proc = New-Object System.Diagnostics.Process
    $proc.StartInfo = $psi

    try {
        if (-not $proc.Start()) {
            throw "Failed to start SQLite process: $SqliteExePath"
        }

        $stdOutTask = $proc.StandardOutput.ReadToEndAsync()
        $stdErrTask = $proc.StandardError.ReadToEndAsync()
        $proc.WaitForExit()

        $stdOut = $stdOutTask.GetAwaiter().GetResult()
        $stdErr = $stdErrTask.GetAwaiter().GetResult()
        $exitCode = $proc.ExitCode
    } finally {
        $proc.Dispose()
    }

    return [PSCustomObject]@{
        ExitCode = $exitCode
        StdOut   = if ($null -ne $stdOut) { $stdOut.Trim() } else { "" }
        StdErr   = if ($null -ne $stdErr) { $stdErr.Trim() } else { "" }
    }
}

#---------------------------------------------------------------------------------------
# Helper Function for File Sync (Google Drive -> Local Subfolders)
#---------------------------------------------------------------------------------------
Function Sync-DriveFiles {
    Param (
        [string]$SourceDir,
        [string]$TargetDir,
        [string]$Filter
    )

    if (Test-Path -LiteralPath $SourceDir) {
        try {
            if (-not (Test-Path -LiteralPath $TargetDir)) {
                New-Item -ItemType Directory -Path $TargetDir -Force -ErrorAction Stop | Out-Null
            }

            $files = Get-ChildItem -LiteralPath $SourceDir -Filter $Filter -File -ErrorAction Stop | Sort-Object Name
        } catch {
            Fail-Script "Error accessing sync directories ('$SourceDir' -> '$TargetDir'): $($_.Exception.Message)"
        }

        foreach ($f in $files) {
            $targetFilePath = Join-Path $TargetDir $f.Name
            LogWrite "Copying file: $($f.FullName) to $targetFilePath"

            try {
                Copy-Item -LiteralPath $f.FullName -Destination $targetFilePath -Force -ErrorAction Stop
                $copiedItem = Get-Item -LiteralPath $targetFilePath -ErrorAction Stop
                if ($copiedItem.Length -ne $f.Length) {
                    throw "File size mismatch after copy (source: $($f.Length) bytes, target: $($copiedItem.Length) bytes)."
                }
                Remove-Item -LiteralPath $f.FullName -Force -ErrorAction Stop
            } catch {
                Fail-Script "Error syncing file '$($f.Name)' to '$targetFilePath': $($_.Exception.Message)"
            }
        }
    } else {
        LogWrite "Source directory not found (Google Drive offline?): $SourceDir"
    }
}

#---------------------------------------------------------------------------------------
# Main Processing
#---------------------------------------------------------------------------------------
try {
    LogWrite ""
    LogWrite "pobvol My Checks: pss-import-sql-files.ps1 started ...."
    LogWrite "Current folder: $MyPath"
    LogWrite "SQLite db: $MyDB"
    LogWrite "Log file: $strLogfile"

    #---------------------------------------------------------------------------
    # 1. Sync Folders from Google Drive
    #---------------------------------------------------------------------------
    $GdriveBase = "G:\Meine Ablage\pobvolMyChecks"

    Sync-DriveFiles -SourceDir (Join-Path $GdriveBase "dbbackup")  -TargetDir (Join-Path $MyPath "dbbackup")  -Filter "*.*"
    Sync-DriveFiles -SourceDir (Join-Path $GdriveBase "pdf")       -TargetDir (Join-Path $MyPath "pdf")       -Filter "*.pdf"
    Sync-DriveFiles -SourceDir (Join-Path $GdriveBase "documents") -TargetDir (Join-Path $MyPath "documents") -Filter "*.pdf"
    Sync-DriveFiles -SourceDir (Join-Path $GdriveBase "pictures")  -TargetDir (Join-Path $MyPath "pictures")  -Filter "*.*"
    Sync-DriveFiles -SourceDir (Join-Path $GdriveBase "sql")       -TargetDir (Join-Path $MyPath "sql")       -Filter "*.sql"
    Sync-DriveFiles -SourceDir (Join-Path $GdriveBase "sql")       -TargetDir (Join-Path $MyPath "sql")       -Filter "*.txt"
    Sync-DriveFiles -SourceDir (Join-Path $GdriveBase "sql")       -TargetDir (Join-Path $MyPath "sql")       -Filter "*.sha256"
    Sync-DriveFiles -SourceDir (Join-Path $GdriveBase "sql")       -TargetDir (Join-Path $MyPath "pictures")  -Filter "*.jpg"
    Sync-DriveFiles -SourceDir (Join-Path $GdriveBase "sql")       -TargetDir (Join-Path $MyPath "documents") -Filter "*.pdf"

    #---------------------------------------------------------------------------
    # 2. Validate SQLite Database and Executable
    #---------------------------------------------------------------------------
    if (-not (Test-Path -LiteralPath $MyDB -PathType Leaf)) {
        Fail-Script "Missing database file: $MyDB"
    }

    if (-not (Test-Path -LiteralPath $sqliteExe -PathType Leaf)) {
        Fail-Script "SQLite executable not found at: $sqliteExe"
    }

    #---------------------------------------------------------------------------
    # 3. Import SQL file(s) (Sorted by Name)
    #---------------------------------------------------------------------------
    $MyImportPath = Join-Path $MyPath "sql"

    if (Test-Path -LiteralPath $MyImportPath) {
        # Get all sql files sorted alphabetically/numerically (e.g., 001.sql, 002.sql)
        $files = Get-ChildItem -LiteralPath $MyImportPath -Filter "*.sql" -File -ErrorAction Stop | Sort-Object Name

        foreach ($f in $files) {
            $sqlPathForSqlite = $f.FullName -replace '\\', '/'
            $readCmd = ".read `"$sqlPathForSqlite`""
            $outfile = "$($f.FullName).done"

            LogWrite "Importing SQL file: $($f.Name)"

            try {
                $result = Invoke-Sqlite3 -SqliteExePath $sqliteExe -DatabasePath $MyDB -SqlCommands @($readCmd)
            } catch {
                Fail-Script "Failed to execute sqlite3 for '$($f.Name)': $($_.Exception.Message)"
            }

            $hasSqlError = ($result.ExitCode -ne 0) -or
                (-not [string]::IsNullOrWhiteSpace($result.StdErr)) -or
                ($result.StdOut -match '(?im)^(Error|Parse error|Runtime error):')

            if ($hasSqlError) {
                $details = New-Object System.Collections.Generic.List[string]
                $details.Add("ExitCode=$($result.ExitCode)")
                if (-not [string]::IsNullOrWhiteSpace($result.StdErr)) {
                    $details.Add("StdErr=$($result.StdErr)")
                }
                if (-not [string]::IsNullOrWhiteSpace($result.StdOut)) {
                    $details.Add("StdOut=$($result.StdOut)")
                }
                Fail-Script "SQLite error while importing '$($f.Name)' ($($details -join '; ')). File was NOT renamed to .done."
            }

            if (-not [string]::IsNullOrWhiteSpace($result.StdOut)) {
                LogWrite "Result from sqlite3: $($result.StdOut)"
            }

            # Rename processed file to .done only after successful import
            try {
                Move-Item -LiteralPath $f.FullName -Destination $outfile -Force -ErrorAction Stop
                LogWrite "Successfully processed and renamed to: $(Split-Path $outfile -Leaf)"
            } catch {
                Fail-Script "SQL file '$($f.Name)' was imported, but renaming to '$(Split-Path $outfile -Leaf)' failed: $($_.Exception.Message)"
            }
        }
    }

    #---------------------------------------------------------------------------
    # 4. Create a Database Dump (Write to temp file first, then replace atomically)
    #---------------------------------------------------------------------------
    $tmpDumpFile = "$MyDBDumpFile.tmp"
    $tmpDumpPathForSqlite = $tmpDumpFile -replace '\\', '/'

    LogWrite "Creating database dump file: $MyDBDumpFile"
    try {
        if (Test-Path -LiteralPath $tmpDumpFile) {
            Remove-Item -LiteralPath $tmpDumpFile -Force -ErrorAction Stop
        }

        $dumpResult = Invoke-Sqlite3 -SqliteExePath $sqliteExe -DatabasePath $MyDB -SqlCommands @(
            ".output `"$tmpDumpPathForSqlite`"",
            ".dump"
        )

        $hasDumpError = ($dumpResult.ExitCode -ne 0) -or
            (-not [string]::IsNullOrWhiteSpace($dumpResult.StdErr)) -or
            (-not (Test-Path -LiteralPath $tmpDumpFile -PathType Leaf)) -or
            ((Get-Item -LiteralPath $tmpDumpFile -ErrorAction Stop).Length -eq 0)

        if ($hasDumpError) {
            $details = New-Object System.Collections.Generic.List[string]
            $details.Add("ExitCode=$($dumpResult.ExitCode)")
            if (-not [string]::IsNullOrWhiteSpace($dumpResult.StdErr)) {
                $details.Add("StdErr=$($dumpResult.StdErr)")
            }
            if (-not [string]::IsNullOrWhiteSpace($dumpResult.StdOut)) {
                $details.Add("StdOut=$($dumpResult.StdOut)")
            }
            throw "SQLite dump failed ($($details -join '; '))."
        }

        Move-Item -LiteralPath $tmpDumpFile -Destination $MyDBDumpFile -Force -ErrorAction Stop
        LogWrite "Database dump created successfully."
    } catch {
        if (Test-Path -LiteralPath $tmpDumpFile) {
            try { Remove-Item -LiteralPath $tmpDumpFile -Force -ErrorAction SilentlyContinue } catch {}
        }
        Fail-Script "Error creating database dump '$MyDBDumpFile': $($_.Exception.Message)"
    }

    #---------------------------------------------------------------------------
    LogWrite "pobvol My Checks: pss-import-sql-files.ps1 finished ...."
    LogWrite ""
    exit 0
} catch {
    Fail-Script "Unexpected error: $($_.Exception.Message)"
}
