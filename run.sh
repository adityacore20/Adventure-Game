#!/bin/bash

# Create bin directory if it doesn't exist
mkdir -p bin

# Compile the java files
javac -d bin src/main/*.java src/entity/*.java src/Objects/*.java src/tile/*.java

# Run the game (adding src to the classpath so it finds the resources folder)
java -cp bin:src main.Main
