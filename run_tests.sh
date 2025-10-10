#!/bin/bash

echo "Starting Selenium Grid with Docker..."
docker-compose up -d

echo "Waiting for Grid to be ready..."
sleep 10

echo "Running Java tests..."
mvn test  # adjust to your build command

echo "Stopping Selenium Grid..."
docker-compose down

echo "All done."
