# Android TODO (Jetpack Compose)

Aplicativo TODO em Kotlin com arquitetura em camadas (`data`, `domain`, `presentation`) e interface 100% Jetpack Compose.

## Arquitetura

- `app/src/main/java/com/example/androidpos/todo/data`
- `app/src/main/java/com/example/androidpos/todo/domain`
- `app/src/main/java/com/example/androidpos/todo/presentation`

## Rodar build

No Windows (PowerShell), defina um JDK valido antes de executar o Gradle:

```powershell
$env:JAVA_HOME="C:\Program Files\Java\jdk-21"
$env:Path="$env:JAVA_HOME\bin;$env:Path"
C:\Users\tiago\AndroidStudioProjects\Androidpos\gradlew.bat :app:compileDebugKotlin
```

## Main de console (JVM)

Existe um `main()` de teste em `app/src/test/java/com/example/androidpos/todo/TodoConsoleMain.kt`.

```powershell
$env:JAVA_HOME="C:\Program Files\Java\jdk-21"
$env:Path="$env:JAVA_HOME\bin;$env:Path"
C:\Users\tiago\AndroidStudioProjects\Androidpos\gradlew.bat :app:runConsole
```
