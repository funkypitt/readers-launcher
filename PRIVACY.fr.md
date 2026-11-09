# Politique de confidentialité — Reader's Launcher

*Dernière mise à jour : 8 novembre 2026*

Reader's Launcher (`com.freedomfighter.readerslauncher`) est publiée par Pierre Gallaz. C'est un écran d'accueil Android en texte seul : une colonne de noms d'applications et de petits widgets en texte, avec un lecteur de livres très simple à côté. Elle est gratuite, sans publicité, sans compte et sans pistage.

## Données collectées par l'application

Aucune. L'application ne collecte, ne conserve ni ne transmet aucune donnée personnelle, et elle ne contient aucune bibliothèque d'analyse d'audience, de publicité ou de rapport de plantage.

## Utilisation du réseau

L'application elle-même ne parle jamais à un serveur de l'éditeur. Le réseau n'est utilisé que par la tuile météo, si vous en ajoutez une :

- pour un lieu en Suisse, le nom du lieu est converti en code postal par swisstopo (api3.geo.admin.ch) et les prévisions viennent de MétéoSuisse (app-prod-ws.meteoswiss-app.ch) ;
- ailleurs, le nom du lieu est cherché et les prévisions obtenues auprès d'Open-Meteo (geocoding-api.open-meteo.com, api.open-meteo.com).

Chaque requête ne porte que les coordonnées ou le nom du lieu, rien d'autre, et n'a lieu qu'au plus toutes les 30 minutes pendant que la tuile est affichée. Sans tuile météo, l'application ne se connecte à rien.

## Données conservées sur le téléphone

Votre écran d'accueil (tuiles, catégories, applications masquées ou renommées, réglages), le cache météo et les livres que vous chargez restent dans l'espace privé de l'application sur le téléphone. Ils sont supprimés avec l'application. La sauvegarde Android peut copier l'écran d'accueil et les réglages (pas les fichiers de livres) vers le compte Google configuré sur le téléphone ; cela dépend des réglages de sauvegarde du téléphone, pas de l'application. Vous pouvez aussi exporter l'écran d'accueil dans un fichier par le menu de partage, uniquement quand vous le demandez.

Les tuiles qui montrent un mot du jour, un agenda, des tâches, des notes, un livre, un enregistrement ou une séance de pleine conscience les lisent dans les applications installées sur le téléphone (Le Littré, l'agenda, Tasks.org ou Reader's Tasks, Reader's Notes, Reader's Books, Reader's Recorder, Reader's Mindful Tool, Reader's Night Filter, Reader's Attention). Rien ne quitte le téléphone.

## Permissions

- **Voir toutes les applications** : un écran d'accueil doit lister chaque application installée pour l'afficher et la lancer.
- **Accès aux données d'utilisation** (facultatif, accordé dans les réglages du système) : uniquement pour la liste « applications ouvertes », obtenue en glissant vers le haut et en maintenant, qui montre les applications utilisées dans les six dernières heures. L'application ne lit rien d'autre dans les statistiques d'utilisation et ne les conserve pas.
- **Position** (approximative, facultative) : uniquement si vous laissez la tuile météo trouver votre lieu au lieu de le taper.
- **Agenda** (facultatif) : uniquement si vous ajoutez la tuile agenda, qui montre le prochain événement.
- **Lier des widgets** : pour afficher les widgets standard d'autres applications sur l'écran d'accueil, comme tout écran d'accueil.
- **Déployer la barre d'état** : un glissement vers le bas ouvre le volet des notifications.
- **Demander la suppression d'applications** : l'entrée « désinstaller » du menu d'une application, qui ouvre la confirmation du système.
- **Internet** : la tuile météo décrite ci-dessus.

## Enfants

L'application ne s'adresse pas aux enfants et ne collecte de données de personne.

## Contact

Pierre Gallaz — pierregallaz@gmail.com

Code source : https://github.com/funkypitt/readers-launcher
