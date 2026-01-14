# Hide Or Drop

README: \[Русский | [English](README_EN.md)\]

Расширение для Burp Suite на Java для расширения Scope: дополнительные паттерны с возможностью блокировки запроса.

![GUI](https://secator.com/files/hod/HideOrDrop.png)

Отображаем все URL в истории (правило добавляется автоматически):

![Include in scope](https://secator.com/files/hod/scope.include.png)

Убираем ненужные URL из истории (через контекстное меню расширения):

![Exclude from scope](https://secator.com/files/hod/scope.exclude.png)

`Внимание!` Блокировка (drop) независима от фильтрации: работает всегда, если правило включено.

## Разработка

MontoyaApi не поддерживает работу со Scope в расширенном режиме. 

Все добавления правил через экспорт `exportProjectOptionsAsJson` и импорт `importProjectOptionsFromJson`.

### Компиляция JAR файла

Укажите в JAVA_HOME путь до JDK v21:

`set JAVA_HOME="<path to jdk-21>"`

А далее команда:

* Windows: `gradlew jar`
* UNIX: `./gradlew jar`

Если все хорошо, то JAR файл будет здесь `<project_root_directory>/build/libs/HideOrDrop.jar`.

(c) [https://secator.com/hod/](https://secator.com/hod/)
