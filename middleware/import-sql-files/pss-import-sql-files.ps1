#
# Script:          pss-import-sql-files.ps1
# Task:            Import sql-files to SQLite database (mychecksdb.sqlite3)
# 
# This file is part of the software solution pobvol My Checks, developed in 2026 
# Copyright © 2026 Volker Pobloth, pobvol Software Services
#
#---------------------------------------------------------------------------------------

Function LogWrite {
    Param ([string]$strMessage)
    $strCurrentDateTime = Get-Date -Format "dd.MM.yyyy HH:mm:ss"
    $strValue = "$strCurrentDateTime  $strMessage"
    Add-Content -Path $strLogfile -Value $strValue
    Write-Host $strMessage
}
#---------------------------------------------------------------------------------------

# Current path
$MyPath = $PSScriptRoot

# Database file name
$MyDB = Join-Path $MyPath "mychecksdb.sqlite3"

# Dump file name
$MyDBDumpFile = Join-Path $MyPath "mychecksdb_dump.sql"

# Log file name
$strLogfile = Join-Path $MyPath "log.txt"

# Error flag
$strError = ""

#---------------------------------------------------------------------------

LogWrite ""
LogWrite "pobvol My Checks: pss-import-sql-files.ps1 started ...."
LogWrite "Current folder: $MyPath"
LogWrite "SQLite db: $MyDB"
LogWrite "Log file: $strLogfile"

#---------------------------------------------------------------------------
# Helper Function for File Sync (Google Drive -> Local Subfolders)
#---------------------------------------------------------------------------
Function Sync-DriveFiles {
    Param (
        [string]$SourceDir,
        [string]$TargetDir,
        [string]$Filter
    )

    if (Test-Path -Path $SourceDir) {
        if (!(Test-Path -Path $TargetDir)) {
            New-Item -ItemType Directory -Path $TargetDir -Force | Out-Null
        }

        $files = Get-ChildItem -Path $SourceDir -Filter $Filter | Sort-Object Name
        foreach ($f in $files) {
            $targetFilePath = Join-Path $TargetDir $f.Name
            LogWrite "Copying file: $($f.FullName) to $targetFilePath"

            try {
                Copy-Item -Path $f.FullName -Destination $targetFilePath -Force -ErrorAction Stop
                if (Test-Path -Path $targetFilePath -PathType Leaf) {
                    Remove-Item -Path $f.FullName -Force -ErrorAction Stop
                }
            } catch {
                LogWrite "Error syncing file $($f.Name): $_"
            }
        }
    } else {
        LogWrite "Source directory not found (Google Drive offline?): $SourceDir"
    }
}

#---------------------------------------------------------------------------
# 1. Sync Folders from Google Drive
#---------------------------------------------------------------------------
$GdriveBase = "G:\Meine Ablage\pobvolMyChecks"

Sync-DriveFiles -SourceDir (Join-Path $GdriveBase "dbbackup") -TargetDir (Join-Path $MyPath "dbbackup") -Filter "*.*"
Sync-DriveFiles -SourceDir (Join-Path $GdriveBase "pdf")      -TargetDir (Join-Path $MyPath "pdf")      -Filter "*.pdf"
Sync-DriveFiles -SourceDir (Join-Path $GdriveBase "sql")      -TargetDir (Join-Path $MyPath "sql")      -Filter "*.sql"
Sync-DriveFiles -SourceDir (Join-Path $GdriveBase "sql")      -TargetDir (Join-Path $MyPath "sql")      -Filter "*.txt"
Sync-DriveFiles -SourceDir (Join-Path $GdriveBase "sql")      -TargetDir (Join-Path $MyPath "sql")      -Filter "*.sha256"
Sync-DriveFiles -SourceDir (Join-Path $GdriveBase "sql")      -TargetDir (Join-Path $MyPath "pictures") -Filter "*.jpg"
Sync-DriveFiles -SourceDir (Join-Path $GdriveBase "pictures") -TargetDir (Join-Path $MyPath "pictures") -Filter "*.*"

#---------------------------------------------------------------------------
# Check if SQLite database exists
#---------------------------------------------------------------------------
if (!(Test-Path -Path $MyDB)) {
    $strError = "Error"
    LogWrite "Processing skipped. Missing database file: $MyDB"
}

#---------------------------------------------------------------------------
# Import SQL file(s) (Sorted by Name)
#---------------------------------------------------------------------------
if ($strError -eq "") {
    $MyImportPath = Join-Path $MyPath "sql"
    
    if (Test-Path -Path $MyImportPath) {
        # Get all sql files sorted alphabetically/numerically (e.g., 001.sql, 002.sql)
        $files = Get-ChildItem -Path $MyImportPath -Filter *.sql | Sort-Object Name

        $sqliteExe = "C:\Programme\SQLite\sqlite3.exe"

        foreach ($f in $files) {
            $readFile = ".read `"$($f.FullName)`""
            $outfile = "$($f.FullName).done"
            
            LogWrite "Importing SQL file: $($f.Name)"

            if (Test-Path -Path $sqliteExe) {
                try {
                    $result = & $sqliteExe $MyDB $readFile 2>&1
                    LogWrite "Result from sqlite3: $result"

                    # Rename processed file to .done
                    Copy-Item -Path $f.FullName -Destination $outfile -Force -ErrorAction Stop
                    Remove-Item -Path $f.FullName -Force -ErrorAction Stop
                    LogWrite "Successfully processed and renamed to: $(Split-Path $outfile -Leaf)"
                } catch {
                    LogWrite "Error importing $($f.Name): $_"
                }
            } else {
                LogWrite "SQLite executable not found at: $sqliteExe"
            }
        }
    }
}

#---------------------------------------------------------------------------
# Create a Database Dump
#---------------------------------------------------------------------------
if ($strError -eq "") {
    $sqliteExe = "C:\Programme\SQLite\sqlite3.exe"
    if (Test-Path -Path $sqliteExe) {
        try {
            LogWrite "Creating database dump file: $MyDBDumpFile"
            & $sqliteExe $MyDB ".dump" > $MyDBDumpFile
            LogWrite "Database dump created successfully."
        } catch {
            LogWrite "Error creating database dump: $_"
        }
    }
}

#---------------------------------------------------------------------------
LogWrite "pobvol My Checks: pss-import-sql-files.ps1 finished ...."
LogWrite ""