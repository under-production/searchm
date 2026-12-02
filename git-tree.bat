@echo off

REM powershell -NoProfile -ExecutionPolicy Bypass -File "%~dp0git-tree.ps1" -l -f tree-code

REM python git-tree.py  -l -f tree-code

python git-tree.py -l -f tree-code

pause
