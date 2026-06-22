@echo off
color 0C
echo ====================================================================
echo                 STOPPING STYLECART SERVERS
echo ====================================================================
echo.
echo Terminating Backend Java Processes...
taskkill /F /IM java.exe /T 2>nul
echo.
echo Terminating Frontend Python Processes...
taskkill /F /IM python.exe /T 2>nul
echo.
echo ====================================================================
echo All StyleCart servers have been successfully stopped.
echo ====================================================================
pause
