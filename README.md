# ПЗ-2 — импортирование дизайн-проекта в Android Studio

Готовый Android Studio проект с демонстрационным спортивным дизайном SportLife.

В комплекте:
- 4 отдельные SVG-иконки (логотип, главная, гантель, календарь) в `figma_export/svg`;
- PNG-версии всех иконок для `ldpi`, `mdpi`, `hdpi`, `xhdpi`, `xxhdpi`, `xxxhdpi` в `app/src/main/res/mipmap-*`;
- Android VectorDrawable XML в `mipmap-anydpi`;
- растровые изображения в `drawable-nodpi`;
- шрифт в `res/font/sport_sans.ttf`;
- экран приложения, показывающий импортированные ресурсы.

Примечание: исходный файл Figma из ПЗ-1 не был приложен, поэтому подготовлен самостоятельный демонстрационный набор ресурсов в стиле SportLife. SVG можно импортировать в Figma или заменить экспортом из своего макета. Android VectorDrawable масштабируется на всех плотностях, а PNG-наборы включены отдельно для выполнения требования по шести плотностям.

Откройте папку проекта в Android Studio и выполните Gradle Sync.
## Сборка и запуск

Требования: JDK 17, Android SDK 35 и доступ к интернету при первой сборке. В проекте закреплён Gradle 8.9.

- Windows: `gradlew.bat assembleDebug`
- macOS/Linux: `./gradlew assembleDebug`

При первом запуске скрипт скачает Gradle 8.9 в каталог пользователя, затем Gradle загрузит необходимые Android-плагины и библиотеки. APK после успешной сборки появится в `app/build/outputs/apk/debug/app-debug.apk`.

Примечание: `gradlew` и `gradlew.bat` в этом комплекте — лёгкие загрузчики Gradle, которые запускают саму дистрибуцию напрямую; стандартный `gradle-wrapper.jar` не используется.
