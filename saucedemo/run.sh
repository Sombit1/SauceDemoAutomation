#!/bin/bash
javadoc -docletpath target/saucedemo-0.0.1-SNAPSHOT-jar-with-dependencies.jar -doclet com.saucedemo.Doclet "$@"
