#!/bin/bash

# Vérifier si un argument a été fourni
if [ -z "$1" ]; then
  echo "Usage: $0 <nom_du_fichier>"
  exit 1
fi

# Nom du fichier avec le chemin
fichier="$1"

# Extraire le nom de fichier sans l'extension .java
nom_fichier=$(basename "$fichier" .java)

# Ajouter le fichier à git
git add "$fichier"

# Faire le commit avec un message personnalisé
git commit -m "add $nom_fichier exercise solution"

# Pousser les changements
git push

