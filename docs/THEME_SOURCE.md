# Происхождение темы и требование задания 2

В Material Theme Builder (https://material-foundation.github.io/material-theme-builder/) был выбран исходный цвет `#6750A4` и открыт экспорт Jetpack Compose. Через доступный облачный браузер файл экспорта получить не удалось: событие загрузки не появилось после выбора формата.

В `ui/theme/Color.kt` используются вручную заданные цвета Material 3. Этот файл не выдаётся за скачанный экспорт конструктора.

Конструктор выдал ссылку на сохранённые параметры темы:
http://material-foundation.github.io/material-theme-builder/?primary=%236750A4&colorMatch=false

Для строгого закрытия требования об экспорте:

1. Откройте Material Theme Builder.
2. Установите Source color `#6750A4` или другой согласованный цвет.
3. Нажмите Pick your fonts → Export theme → Export → Jetpack Compose.
4. Сохраните исходный ZIP в `docs/theme-export/`.
5. Перенесите палитры в `ui/theme/Color.kt`, сохранив используемые проектом имена `LightColors` и `DarkColors` либо обновив ссылки на них в `Theme.kt`.
6. Сохраните подключение `AppTypography` и `AppShapes` в `Theme.kt`.

Montserrat уже размещён локально в `res/font`; Type.kt определяет все 15 стилей Typography. Shape.kt изменяет small, medium и large, и эти формы используются в карточках и других компонентах.

Не заменяйте локальные шрифты скачиваемыми при запуске: по заданию файлы шрифтов должны находиться в res/font.
