#!/bin/bash

# ------------------------------------------------------------
# Use this script in case you need something extra to be done
# ------------------------------------------------------------
set -x;

apt update;
apt install graphviz -y;

cd /workspace/unir;

