#!/bin/bash

APP_NAME=ai-study-assistant.jar

PID=$(ps -ef | grep $APP_NAME | grep -v grep | awk '{print $2}')

if [ -z "$PID" ]
then
    echo "Application is not running."
else
    kill -9 $PID
    echo "Application stopped."
fi