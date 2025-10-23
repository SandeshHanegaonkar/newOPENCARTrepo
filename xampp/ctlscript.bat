@echo off
rem START or STOP Services
rem ----------------------------------
rem Check if argument is STOP or START

if not ""%1"" == ""START"" goto stop

if exist C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\hypersonic\scripts\ctl.bat (start /MIN /B C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\server\hsql-sample-database\scripts\ctl.bat START)
if exist C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\ingres\scripts\ctl.bat (start /MIN /B C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\ingres\scripts\ctl.bat START)
if exist C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\mysql\scripts\ctl.bat (start /MIN /B C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\mysql\scripts\ctl.bat START)
if exist C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\postgresql\scripts\ctl.bat (start /MIN /B C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\postgresql\scripts\ctl.bat START)
if exist C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\apache\scripts\ctl.bat (start /MIN /B C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\apache\scripts\ctl.bat START)
if exist C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\openoffice\scripts\ctl.bat (start /MIN /B C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\openoffice\scripts\ctl.bat START)
if exist C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\apache-tomcat\scripts\ctl.bat (start /MIN /B C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\apache-tomcat\scripts\ctl.bat START)
if exist C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\resin\scripts\ctl.bat (start /MIN /B C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\resin\scripts\ctl.bat START)
if exist C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\jetty\scripts\ctl.bat (start /MIN /B C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\jetty\scripts\ctl.bat START)
if exist C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\subversion\scripts\ctl.bat (start /MIN /B C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\subversion\scripts\ctl.bat START)
rem RUBY_APPLICATION_START
if exist C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\lucene\scripts\ctl.bat (start /MIN /B C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\lucene\scripts\ctl.bat START)
if exist C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\third_application\scripts\ctl.bat (start /MIN /B C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\third_application\scripts\ctl.bat START)
goto end

:stop
echo "Stopping services ..."
if exist C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\third_application\scripts\ctl.bat (start /MIN /B C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\third_application\scripts\ctl.bat STOP)
if exist C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\lucene\scripts\ctl.bat (start /MIN /B C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\lucene\scripts\ctl.bat STOP)
rem RUBY_APPLICATION_STOP
if exist C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\subversion\scripts\ctl.bat (start /MIN /B C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\subversion\scripts\ctl.bat STOP)
if exist C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\jetty\scripts\ctl.bat (start /MIN /B C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\jetty\scripts\ctl.bat STOP)
if exist C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\hypersonic\scripts\ctl.bat (start /MIN /B C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\server\hsql-sample-database\scripts\ctl.bat STOP)
if exist C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\resin\scripts\ctl.bat (start /MIN /B C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\resin\scripts\ctl.bat STOP)
if exist C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\apache-tomcat\scripts\ctl.bat (start /MIN /B /WAIT C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\apache-tomcat\scripts\ctl.bat STOP)
if exist C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\openoffice\scripts\ctl.bat (start /MIN /B C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\openoffice\scripts\ctl.bat STOP)
if exist C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\apache\scripts\ctl.bat (start /MIN /B C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\apache\scripts\ctl.bat STOP)
if exist C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\ingres\scripts\ctl.bat (start /MIN /B C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\ingres\scripts\ctl.bat STOP)
if exist C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\mysql\scripts\ctl.bat (start /MIN /B C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\mysql\scripts\ctl.bat STOP)
if exist C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\postgresql\scripts\ctl.bat (start /MIN /B C:\ECLIIPSSE-WORKSPACE\OPENCART_ECOMMERCE_LOCALHOST\xampp\postgresql\scripts\ctl.bat STOP)

:end

