@echo off

setlocal

set "CATALINA_HOME=C:\apache-tomcat-11.0.25"
set "PROJECT_DIR=D:\Business\00.com.plutozone\20.com.plutozone.demo.spring"


echo -------------------------------------------------------------
echo 1. Maven Build
echo -------------------------------------------------------------

cd /d "%PROJECT_DIR%"
call mvnw.cmd clean package

if errorlevel 1 (
	echo [ERROR] Maven build failed.
	exit /b 1
)

if not exist "target\ROOT.war" (
	echo [ERROR] target\ROOT.war not found.
	exit /b 1
)


REM echo.
REM echo -------------------------------------------------------------
REM echo 2. Stop Tomcat
REM echo -------------------------------------------------------------

REM call "%CATALINA_HOME%\bin\shutdown.bat"

REM timeout /t 3 /nobreak >nul


echo.
echo -------------------------------------------------------------
echo 3. Remove Existing ROOT Application
echo -------------------------------------------------------------

if exist "%CATALINA_HOME%\webapps\ROOT" (
	rmdir /s /q "%CATALINA_HOME%\webapps\ROOT"
)

if exist "%CATALINA_HOME%\webapps\ROOT.war" (
	del /f /q "%CATALINA_HOME%\webapps\ROOT.war"
)


echo.
echo -------------------------------------------------------------
echo 4. Deploy ROOT.war
echo -------------------------------------------------------------

copy /y "target\ROOT.war" "%CATALINA_HOME%\webapps\ROOT.war"

if errorlevel 1 (
	echo [ERROR] WAR deployment failed.
	exit /b 1
)


echo.
echo -------------------------------------------------------------
echo 5. Start Tomcat
echo -------------------------------------------------------------

call "%CATALINA_HOME%\bin\startup.bat"

if errorlevel 1 (
	echo [ERROR] Tomcat startup failed.
	exit /b 1
)


echo.
echo -------------------------------------------------------------
echo Deployment completed successfully.
echo -------------------------------------------------------------


endlocal
