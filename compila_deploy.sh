#!/bin/bash

TOMCAT_HOME="/opt/tomcat/tomcat11"   # ALTERE AQUI
WEBAPPS="$TOMCAT_HOME/webapps"
APP_NAME="todo-list"

echo "==> Limpando build antigo..."
rm -rf WEB-INF/classes
rm -f ${APP_NAME}.war
rm -rf "$WEBAPPS/$APP_NAME"
rm -rf "$WEBAPPS/$APP_NAME.war"


echo "==> Garantindo servlet API..."
if [ ! -f WEB-INF/lib/jakarta.servlet-api.jar ]; then
    echo "Baixando jakarta.servlet-api.jar..."
    wget https://repo1.maven.org/maven2/jakarta/servlet/jakarta.servlet-api/6.0.0/jakarta.servlet-api-6.0.0.jar \
        -O WEB-INF/lib/jakarta.servlet-api.jar
fi

echo "==> Compilando código fonte..."
mkdir -p WEB-INF/classes
javac -cp "WEB-INF/lib/*" \
      -d WEB-INF/classes \
      $(find src -name "*.java")

echo "==> Criando WAR..."
jar cvf ${APP_NAME}.war \
    index.html \
    images \
    docs \
    db \
    WEB-INF

echo "==> Copiando WAR para o Tomcat..."
cp ${APP_NAME}.war "$WEBAPPS/"

echo "==> Reiniciando Tomcat..."
$TOMCAT_HOME/bin/shutdown.sh 2>/dev/null
sleep 3
$TOMCAT_HOME/bin/startup.sh

echo "==> Deploy concluído."
echo "Acesse: http://localhost:8080/${APP_NAME}/"

