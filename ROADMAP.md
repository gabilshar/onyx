Application ONYX

Fonctionnalités
1. SOCLE TECHNIQUE
Plateforme : Application Android Native (Java) - Installation via APK.
Backend (Moteur) : Firebase (Google).
Firestore : Base de données Temps Réel (Synchronisation immédiate).
Storage : Stockage des preuves médias et photos de profil.
Auth : Connexion sécurisée Email/Pass.
Design Système :
Mode Normal : "Chic-Transgressif" (Noir Charbon / Or / Blanc).
Mode Puni : "Mode Dégradé" (Rouge Sang / Alerte).
Mode Sécurité : "Code Blanc" (Blanc pur / Vert Soin).
2. ARCHITECTURE D/s (CŒUR DU SYSTÈME)
Le "Brouillard de Guerre" (Niveaux d'Accréditation) :
Système de Phases (1 à 4). possibilité d’ajouter, modifier les phases.
Masquage automatique du futur (Tâches, Récompenses, Punitions des phases supérieures sont invisibles pour la Soumise).
Passage de phase contrôlé manuellement par l'Admin.
Gestion des Tâches :
Deadlines : Notifications de rappel automatiques (-30 min et -10 min avant l'heure limite).
Types de validation : Preuve Photo/Vidéo, Check-in GPS, Chronomètre, Champ Text.
Distinction : Routines (Quotidien) vs Défis (Ponctuel, High risk/reward).
3. INTERFACE SOUMISE (AMÉLIE)
Profil & Identité :
Gestion de sa Photo de Profil.
Indicateur de présence : Pastille verte sur sa photo (visible uniquement par le Maître) quand elle est connectée.
Dashboard :
Affichage central du compteur de Points (Temps réel).
Liste des tâches du jour filtrée par sa Phase.
Communication :
Chat Intégré sécurisé (Texte + Médias).
Questionnaire Hebdo (Auto-évaluation modifiable par l'Admin).
4. INTERFACE MAÎTRE (ADMIN)
God Mode (Contrôle Total) :
Ajout/Modification/Suppression de tâches et récompenses en direct.
Ajustement manuel des points (Bonus/Malus immédiat).
Surveillance Panoptique :
Carte GPS Temps Réel (Dernière position connue).
Statut de connexion (En ligne / Hors ligne).
Validation ou Rejet des preuves envoyées.
Gestion des Sanctions :
Bouton "DÉCLENCHER" (Active le mode dégradé).
Bouton "LEVER" (Retour à la normale).
5. SYSTÈME PUNITIF (MODE DÉGRADÉ)
Activation : Manuelle (Décision Maître).
Effet Visuel :
Bannière "SANCTION ACTIVE" rouge épinglée en haut de l'écran (Impossible à fermer).
Compteur de points masqué.
La Double Peine (Mécanique Économique) :
Les tâches restent accessibles et réalisables (pas de blocage).
MALUS 50% : Tant que la punition est active, tous les points gagnés sont divisés par 2 automatiquement. arrondi au supérieur.
Sortie : Obligation de soumettre une "Expiation" (Preuve spécifique) pour demander la levée de la sanction.
6. SÉCURITÉ & URGENCE (KILL SWITCH)
CODE BLANC (Urgence Vitale / Crise) :
Déclenchement : Bouton dédié (Soumise ou Maître).
Effet : Suspension immédiate du jeu. L'interface devient blanche et affiche uniquement les consignes de soin (Dormir, Manger, Médicaments). Plus de points, plus d'ordres.
CODE BLEU (Retour au Calme) :
Déclenchement : Bouton de reprise progressive.
Effet : Réactivation du Dashboard normal et des compteurs.
7. ÉCONOMIE & DONNÉES
Le Magasin (Dépenses) :
Catalogue de récompenses filtré par Phase.
Système d'achat avec débit immédiat des points.
Historique (Logs) :
Archivage de toutes les actions (Tâches réussies/ratées, achats, sanctions).
Consultable par l'Admin pour analyse.
Gestion des Incapacités (Joker) :
Possibilité de signaler une tâche comme "Impossible" (avec justification obligatoire) sans déclencher le Code Blanc.
Soumis à validation Admin.

8. FUTURES EXTENSIONS (V2)
Geofencing : Alertes automatiques en cas de sortie de zone (Maison/Travail).
Biométrie : Récupération du rythme cardiaque (via Google Fit/Watch).
Protocole Aléatoire : Demandes de présence impromptues (Vibration -> Réponse en <5min).
9. MAINTENANCE & SYSTÈME
Mise à jour OTA (Over The Air) : Détection automatique des nouvelles versions de l'appli et lien de téléchargement in-app.
Mode Hors-Ligne : Possibilité de valider des tâches sans réseau (Synchro automatique au retour de la connexion).
Settings : Gestion de compte (Logout, Password) et filtre des notifications (Admin).

L’interface

AMÉLIE - HOME PAGE (Dashboard)
1. BARRE DE NAVIGATION (COMMUNE)
Barre fixe en bas de l'écran, présente sur tous les onglets (sauf Code Blanc).
5 Icônes :
🏠 Home (Vue d'ensemble / Urgence immédiate).
📝 Tâches (Liste complète / Planning).
📅 Agenda (Planification)
💬 Chat (Messagerie avec le Maître).
🎁 Magasin (Récompenses).
⚖️ Punitions (Affiche en lecture seule des punitions)
👤 Profil (Stats / Paramètres).

2. ÉTAT NORMAL (Mode Luxe & Focus)
Design : Noir Charbon (#121212) / Or (#D4AF37) / Blanc Cassé.
HEADER (En haut) :
Gauche : Photo de Profil (Ronde) + Pastille Réseau (🟢 Sync / 🟠 Hors-ligne).
Centre : texte de bienvenue : “Bonjour Chienne”
Droite : Icône 🛡️ Bouclier (Discret).
Action : Appui long 3 secondes = Déclenche le CODE BLANC.
HERO (Centre - Le Score) :
Immense cercle fin doré.
Compteur de Points au centre (ex: 1240).
Animation fluide lors des gains/pertes.
CORPS (Focus Immédiat) :
Ne liste pas toutes les tâches (voir onglet dédié), mais uniquement l'urgence du moment.
Carte "PROCHAINE DEADLINE" :
Affichage unique de la tâche la plus urgente.
Compte à rebours dynamique (ex: "Expire dans 14 min").
Bouton d'action rapide (ex: "Valider maintenant").
Possibilité d’afficher plusieurs tâches si même deadline.

3. ÉTAT DÉGRADÉ (Mode Punitif)
Design : Noir teinté Rouge (#150000) / Rouge Sang (#B00020).
HEADER (Sticky - Alerte) :
Remplace le Header normal. Bande rouge "SANCTION ACTIVE".
Icône 🛡️ Bouclier reste accessible (Sécurité avant tout).
HERO (La Dette) :
Compteur de points MASQUÉ.
Remplacé par un bloc "EXPIATION REQUISE".
Affiche le motif de la punition.
Affiche la description de la punition
Bouton central unique : [SOUMETTRE PREUVE/EXCUSE].
CORPS (L'Entrave) :
Carte "Focus" affichant la prochaine tâche normale, mais avec le badge PÉNALITÉ -50% clignotant.
Rappel constant que le travail ne rapporte que la moitié des points.
NAVIGATION :
Onglet 🎁 Magasin désactivé (Grisé/Barré). Les autres onglets restent accessibles.

4. ÉTAT CODE BLANC (Mode Soin)
Design : Blanc Pur (#FFFFFF) / Vert Médical (#4CAF50).
HEADER :
Titre : "Protocole de Repos".
Aucune photo, aucun nom.
CONTENU :
Message apaisant : "Système en veille."
Grille d'icônes de rappels vitaux (Sommeil, Repas, Hydratation, Médicaments).
Aucun point, aucune tâche, aucune punition.
PIED DE PAGE (Sortie) :
Barre de navigation SUPPRIMÉE.
Bouton unique large (Bleu) : CODE BLEU (Appui long 3s pour reprise).

AMÉLIE - ONGLET TÂCHES
1. STRUCTURE GÉNÉRALE
Philosophie : Une "To-Do List" stricte et chronologique. Pas de fioritures.
Organisation : Liste verticale défilante séparée en deux blocs distincts.
2. SECTION HAUTE : LES DÉFIS (Ponctuel / High Stakes)
Placée au sommet pour attirer l'attention.
Visuel : Cartes plus larges, fond légèrement plus clair (#1E1E1E) avec une bordure dorée fine.
Contenu :
Titre du défi (ex: "Séance Photo Lingerie").
Gain important mis en valeur (ex: +50 PTS).
Badge "Temps limité" (ex: "Expire : Dimanche 20h").
3. SECTION BASSE : LA ROUTINE (Quotidien)
La liste des obligations journalières, triée par heure limite. Amélie peut voir toutes les tâches de la semaine. Prévoir un séparateur entre les tâches du jour et les autres.
Design de la "Tuile Tâche" (Ligne) :
Gauche : Icône représentative (Goutte, Haltère, Livre, Cadenas).
Centre :
Titre (ex: "Hydratation Matin").
Sous-titre discret : Heure limite (ex: "Avant 10h00").
Droite :
Gain (ex: +5 PTS).
Perte de points (ex: -10 PTS)
Indicateur d'état (Voir point 5).
Bas : un petit historique minimaliste d’une semaine sous forme de ronds (tache effectuée), croix (tâche ratée)
4. L'ÉCRAN DE DÉTAIL (L'Action)
S'ouvre quand elle clique sur une tâche. C'est une "Feuille" qui remonte du bas de l'écran (Bottom Sheet) ou une nouvelle page.
En-tête : Titre complet + Description détaillée 
Zone de Preuve (Dynamique selon le type) si configuré dans la tâche :
Type PHOTO/VIDÉO : Grand bouton "OUVRIR CAMÉRA" (L'appli utilise sa propre caméra, empêche l'upload depuis la galerie pour éviter la triche, sauf si autorisé).
Type GPS : Bouton "CHECK-IN POSITION" (Affiche sa position actuelle sur une mini-carte + bouton Valider).
Type CHRONO : Un Timer intégré. Bouton "LANCER" -> "STOP".
Type TEXTE : Champ de saisie pour rapport ou réflexion.
Si aucune preuve n'est demandée, remplacer cette zone par un bouton “Valider la tâche” qui validera la tâche automatiquement et créditera les points sans que le maître ait à intervenir.

Zone "Joker" (Incapacité) :
Tout en bas, petit lien discret en texte gris/rouge : "Déclarer une incapacité".
Ouvre un champ obligatoire : "Justification" (ex: Migraine, Malade...).
Ne valide pas la tâche, mais la marque en "EXCUSÉE ?" (En attente de ta validation).

5. LES ÉTATS VISUELS (Statuts)
Chaque tâche dans la liste a un code couleur/icône à droite :
⚪ À FAIRE : Cercle vide ou gain affiché en blanc.
🟠 EN ATTENTE : Sablier (Preuve envoyée, en attente de validation Admin ou Réseau).
🟢 VALIDÉ : Coche verte (Points crédités).
🔴 ÉCHEC : Croix rouge (Deadline dépassée ou Preuve rejetée).
🟣 EXCUSÉE : Point d'interrogation violet (Demande d'incapacité envoyée).
6. COMPORTEMENT SPÉCIFIQUE "MODE PUNI"
Si une punition est active :
Visuel : Toute la liste passe en niveau de gris (désaturée).
Le Malus : À côté de chaque gain de point, une étiquette rouge -50% est ajoutée.
Exemple visuel : +10 (barré) +5 (rouge).
Interdiction : Les "DÉFIS" (Section haute) sont verrouillés (Cadenas). Elle ne peut faire que sa routine de base pour survivre, pas gagner de gros points.

AMELIE - AGENDA (Planification)
Sépare l'exécution (Tâches) de l'organisation (Temps).
1. STRUCTURE
Vues : Sélecteur en haut (Mois / Semaine / Jour). Par défaut : Semaine (pour bien voir les créneaux libres).
Visuel : Style "Google Agenda" sombre.
2. LES BLOCS DE TEMPS
🟦 BLOCS BLEUS (Personnels) :
Ce sont ses rendez-vous (Dentiste, Travail, Sortie).
Elle les ajoute via un bouton +.
Validation : Quand elle ajoute un RDV, il apparaît en "Hachuré" (En attente). Tu reçois une notif. Si tu valides, il devient Bleu plein.
AMELIE - ONGLET MAGASIN (Récompenses)
1. STRUCTURE GÉNÉRALE
Philosophie : Une galerie "Plaisir & Désir".
Organisation :
Haut de page : Onglet "CATALOGUE" (Pour acheter).
Bas de page : Onglet "INVENTAIRE" (Pour utiliser).
2. LE CATALOGUE (L'Achat)
Les récompenses des phases supérieures sont totalement invisibles (pas seulement grisées).
Design de la "Carte Récompense" :
Visuel : Photo immersive (Restaurant, Sextoy, Soirée...).
Prix : Affiché en OR (ex: 💎 400 PTS).
Règle d'Achat Unique (Anti-Spam) :
Elle peut acheter une récompense plusieurs fois dans sa vie, mais une seule fois à la fois.
Si elle possède déjà un "Ticket Resto" dans son inventaire, le bouton "ACHETER" du catalogue devient gris (Inactif) avec la mention "Déjà en inventaire".
Elle doit consommer le ticket actuel avant de pouvoir en racheter un nouveau.
Si Solde insuffisant : Le bouton ACHETER est grisé et affiche une barre de progression (ex: 'Manque 50 pts').
3. L'INVENTAIRE (Le Portefeuille)
C'est ici que sont stockés ses achats validés.
Design du "Ticket" :
Une carte rectangulaire qui ressemble à un billet d'entrée ou un bon.
Titre + Date d'achat.
États du Ticket :
🟠 EN ATTENTE : Le Maître n'a pas encore validé l'achat. (Bouton "UTILISER" désactivé).
🟢 VALIDE : Le Maître a approuvé. Le Ticket est prêt.
Action : Un bouton "CONSOMMER MAINTENANT" est disponible.
🔴 Refusé : Le Maître a dit NON. (Préciser si remboursé ou non dans les règles, par défaut : remboursé).
4. LE RITUEL DE CONSOMMATION
C'est le moment où elle "encaisse" sa récompense avec toi.
Action : Au moment de profiter de la récompense (ex: au début du dîner ou avant la séance), elle clique sur "CONSOMMER MAINTENANT" devant toi.
Effet :
Une animation de "déchirure" ou de validation visuelle.
Le ticket disparaît définitivement de l'inventaire.
Déblocage : La récompense redevient disponible à l'achat dans le Catalogue.
Historique : L'action est logguée dans l'historique Admin ("Récompense X consommée à [Heure]").
5. COMPORTEMENT SPÉCIFIQUE "MODE PUNI"
Catalogue : Verrouillé (Cadenas rouge). Achat impossible.
Inventaire : Accessible en lecture seule, mais le bouton "CONSOMMER" est bloqué. Même si elle a payé pour un resto, elle ne peut pas "encaisser" son ticket tant qu'elle est punie.

AMELIE - L'ARSENAL (Punitions)
Accessible via l'icône ⚖️ sur la Home Page. C'est le catalogue de la peur.
1. STRUCTURE (Le Mur des Sanctions)
Layout : Une grille de cartes (2 colonnes), similaire au Magasin, mais visuellement opposée (Atmosphère froide/inquiétante).
Philosophie : "Tout est possible à tout moment". Aucune faute n'est mentionnée. Ce sont juste des outils à ta disposition.
2. DESIGN DE LA CARTE "PUNITION"
Visuel : Une icône ou une photo sombre illustrant la sanction (ex: Un coin de mur, des lignes d'écriture, une paire de menottes, un cadenas).
Titre : Nom de la sanction (ex: "Privation de Sortie" ou "Lignes d'écriture").
Intensité : Affichée sous forme de crânes 💀 ou de niveau (ex: Niveau 2).
Description : Court texte explicatif (ex: "Interdiction formelle de quitter le domicile pendant 24h").
3. INTERACTION (Consultation seule)
Clic sur une carte :
Affiche les détails complets.
Mention en rouge : "Cette sanction est applicable à la discrétion du Maître."
Pas d'action possible (Elle ne peut pas "s'acheter" une punition, elle ne peut que la subir).
4. ÉTAT DU CASIER (Header)
En haut de la page, un bandeau récapitulatif :
"Dernière sanction : Il y a [X] jours"
"Statut actuel : Sous surveillance / Puni"



AMÉLIE - ONGLET CHAT (Communication)
1. STRUCTURE GÉNÉRALE
Philosophie : Une ligne directe et omnisciente avec l'Autorité.
Design :
Fond : Noir uni.
Barre Supérieure :
Titre : “pseudo du maître”
Statut : "En ligne" / "Dernière vue à...".
Boutons d'Appel : Deux icônes à droite (📞 Téléphone / 🎥 Caméra) pour lancer un appel Audio ou Visio via l'application.
2. LA CONVERSATION (Le Traçage)
Bulles de Message :
Amélie (Droite) : Fond Or Pâle (#D4AF37), Texte Noir.
Maître (Gauche) : Fond Gris Sombre (#333333), Texte Blanc.
Système d'Accusé de Réception (Strict) :
Sur TOUS les messages (Texte, Photo, Vidéo, Son), un système de coches indique l'état :
✓ (Gris) : Envoyé.
✓✓ (Gris) : Reçu sur le téléphone du Maître.
✓✓ (Bleu) : LU / VU par le Maître. (Elle sait que tu sais).
3. LA ZONE DE SAISIE (Les Outils)
En bas de l'écran.
Champ Texte : "Écrire un message...".
Boutons d'Action :
📷 Caméra Directe : Prise de photo/vidéo instantanée.
📎 Trombone (Upload) : Ouvre la Galerie du téléphone pour envoyer des photos/vidéos déjà enregistrées ou des fichiers audio (sons).
🎙️ Micro : Appui long pour enregistrer une note vocale.
4. LES APPELS (Audio / Visio)
Appels Entrants (Quand tu l'appelles) :
L'écran de sonnerie prend le dessus sur tout (Plein écran).
Photo du Maître en grand.
Bouton "DÉCROCHER" (Vert) uniquement (un bouton "Refuser" qui déclenche une pénalité automatique, à définir).
Raccrocher automatiquement au bout de 30 secondes.
Appels Sortants (Quand elle t'appelle) :
Elle peut tenter de te joindre via les boutons de la barre supérieure.
5. COMPORTEMENT SPÉCIFIQUE
Mode Puni :
Le Chat reste ouvert (texte/médias) pour les supplications.
Les Appels Sortants (d'elle vers toi) peuvent être bloqués (gris) pour l'isoler, mais tu peux toujours l'appeler.
Mode Code Blanc :
ACCÈS TOTALEMENT BLOQUÉ. Pas de chat, pas d'appels via l'appli. Utilisation du téléphone standard pour les urgences.
6. RÈGLES & AUTOMATISME
Archivage Forcé : Amélie ne dispose d'aucune option pour supprimer ou modifier ses messages envoyés. Tout écrit est définitif.
Log Système : Les événements majeurs (Tâche validée, Punition déclenchée, Récompense achetée) s'insèrent automatiquement dans le fil de discussion sous forme de petits messages systèmes (Gris clair). Cela permet d'avoir un contexte chronologique entre vos discussions et ses actions.

AMÉLIE - ONGLET PROFIL (Identité)
1. STRUCTURE GÉNÉRALE
Philosophie : Une fiche de matricule. Sobre et statistique.
Design : Fond noir, informations structurées en blocs.
2. HEADER (L'Identité)
Photo de Profil : Grande, centrée.
Action : Clic pour modifier la photo (Ouvre la galerie/caméra).
Nom/Matricule : Affiché juste en dessous.
Compteur Global :
Rappel du solde de points actuel.
(Optionnel) Total des points gagnés "à vie" (Historique de carrière).
3. STATISTIQUES (Le Miroir)
Une section graphique pour lui montrer sa "performance".
Taux de Réussite : Un pourcentage (ex: "85% de tâches réussies cette semaine").
Code couleur : Vert si > 80%, Orange si > 50%, Rouge si < 50%.
Série Actuelle (Streak) : "7 jours sans punition" (pour la motiver à tenir).
4. HISTORIQUE (Journal)
Un bouton ou une liste déroulante "Voir l'Historique".
Donne accès à la liste de ses jours précédents - une semaine (pour voir ce qu'elle a fait hier ou avant-hier), en mode lecture seule.
5. PARAMÈTRES (Maintenance)
En bas de page.
Compte : Changer mot de passe / Déconnexion.
Notifications : Elle ne peut PAS désactiver les notifications. seul le maître peut le faire pour elle à sa demande.
Version App : Affichage du numéro de version (ex: v1.0) pour vérifier les mises à jour.



ARNAUD - HOME PAGE (Dashboard)
1. NAVIGATION GÉNÉRALE (Menu Admin)
Barre fixe en bas avec 5 onglets stratégiques.
📊 Dashboard : Vue d'ensemble (Status, GPS, Alertes).
✅ Validations : Le centre de tri des preuves en attente.
📅 Agenda : L’agenda d’Amélie
⚖️ Punitions : Gestion des sanctions (Arsenal, Historique, Application).
⚙️ Gestion : Création/Modif des Tâches et Récompenses.
💬 Chat : Messagerie directe.
(Note : La fiche "Sujet" est désormais accessible en cliquant sur la photo d'Amélie en haut du Dashboard).

2. DASHBOARD (COMMAND CENTER)
L'écran d'accueil par défaut. Vision globale immédiate.
A. LE HEADER "SUJET" (Barre d'État)
Une fiche synthétique en haut de l'écran.
Visuel : Photo d'Amélie (Ronde) + Nom.
Action : Clic ouvre la Fiche Technique complète (Stats, Phases).
Indicateurs Techniques (Espionnage) :
🔋 Batterie : Niveau de batterie de son téléphone (ex: 34%).
📡 Réseau : Statut de connexion (En ligne / Dernière vue il y a 5 min).
📍 Localisation : Adresse textuelle précise.
Indicateurs de Jeu :
Solde : Son nombre de points actuel (ex: 1240 PTS).
Phase : Phase actuelle (ex: PHASE 2).
B. LA CARTE LIVE (L'Œil)
Juste sous le header, une carte interactive (Google Maps sombre).
Fonction : Affiche sa dernière position GPS connue en temps réel.
Action : Un clic sur la carte l'ouvre en plein écran pour le tracking précis.
C. LA FILE D'ATTENTE (L'Inbox)
C'est ta "To-Do List" à toi. Si Amélie a travaillé, ça s'affiche ici.
Si vide : Message "R.A.S - Sujet en attente d'ordres".
Si actif : Liste des notifications cliquables.
Exemple : 📸 3 Preuves en attente (Ouvre l'onglet Validations).
Exemple : 🎁 1 Achat à valider (Dîner aux chandelles).
Exemple : 🃏 Demande d'Incapacité (Migraine).
D. PANNEAU DE COMMANDE RAPIDE (Action)
Trois gros boutons en bas (au-dessus de la navigation) pour agir vite.
🟢 DONNER POINTS : Pour une récompense spontanée ("Good Girl").
🔴 SANCTION RAPIDE : Raccourci vers l'onglet Punitions pré-sélectionné.
🛡️ CODE BLANC (Force) : Te permet de déclencher/désactiver le mode sécurité à distance.

3. ÉTATS SPÉCIAUX DU DASHBOARD
Si Amélie est en PUNITION :
Le fond du Dashboard se teinte légèrement de rouge.
Un compte à rebours s'affiche : "Temps restant punition : 1h 20m".
Bouton rapide : "LEVER LA SANCTION".
Si Amélie est en CODE BLANC :
Alerte visuelle majeure.
Affiche l'heure du déclenchement.
Bouton rapide : "APPELEZ SUJET" (Raccourci téléphone).

ARNAUD - ONGLET VALIDATIONS (Le Juge)
1. STRUCTURE GÉNÉRALE
Philosophie : "Tinder for Control". Validation rapide par gestes ou clics.
Si vide : Message "Aucune preuve en attente".
Si chargé : Affiche les cartes de preuves une par une.
2. LA CARTE DE PREUVE (Le Dossier)
L'écran affiche la preuve en cours de traitement en grand.
En-tête :
Titre de la tâche (ex: "Sport - Squats").
Heure de soumission (ex: "Reçu à 19h42 - Dans les temps").
Le Contenu (La Preuve) :
Photo/Vidéo : S'affiche en grand. Possibilité de zoomer.
GPS : Une mini-carte avec le point validé et l'heure.
Texte : Le rapport écrit par Amélie.
L'Historique (Contexte) :
Petit indicateur discret : "3ème validation de suite sur cette tâche" (Pour savoir si elle est constante).
3. LES ACTIONS DE JUGEMENT
En bas de l'écran, trois gros boutons d'action :
❌ REFUSER (Gauche) :
Ouvre une mini-popup "Motif du refus" (ex: "Photo floue", "Pas assez d'effort", "Triche").
Conséquence : La tâche passe en "ÉCHEC". Elle doit recommencer.
Un bouton vers l’onglet punition pour possibilité de punir.
💬 COMMENTER (Centre - Optionnel) :
Permet d'envoyer une réponse rapide dans le Chat liée à cette preuve (ex: "Belle posture").
Ne valide pas encore, c'est juste une interaction.
✅ VALIDER (Droite) :
Conséquence : Crédite les points immédiatement.
Envoie une notif "Validé" à Amélie.
Passe à la preuve suivante automatiquement.
4. CAS SPÉCIAL : DEMANDE D'ACHAT
Si la "preuve" est une demande d'achat du Magasin :
Affiche la récompense demandée et son coût.
Affiche son solde actuel AVANT et APRÈS achat (pour que tu voies si elle se met à sec).
Boutons : REFUSER (Rembourse les points) ou APPROUVER (Valide le ticket).
5. CAS SPÉCIAL : LE JOKER
Un bloc "DEMANDE D'INCAPACITÉ" à la fin de la section Validations.
 Boutons : REFUSER (la tâche reste active et inchangée), APPROUVER (la tâche devient grisée pour la journée et il n’y a pas de perte de points), ACCORD PARTIEL (la tâche devient grisée pour la journée, mais perte de 50% des points prévus pour la non complétion de la tâche). Les tâches grisées deviennent actives dès la date limite pour l’accomplir dépassée.

ARNAUD - ONGLET AGENDA (Le Contrôle du Temps)
1. VUE GLOBALE
Visuel : Une vue "Calendrier" sombre (Semaine ou Mois).
Contenu Unique (Les Blocs Bleus) :
Seuls les rendez-vous personnels déclarés par Amélie apparaissent ici (ex: Travail, Dentiste, Sortie).
Aucune pollution : Vos tâches et ordres n'apparaissent pas. L'écran est dédié à sa vie extérieure.
2. VALIDATION DES DISPONIBILITÉS
Code Couleur :
Hachuré : RDV ajouté par Amélie, en attente de votre accord.
Bleu Plein : RDV que vous avez validé.
Actions :
Un clic sur un bloc hachuré ouvre une popup.
❌ REFUSER : Le bloc est supprimé. Elle reçoit une notif "Sortie non autorisée".
✅ VALIDER : Le bloc est confirmé. Elle a la permission d'y aller.

ARNAUD -  ONGLET PUNITIONS (Le Tribunal)
1. MONITORING (État Actuel)
En haut de page : Un bandeau d'état.
Si calme : "STATUT : NORMAL - Dernière sanction il y a [X] jours."
Si Puni : Fond ROUGE pulsant.
"SANCTION EN COURS : [Nom de la punition]".
Chrono : "Reste 24 min".
Bouton d'Action : "LEVER MAINTENANT" (Arrête la punition et remet l'appli en mode normal).
2. L'ARSENAL (Catalogue de Sanctions)
Liste de toutes les punitions que tu as créées.
Affichage : Liste compacte pour l'efficacité.
Chaque ligne contient :
Icône & Nom : (ex: 🧱 Coin).
Coût/Durée : (ex: -50 pts / 30 min).
Bouton "ÉCLAIR" (Action) : Un bouton d'exécution immédiate.
Clic : Ouvre une popup de confirmation "Appliquer 'Coin' maintenant ?".
Validation : Déclenche instantanément le Mode Puni sur le téléphone d'Amélie (son écran devient rouge, magasin bloqué, notif sonore stridente).
3. GESTION DES LOIS (Configuration)
Bouton Flottant + : Pour ajouter une nouvelle punition à l'arsenal.
Champs de création :
Titre : Nom de la sanction.
Description : Ce qu'elle doit faire (visible sur son écran).
Impact Points : Malus automatique (ex: -100).
Durée du Mode Puni : Temps de blocage de l'appli (ex: 1h, 24h, ou "Indéfini jusqu'à levée manuelle").
Phase requise : Pour réserver certaines punitions aux phases avancées.
4. CASIER JUDICIAIRE (Historique)
Une section en bas de page (ou un onglet secondaire).
Liste chronologique des sanctions appliquées.
Utilité : Te permet d'analyser son comportement sur le mois (ex: "Elle a pris 3 punitions cette semaine, il faut sévir").

ARNAUD - ONGLET GESTION (L'Architecte)
1. GESTION DU SUJET (Amélie)
Niveau & Phase :
Affiche la phase actuelle (ex: Phase 2).
Action : Sélecteur pour changer de phase manuellement (Débloque/Bloque du contenu).
Banque (Points) :
Affiche le solde actuel.
Bouton +/- : Permet d'ajouter ou retirer des points "magiques" (hors tâches) avec un motif (ex: "+50 pts - Cadeau bon comportement").
2. ÉDITEUR DE TÂCHES (Le Travail)
ÉDITEUR DE TÂCHES (Le Travail)
La Liste : Affiche toutes les tâches actives.
Actions sur une tâche existante :
Clic simple : Ouvre la fiche pour MODIFIER (changer le titre, les points, l'heure).
Icône Corbeille 🗑️ : Pour SUPPRIMER définitivement une tâche. Une popup de confirmation s'affiche pour éviter les erreurs.
Bouton + : Créer une nouvelle tâche.
Paramètres : Titre, Description, Gain (Pts), Récurrence, Type de preuve, Heure limite, phase.
Option "Défi" : Case à cocher pour en faire une "Section Haute".
3. ÉDITEUR DE MAGASIN (Les Désirs)
La Liste : Affiche les récompenses disponibles.
Actions sur une récompense :
Clic simple : Ouvre pour MODIFIER (changer le prix, la photo).
Icône Corbeille 🗑️ : Pour SUPPRIMER une récompense du catalogue.
Bouton + : Ajouter une récompense.
Paramètres : Titre, Photo, Prix (Pts), Phase requise.

4. MAINTENANCE
Reset : Remise à zéro des compteurs (si besoin de recommencer une saison).
Export : Exporter l'historique en CSV (pour tes archives).










