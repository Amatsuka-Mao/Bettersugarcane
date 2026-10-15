#!/bin/sh

# Minimal Gradle Wrapper launcher. The wrapper JAR selects and downloads the
# Gradle version declared in gradle/wrapper/gradle-wrapper.properties.
APP_HOME=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)

exec java -classpath "$APP_HOME/gradle/wrapper/gradle-wrapper.jar" \
    org.gradle.wrapper.GradleWrapperMain "$@"
