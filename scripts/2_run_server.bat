@echo off
cd ..
echo Starting RMI Server...
java -cp out rmiTask.server.Server
pause
