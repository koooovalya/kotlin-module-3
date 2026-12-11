# Исходный экспорт Material Theme Builder

Исходный архив Jetpack Compose получен 11 декабря 2026 года и сохранён без изменений: `docs/theme-export/material-theme.zip`.

SHA-256 архива: `52234dc9b299aadad09dbd885c92b2510ae61a3f9061af59022f29afa8a92be3`.

Настройки конструктора: https://material-foundation.github.io/material-theme-builder/?primary=%236750A4&colorMatch=false

В приложении применены Color.kt и Theme.kt из этого архива. Все экспортированные значения цветов и назначения ролей сохранены, включая палитры контрастности. Для интеграции изменены только:

- package на `com.example.todolist.ui.theme`;
- имя AppTheme на Module3Theme;
- dynamicColor по умолчанию выключен, чтобы Android 12+ показывал выбранную палитру конструктора, а не цвета обоев;
- подключены AppTypography и AppShapes.

Экспортированный Type.kt содержит базовый Typography(). По условию задания он дополнен локальным Google Fonts Montserrat: четыре файла в res/font и 15 стилей Typography. Shape.kt задаёт small, medium и large; эти формы используются в компонентах.
