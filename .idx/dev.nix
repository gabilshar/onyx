# Configuration Nix optimisée pour le projet Onyx (Android Java)
# Ce fichier définit l'environnement de développement reproductible.
{ pkgs, ... }: {
  # Utilisation d'un canal stable pour la cohérence des versions
  channel = "stable-24.05"; 

  packages = [
    pkgs.jdk17                # Version de Java recommandée pour Android moderne
    pkgs.android-tools        # Outils ADB et CLI Android
    pkgs.gradle               # Système de construction Gradle
    pkgs.unzip                # Nécessaire pour l'extraction de certains composants SDK
  ];

  env = {
    # Définit le chemin du JDK pour Gradle et les extensions
    JAVA_HOME = "${pkgs.jdk17}";
    # Force Gradle à utiliser le JDK 17 pour éviter les conflits de version
    GRADLE_OPTS = "-Dorg.gradle.java.home=${pkgs.jdk17}";
  };

  idx = {
    # Extensions VS Code essentielles pour le développement Onyx
    extensions = [
      "redhat.java"                       # Support du langage Java
      "vscjava.vscode-java-debug"         # Débuggeur Java
      "vscjava.vscode-java-dependency-viewer" # Gestionnaire de dépendances
      "vscjava.vscode-gradle"             # Intégration Gradle
      "redhat.vscode-xml"                 # Support XML pour les layouts Android
      "google.firebase-vscode"            # Outils Firebase
      "vscjava.vscode-java-pack"          # Pack Java complet (inclut maven, gradle, etc.)
    ];

    workspace = {
      # Exécuté une seule fois à la création ou lors d'un rebuild important
      onCreate = {
        # Rend le wrapper exécutable et télécharge les dépendances initiales
        setup-gradle = "chmod +x gradlew && ./gradlew --version";
      };
      
      # Exécuté à chaque démarrage du workspace
      onStart = {
        # Préchauffe le démon Gradle pour accélérer le lancement de la preview
        gradle-warmup = "./gradlew help";
      };
    };

    # Configuration du système de preview
    previews = {
      enable = true; 
      previews = {
        # Définit l'émulateur Android comme preview principale
        android = {
          manager = "android";
        };
      };
    };
  };
}
