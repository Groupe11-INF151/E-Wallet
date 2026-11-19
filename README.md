
## Description

Application de portefeuille numérique qui permet de gérer des soldes en plusieurs
devises (XAF, USD, EUR, NGN), de faire des transferts et des paiements, avec
conversion de devises, frais, taxe et reçus. C'est une simulation académique :
aucun vrai argent n'est utilisé.



## Les 6 modules

| Module | Rôle |
|---|---|
| M1 Utilisateurs et authentification | Inscription, connexion, sessions, profil |
| M2 Portefeuilles et soldes | Soldes par devise, dépôts, retraits |
| M3 Taux de change et conversion | Table des taux, conversion |
| M4 Transactions et calculs financiers | Transferts, paiements, frais, taxe, commission |
| M5 Reçus, historique et rapports | Reçus, historique, rapports journaliers et mensuels |
| M6 Administration et support | Gestion des clients, paramètres, assistance |

## Technologies

Java, tests unitaires, Git et GitHub.

## Document de référence

Le cahier des charges complet (exigences, cas d'utilisation, architecture,
planning) est fourni séparément en français et en anglais.

## Comment travailler (règles du groupe)

1. Chacun travaille sur **sa propre branche**, jamais directement sur `main`.
2. Chaque fichier Java porte le même nom que sa classe, avec une majuscule à
   chaque mot (exemple : `TransferService.java`).
3. Avant de commencer : mettre sa branche à jour avec `git pull origin main`.
4. Faire les commits avec **son propre compte GitHub**.
5. Envoyer son travail par une pull request vers `main`.

## Cloner le projet

```
git clone https://github.com/Groupe11-INF151/E-Wallet.git
```
