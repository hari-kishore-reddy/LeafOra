@echo off
title LeafOra Server
echo Starting LeafOra Application on http://localhost:8096 ...
java -jar target\leafora-1.0.0.jar --server.port=8096
pause