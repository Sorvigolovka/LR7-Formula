@echo off
cd ..
if not exist out mkdir out
javac -d out src\rmiTask\interfaces\*.java src\rmiTask\server\*.java src\rmiTask\client\*.java
echo Compilation complete.
pause
