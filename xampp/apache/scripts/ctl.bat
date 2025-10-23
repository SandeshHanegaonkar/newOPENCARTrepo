@echo off

if not ""%1"" == ""START"" goto stop

cmd.exe /C start /B /MIN "" "C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\apache\bin\httpd.exe"

if errorlevel 255 goto finish
if errorlevel 1 goto error
goto finish

:stop
cmd.exe /C start "" /MIN call "C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\killprocess.bat" "httpd.exe"

if not exist "C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\apache\logs\httpd.pid" GOTO finish
del "C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\apache\logs\httpd.pid"
goto finish

:error
echo Error starting Apache

:finish
exit
