#!/bin/bash
# Easy UML generator.
#   ./uml.sh              -> render every *.puml to PNG and open them
#   ./uml.sh Notes.puml   -> render just that file and open it
#   ./uml.sh watch        -> live GUI that auto-refreshes when you save a .puml

if [ "$1" = "watch" ]; then
  plantuml -gui
  exit 0
fi

files=${*:-*.puml}
plantuml -tpng $files && open ${files/.puml/.png}
