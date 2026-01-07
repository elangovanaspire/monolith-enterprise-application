#!/bin/bash

# Find and replace javax imports with jakarta imports
find ./src -type f -name "*.java" -print0 | xargs -0 sed -i \
    -e 's/import javax\.persistence\./import jakarta.persistence./g' \
    -e 's/import javax\.validation\./import jakarta.validation./g' \
    -e 's/import javax\.inject\./import jakarta.inject./g' \
    -e 's/import javax\.annotation\./import jakarta.annotation./g' \
    -e 's/import javax\.cache\./import jakarta.cache./g' \
    -e 's/import javax\.transaction\./import jakarta.transaction./g' \
    -e 's/import javax\.servlet\./import jakarta.servlet./g' \
    -e 's/import javax\.ws\.rs\./import jakarta.ws.rs./g' \
    -e 's/import javax\.xml\./import jakarta.xml./g'

echo "Import replacements completed."
