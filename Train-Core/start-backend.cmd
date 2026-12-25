@echo off
chcp 65001 >nul
cd /d "D:\大三\B、学习\研究所学习\智能软件工程技术\海马智训项目\Train-Core"
"D:\develop\java面向对象\jdk8u512-b09\bin\java.exe" -Dfile.encoding=UTF-8 -jar target\train-core.jar --spring.profiles.active=dev
