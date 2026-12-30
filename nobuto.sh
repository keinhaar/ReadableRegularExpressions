#!/bin/sh
mkdir build/classes
java -Djava.net.useSystemProxies=true -cp build/classes:build/nobuto.jar de.exware.nobuto.Main $1 $2 $3 $4 $5 $6 $7 $8 $9 $10

