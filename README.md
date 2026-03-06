# LAB 2 – Calculateur d’impôts locaux : Saisie, traitement et affichage
Cours : Programmation Mobile : Android avec Java

## Description
Cette application Android permet de calculer le montant total des impôts locaux d'une maison selon plusieurs critères.

L'utilisateur saisit :
- la surface de la maison (en m²)
- le nombre de pièces
- la présence ou non d'une piscine

L'application calcule ensuite automatiquement le montant total des impôts.


---

## Interface utilisateur
L'application contient les éléments suivants :

- **EditText** : saisir la surface de la maison  
- **EditText** : saisir le nombre de pièces  
- **CheckBox** : indiquer si la maison possède une piscine  
- **Button** : lancer le calcul  
- **TextView** : afficher le résultat  

---

## Règles de calcul

Le calcul des impôts se fait selon la formule suivante :

- Taxe surface = `surface × 2`
- Taxe pièces = `nombre de pièces × 50`
- Taxe piscine = `100 DH` si la piscine existe


## Exemple
<img width="1920" height="1080" alt="image" src="https://github.com/user-attachments/assets/b12ac308-c0f1-4168-ac8e-4340177918df" />

---

## Technologies utilisées

- **Android Studio**
- **Java**
- **XML**

---
---

## Auteur
Étudiante : **Hiba Ouirouane**  
ENS Marrakech – Informatique
