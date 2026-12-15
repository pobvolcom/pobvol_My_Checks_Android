@echo off

rem
rem Script:	    generate_html_files_for_testplan_v1.bat
rem Task:	    Start generate_html_files_for_testplan_v1.ps1
rem  
rem This file is part of the software solution ** pobvol My Checks **, developed in 2026 
rem Copyright © 2026 Volker Pobloth, pobvol Software Services
rem 
rem ---------------------------------------------------------------------------------------

set location=%~dp0
cd %location%

rem cmd /c start /min "" pwsh -noprofile -ExecutionPolicy Bypass -WindowStyle Hidden -WorkingDirectory %location% -File "generate_html_files_for_testplan_v1.ps1"
powershell -File generate_html_files_for_testplan_v1.ps1




