# Build Chrono Portal 1.3.0

[English overview](../readme.md) · [Обзор на русском](README.ru.md)

The game requires Java 17 or later. Run the existing Gradle wrapper (9.3.0) with **JDK 21 or later**; Loom 1.15 targets JDK 21+, while the mod is compiled for Java 17. GitHub Actions uses JDK 25, matching the MR Portal build environment.

Для сборки используйте **JDK 21 или новее**. CI использует JDK 25; игровой JAR компилируется для Java 17. Без JAR базового мода сборка не работает.

## Explicit build dependency (recommended)

The CI dependency is pinned to [MR Portal 2.3.0 on Modrinth](https://modrinth.com/mod/mr-portal/version/bpZ5E5zH). The script checks the exact file SHA-256, which matches the [GitHub release asset](https://github.com/MrMentality/MR-Portal/releases/tag/2.3). No MR Portal classes are bundled into the Chrono JAR.

From the Chrono checkout on Linux, first set `JAVA_HOME` to a JDK 21+ installation:

```sh
deps="$(mktemp -d)"
bash .github/scripts/fetch-mr-portal.sh "$deps/mr-portal-2.3.0.jar"
./gradlew --no-daemon clean build "-PmrPortalJar=$deps/mr-portal-2.3.0.jar"
python3 .github/scripts/verify-artifacts.py
```

If you already have the matching runtime JAR, skip the download and give Gradle its absolute path through `-PmrPortalJar`. The expected SHA-256 is `7c2a4b8734d40c3483cd0d442ad825b4bf05c70f6f3e0adc761cd6e6b2ca7856`.

Если базовый JAR уже существует, укажите его абсолютный путь через `-PmrPortalJar`. Скрипт проверки проверяет оба JAR, метаданные, лицензию и версии классов Java.

## Existing workspace layout

The original local-build layout remains supported. Folder names are case-sensitive:

```text
workspace/
├── MR-portal/build/libs/mr-portal-2.3.0.jar
└── Add-ons/Chrono/                   ← Chrono checkout; run Gradle here
```

Build [MR Portal](https://github.com/MrMentality/MR-Portal) first, or place the matching runtime JAR in the base folder. Leave exactly one matching `mr-portal-*.jar` there (source and development JARs are excluded). The [Chrono build](../build.gradle) resolves this directory when no explicit Gradle property is supplied. Then run:

```sh
./gradlew --no-daemon clean build
python3 .github/scripts/verify-artifacts.py
```

На Windows: `gradlew.bat clean build "-PmrPortalJar=C:\\path\\mr-portal-2.3.0.jar"` (без параметра — прежняя структура папок). Установите **`build/libs/chrono-portal-1.3.0.jar`**. Файл `-sources.jar` нужен для просмотра исходного кода, не для Minecraft.

CI only builds, checks and uploads artifacts. It does not publish releases or launch Minecraft.
