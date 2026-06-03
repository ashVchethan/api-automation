#!/bin/bash

MODULE_NAME=$1
BASE_DIR=./$MODULE_NAME/src/main/java

mkdir -p $BASE_DIR/qa/api
mkdir -p $BASE_DIR/qa/constants
mkdir -p $BASE_DIR/qa/dataprovider
mkdir -p $BASE_DIR/qa/enums
mkdir -p $BASE_DIR/qa/pojo
mkdir -p $BASE_DIR/qa/utils

mkdir -p ./$MODULE_NAME/src/test/java/qa/test

echo "Module $MODULE_NAME created with standard structure."