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
# Chemin du script git_push.sh
GIT_PUSH_SCRIPT="/home/xander/my01projects/piscine-java/git_push.sh"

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

# Exécute la commande avec la variable EXERCISE et capture la sortie des tests
cd /home/xander/my01projects/piscine-java-test/
EXERCISE="$EXERCISE_NAME" ./entrypoint.sh | tee test_output.log

# Suppression du dossier de destination après l'exécution
echo "Suppression de $DEST_DIR"
rm -rf "$DEST_DIR"

# Vérifie si le test a réussi en cherchant "0 tests failed" dans la sortie
if grep -q "0 tests failed" test_output.log; then

  # Suppression du fichier de log
  rm test_output.log
  echo "Tous les tests ont réussi, lancement de git_push.sh"
  
  cd /home/xander/my01projects/piscine-java/
  "$GIT_PUSH_SCRIPT" "$EXERCISE_NAME"
else
  echo "Certains tests ont échoué, git_push.sh ne sera pas exécuté."
fi


