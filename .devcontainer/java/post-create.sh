#!/bin/bash

# ------------------------------------------------------------
# Use this script in case you need something extra to be done
# ------------------------------------------------------------
set -x;

apt update;
apt install graphviz -y;

# --- These commands would create the skeletons of each Adapter versions
# mvn archetype:generate -DgroupId=telescopio_clase -DartifactId=entrepisas_con_objetos -DarchetypeArtifactId=maven-archetype-quickstart -DarchetypeVersion=1.5 -DinteractiveMode=false
# mvn archetype:generate -DgroupId=telescopio_clase -DartifactId=entrepisas_con_clases -DarchetypeArtifactId=maven-archetype-quickstart -DarchetypeVersion=1.5 -DinteractiveMode=false