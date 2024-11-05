#!/bin/bash

# Vérifie si un argument a été passé
if [ -z "$1" ]; then
  echo "Erreur : Vous devez fournir un dossier en argument."
  exit 1
fi

# Chemin du dossier à copier
SOURCE_DIR="$1"
# Nom du dossier sans le chemin
EXERCISE_NAME=$(basename "$SOURCE_DIR")
# Chemin de destination
DEST_DIR="/home/xander/my01projects/piscine-java-test/student/$EXERCISE_NAME"

# Vérifie si le dossier source existe
if [ ! -d "$SOURCE_DIR" ]; then
  echo "Erreur : Le dossier $SOURCE_DIR n'existe pas."
  exit 1
fi

# Copie le dossier source vers la destination
echo "Copie de $SOURCE_DIR vers $DEST_DIR"
cp -r "$SOURCE_DIR" "$DEST_DIR"

# Vérifie si le fichier ExerciseRunner.java existe dans le dossier de destination et le supprime si oui
if [ -f "$DEST_DIR/ExerciseRunner.java" ]; then
  echo "Suppression de ExerciseRunner.java dans $DEST_DIR"
  rm "$DEST_DIR/ExerciseRunner.java"
fi

# Exécute la commande avec la variable EXERCISE
cd /home/xander/my01projects/piscine-java-test/
EXERCISE="$EXERCISE_NAME" ./entrypoint.sh

# Suppression du dossier de destination après l'exécution
echo "Suppression de $DEST_DIR"
rm -rf "$DEST_DIR"

