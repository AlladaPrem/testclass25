@echo off
echo Running Selenium TestNG Suite...
cd path\to\your\project
mvn clean test -DsuiteXmlFile=testngsuite.xml
pause