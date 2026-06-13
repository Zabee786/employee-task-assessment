@echo off
set "JAVA_HOME=C:\Users\ZRAX02\tools\jdk17.0.19_10"
set "PATH=%JAVA_HOME%\bin;C:\Users\ZRAX02\tools\apache-maven-3.9.16\bin;%PATH%"
cd /d "%~dp0"
call "C:\Users\ZRAX02\tools\apache-maven-3.9.16\bin\mvn.cmd" test
