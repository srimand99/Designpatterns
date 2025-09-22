@echo off
echo Compiling DesignPatterns project...
javac -cp src\main\java src\main\java\com\example\Pizza.java
if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b 1
)

echo Running Pizza class...
java -cp src\main\java com.example.Pizza
pause

