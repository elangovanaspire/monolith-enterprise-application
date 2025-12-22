#!/bin/bash

# Find and replace javax.persistence imports with jakarta.persistence
find ./src -type f -name "*.java" -print0 | xargs -0 sed -i 's/import javax\.persistence\./import jakarta.persistence./g'
find ./src -type f -name "*.java" -print0 | xargs -0 sed -i 's/@javax\.persistence\./@jakarta.persistence./g'

# Find and replace javax.annotation imports with jakarta.annotation
find ./src -type f -name "*.java" -print0 | xargs -0 sed -i 's/import javax\.annotation\./import jakarta.annotation./g'
find ./src -type f -name "*.java" -print0 | xargs -0 sed -i 's/@javax\.annotation\./@jakarta.annotation./g'
