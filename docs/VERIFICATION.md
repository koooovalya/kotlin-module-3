# Результаты проверки

Дата проверки: 10 декабря 2026 года.

## Подтверждено

- assembleDebug: успешная сборка приложения.
- assembleDebugAndroidTest: успешная сборка тестового APK.
- testDebugUnitTest: 2 теста, 0 ошибок, 0 пропусков. XML находится в unit-test-results.
- Отдельная JVM-проверка тех же исходников и тестов: 2 теста пройдены.
- lintDebug: 0 ошибок; 9 предупреждений типов GradleDependency и DataExtractionRules.
- Три UI-теста выполнены AndroidJUnitRunner на Android API 30, x86_64: OK (3 tests), время 81.642 секунды. Полный вывод: device-verification/ui-tests.txt.

Все пять обязательных автоматических тестов пройдены. Проверены получение трёх задач, изменение статуса, отображение трёх задач, работа чекбокса и переход List → Detail → List.

SHA-256 проверенного APK: 2c13622e97d6eb2951ceb1fea9866112da273c40c4703ba5438433cb5c7e8b3c

## GitHub Actions и сценарии интерфейса

Исходники и тесты: https://github.com/koooovalya/kotlin-module-3

Полная проверка коммита f566180123e7b351d49812c88ea653b17ee467f3 завершилась успешно:
https://github.com/koooovalya/kotlin-module-3/actions/runs/48584588630

- unit-and-build: success, testDebugUnitTest и assembleDebug выполнены.
- ui-tests: success, три UI-теста выполнены на эмуляторе Android API 35.
- Получены и визуально проверены 11 реальных снимков Android. Исходные PNG, XML и логи находятся в device-verification.
- Счётчик увеличен до 5 и сохранился после поворота: 02-counter-portrait.png и 03-counter-landscape.png.
- Галерея прокручена от первых до последних карточек: 04-gallery.png и 05-gallery-scrolled.png.
- Подтверждены Home → Details, List → Detail → List, изменение статуса и светлая/тёмная темы.
- Compact показывает список; Expanded — список и детали рядом: 06-todo-list.png и 09-expanded-layout.png.
- lifecycle.txt содержит реальные onCreate/onStart/onResume, пересоздание при поворотах и onPause/onStop/onStart/onResume при открытии системных настроек и возврате.
- Сценарий воспроизводится файлом scripts/capture_evidence.py после UI-тестов. Отчёт и снимки публикуются артефактами workflow.

## Что ещё нужно для полной сдачи

1. Получить исходный экспорт Material Theme Builder и применить его цвета. Настройки конструктора сохранены ссылкой, но файл экспорта из облачного браузера получить не удалось. Текущая палитра задана вручную. См. THEME_SOURCE.md.
2. После применения исходного экспорта обновить подтверждающие снимки и завершить отчёт. Основа отчёта с кодом и текущими реальными результатами подготовлена.
