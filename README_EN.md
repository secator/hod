# Hide Or Drop

README: \[[Русский](README.md) | English\]

Java extension for Burp Suite to extend Scope: additional patterns with the ability to block requests.

![GUI](https://secator.com/files/hod/HideOrDrop.png)

Display all URLs in the history (the rule is added automatically):

![Include in scope](https://secator.com/files/hod/scope.include.png)

Remove unnecessary URLs from the history (via the extension's context menu):

![Exclude from scope](https://secator.com/files/hod/scope.exclude.png)

`Attention!` Blocking (drop) is independent of filtering: it always works if the rule is enabled.

## Development

MontoyaApi does not support working with Scope in advanced mode.

All rule additions are done through exporting `exportProjectOptionsAsJson` and importing `importProjectOptionsFromJson`.

### Building the JAR file

Specify the path to JDK v21 in JAVA_HOME:

`set JAVA_HOME="<path to jdk-21>"`

To build the JAR file, run the following command in the root directory of this project:

* For Windows systems: `gradlew jar`
* For UNIX-based systems: `./gradlew jar`

If successful, the JAR file is saved to `<project_root_directory>/build/libs/HideOrDrop.jar`.

(c) [https://secator.com/hod/?en](https://secator.com/hod/?en)
