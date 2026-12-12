@echo off

rem
rem Script:	    pss-import-sql-files.bat
rem Task:	    Import sql files to SQLite database
rem  
rem This file is part of the software solution ** pobvol My Checks **, developed in 2026 
rem Copyright © 2026 Volker Pobloth, pobvol Software Services
rem 
rem ---------------------------------------------------------------------------------------

set location=%~dp0
cd %location%
rem cmd /c start /min "" pwsh -noprofile -ExecutionPolicy Bypass -WindowStyle Hidden -WorkingDirectory %location% -File "pss-create-dump.ps1"

rem Thats the normal way - just call sqlite3.exe with db name and the .read-FILE-command
rem C:\Programme\SQLite\sqlite3.exe mychecksdb.sqlite3 ".read 001.sql"

rem This is my way - execute a powershell script file 
powershell -File pss-import-sql-files.ps1


