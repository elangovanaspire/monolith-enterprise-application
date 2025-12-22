#!/bin/bash
grep -E '<artifactId>' pom.xml | sed -E 's/.*<artifactId>(.*)<\/artifactId>.*/\1/' | sort | uniq
