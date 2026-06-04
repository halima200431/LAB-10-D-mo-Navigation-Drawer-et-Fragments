# LAB 10 — Smart Campus Navigation Drawer

Ce projet est une application Android de type **Navigation Drawer Activity** personnalisée, développée dans le cadre du LAB 10. Elle utilise une architecture basée sur des **Fragments** pour offrir une navigation fluide et moderne.

## 📱 Aperçu de l'application

L'application "Smart Campus" permet de naviguer entre différentes sections via un menu latéral (Drawer) :

- **Accueil** : Un écran de bienvenue avec un design sombre et une carte descriptive des objectifs du lab.
- **Statistiques** : Un tableau de bord (dashboard) affichant des informations sous forme de cartes.
- **Modules** : Une liste interactive des modules de cours avec gestion des clics via des messages Toast.

## 🚀 Fonctionnalités principales

- **Navigation Drawer** : Menu latéral escamotable avec icônes personnalisées.
- **Gestion des Fragments** : Utilisation du `FragmentManager` pour remplacer dynamiquement le contenu de l'écran.
- **Design Personnalisé** :
    - Thème de couleurs moderne (Navy, Cyan, Mint).
    - Arrière-plans en dégradé (`bg_app_gradient.xml`).
    - Formes de cartes arrondies (`card_panel.xml`).
- **Gestion du Bouton Retour** : Utilisation de `OnBackPressedDispatcher` (AndroidX) pour fermer le menu latéral avant de quitter l'application.

## 🛠 Technologies utilisées

- **Langage** : Java
- **UI Framework** : Android XML / Material Components
- **Composants clés** :
    - `DrawerLayout` & `NavigationView`
    - `Toolbar` (ActionBar alternative)
    - `Fragment` (Home, Stats, ListFragment)
    - `OnBackPressedCallback` (pour la navigation moderne)

## 📁 Structure du projet

- `java/com.example...` : Contient la `MainActivity` et les classes des fragments.
- `res/layout` : Définitions XML des interfaces (activité, barres, fragments).
- `res/menu` : Configuration du menu du Navigation Drawer.
- `res/drawable` : Ressources graphiques et formes personnalisées.
- `res/values` : Couleurs, styles et chaînes de caractères.

## DEMO


https://github.com/user-attachments/assets/b4b49608-fa09-4f3e-8f54-4bc8569dc4ac


---

*Développé dans le cadre du cours de développement mobile.*
