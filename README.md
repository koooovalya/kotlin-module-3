# Мой день — модуль 3

Учебный Android-проект на Kotlin и Jetpack Compose.
Студентка: Коваль Яна Сергеевна, ИКБО-68-24.

## Открытие в Android Studio

1. Распакуйте архив целиком.
2. В Android Studio выберите **Open** и папку `Module3Todo`, в которой находится `settings.gradle.kts`.
3. Дождитесь Gradle Sync. Требуются интернет, JDK 17 или совместимый JDK, Android SDK Platform 35 и Build Tools 35.0.0. JDK из Android Studio обычно подходит.
4. Если Studio предложит установить компоненты SDK, установите их.
5. Создайте эмулятор с Android 8.0 / API 26 или новее либо подключите телефон с USB-отладкой.
6. Выберите конфигурацию **app** и нажмите **Run**.

Не открывайте вместо корня проекта папку `app`. Локальный путь к SDK Android Studio создаст самостоятельно в `local.properties`; этот файл в архив и Git не включён.

## Экраны и задания

| Задание | Где проверять | Реализация |
|---|---|---|
| 1 | Главная → «Небольшие привычки» | `HabitCard`, восемь объектов, `LazyColumn/items`, `Card/Row/Image`, два `Text` |
| 2 | Любой экран, кнопка «Тема» | Светлая/тёмная палитры, локальный Montserrat, Typography, Shape.kt; исходный экспорт конструктора сохранён в `docs/theme-export/`, интеграция описана в `docs/THEME_SOURCE.md` |
| 3 | Logcat, фильтр `Module3Lifecycle` | Шесть методов жизненного цикла MainActivity |
| 4 | Главная, счётчик «Маленькие шаги» | CounterViewModel; поворот экрана не сбрасывает число |
| 5 | Главная → «Подробнее о приложении» | Маршруты Home и Details, NavHost, navigate |
| 6 | «Мои задачи» на узком/широком окне | Compact — одна колонка; Medium/Expanded — список и детали рядом |
| 7 | Главная → «Мои задачи» | JSON, три слоя, список, изменение статуса, детали и возврат |
| 8 | Каталоги test и androidTest | 2 unit-теста и 3 UI-теста |

## Сборка и тестирование

Linux/macOS:

```bash
chmod +x gradlew
./gradlew assembleDebug
./gradlew testDebugUnitTest
./gradlew connectedDebugAndroidTest
```

Windows: используйте `gradlew.bat` вместо `./gradlew`.
Для `connectedDebugAndroidTest` требуется запущенный эмулятор или подключённое устройство.

APK после сборки: `app/build/outputs/apk/debug/app-debug.apk`.
Unit-отчёт: `app/build/reports/tests/testDebugUnitTest/index.html`.
UI-отчёт: `app/build/reports/androidTests/connected/debug/index.html`.

Для проверки двух тех же unit-тестов без Android SDK предусмотрена отдельная JVM-сборка:

```bash
./gradlew -p verification test
```

Она компилирует реальные исходники Domain и репозитория из `app`, использует реальные тесты из `app/src/test` и тот же `todos.json`. Дубликатов бизнес-логики нет.

## Архитектура

| Пакет | Содержимое |
|---|---|
| `domain/model` | TodoItem |
| `domain/repository` | Интерфейс TodoRepository |
| `domain/usecase` | GetTodosUseCase, ToggleTodoUseCase |
| `data/model` | TodoItemDto и преобразование в доменную модель |
| `data/local` | Интерфейс источника и TodoJsonDataSource |
| `data/repository` | TodoRepositoryImpl |
| `presentation/viewmodel` | TodoViewModel, TodoUiState, CounterViewModel |
| `presentation/ui/screen` | Главная, справка, карточки привычек, список и детали задач |
| `presentation/ui/component` | TodoItemCard |
| `navigation` | Маршруты, Scaffold и AppNavGraph |
| `ui/theme` | Цвета, шрифты, формы и общая тема |

Domain не импортирует Android, Compose, Gson или реализации Data.
Интерфейс репозитория находится в Domain; Data реализует этот интерфейс.
Application создаёт один репозиторий на процесс. ViewModel получает use case через фабрику и публикует StateFlow. UI подписывается через collectAsStateWithLifecycle.

## Поведение данных

Начальные задачи находятся в `app/src/main/assets/todos.json`.
Чтение выполняется на Dispatchers.IO. Репозиторий кэширует задачи и переключает статус в памяти, не перезаписывая assets.
При переходах между экранами и пересоздании Activity используется то же состояние. После полного завершения процесса исходные данные снова читаются из JSON. Постоянное хранилище не входит в эту реализацию.

## GitHub

Репозиторий проекта: https://github.com/koooovalya/kotlin-module-3

В корень проекта добавлен `.github/workflows/android.yml`: сборка APK, unit-тесты и отдельное задание для UI-тестов на эмуляторе. Workflow начнёт работать только после размещения проекта в репозитории. Сам факт наличия файла workflow не означает, что проверки уже прошли на GitHub.

Создайте пустой репозиторий, затем выполните в папке проекта:

```bash
git init
git add .
git commit -m "Implement module 3 assignments"
git branch -M main
git remote add origin https://github.com/koooovalya/kotlin-module-3.git
git push -u origin main
```

Ссылку на репозиторий нужно добавить в отчёт. Ниже перечислены материалы для отчёта: `docs/REPORT_CHECKLIST.md`.

## Ресурсы и документация

Montserrat получен из официального репозитория Google Fonts; лицензия SIL OFL находится в `docs/OFL-Montserrat.txt`. Четыре статических начертания получены из исходного variable font. Векторные иллюстрации для карточек созданы для проекта.

- Android ViewModel: https://developer.android.com/topic/libraries/architecture/viewmodel
- Compose Navigation: https://developer.android.com/guide/navigation
- AGP 8.9: https://developer.android.com/build/releases/agp-8-9-0-release-notes
- Google Fonts Montserrat: https://github.com/google/fonts/tree/main/ofl/montserrat

Фактические результаты проверок указаны в `docs/VERIFICATION.md`.
