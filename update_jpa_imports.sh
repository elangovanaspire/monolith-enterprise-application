#!/bin/bash

# Find and replace javax.persistence imports with jakarta.persistence
find /home/daytona/workspace/monolith-enterprise-application/src/main/java -type f -name "*.java" -print0 | xargs -0 sed -i 's/import javax\.persistence\./import jakarta.persistence./g'
