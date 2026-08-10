#!/bin/bash

APP_NAME=ai-study-assistant.jar
PROFILE=prod
LOG_FILE=app.log

echo "Starting $APP_NAME..."

nohup java -jar $APP_NAME \
--spring.profiles.active=$PROFILE \
> $LOG_FILE 2>&1 &

echo "Application started."