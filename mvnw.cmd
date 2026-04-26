@REM Maven Wrapper Bootstrap Script
@REM This script downloads and installs the Maven Wrapper
@echo off
setlocal

set WRAPPER_JAR=".mvn\wrapper\maven-wrapper.jar"
set WRAPPER_URL="https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.2.0/maven-wrapper-3.2.0.jar"

if not exist ".mvn\wrapper" mkdir ".mvn\wrapper"

powershell -Command "Invoke-WebRequest -Uri %WRAPPER_URL% -OutFile %WRAPPER_JAR%"

java -jar %WRAPPER_JAR% %*
