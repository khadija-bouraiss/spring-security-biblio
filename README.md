# 📚 Bibliothèque Centrale - Spring Security 🛡️

Ce projet implémente un système d'authentification et d'autorisation complet pour une bibliothèque universitaire à la **FSTG de Marrakech**.

## 🚀 Fonctionnalités Techniques
* 🛠️ **Authentification Custom** : Formulaire de connexion personnalisé avec Thymeleaf.
* 🔐 **Sécurité des données** : Cryptage des mots de passe via `BCryptPasswordEncoder`.
* 🚫 **Protection des routes** : Gestion des accès par rôles (`ADMIN` et `USER`).

---

## 📸 Démonstration du système
<img width="1749" height="474" alt="Screenshot 2026-03-29 182213" src="https://github.com/user-attachments/assets/3d26784b-b3ad-44f1-8fac-cb9f8c989f4d" />

<img width="1687" height="519" alt="Screenshot 2026-03-29 182225" src="https://github.com/user-attachments/assets/ec58640d-c134-437b-9f8b-a05ef3ac8c41" />

### 🔑 Authentification
Les utilisateurs doivent s'authentifier pour accéder aux services.
<img width="1919" height="931" alt="Screenshot 2026-03-29 182240" src="https://github.com/user-attachments/assets/79b6b64c-1293-4fb5-ac2a-5c6203e05903" />


### 📊 Contrôle d'Accès 
Le système vérifie dynamiquement les privilèges de chaque utilisateur :


1. **Accès Administrateur** : Le responsable peut gérer la logistique.
<img width="783" height="540" alt="Screenshot 2026-03-29 182305" src="https://github.com/user-attachments/assets/d834262a-8508-40ed-be54-bad7bf0d01fb" />

<img width="1333" height="671" alt="Screenshot 2026-03-29 182316" src="https://github.com/user-attachments/assets/ce975195-c9db-44da-827a-f75c3c82c55d" />

<img width="1355" height="722" alt="Screenshot 2026-03-29 182325" src="https://github.com/user-attachments/assets/ff0b7100-8271-4083-b319-3dfaef4e55cf" />

<img width="1468" height="544" alt="Screenshot 2026-03-29 182342" src="https://github.com/user-attachments/assets/91dc3373-d888-469e-bbfc-12cfedebd56b" />




2. **Accès Interdit (Statut 403)** : Preuve que l'étudiant est bloqué s'il tente d'accéder à la gestion admin.

<img width="1259" height="811" alt="Screenshot 2026-03-29 182407" src="https://github.com/user-attachments/assets/488cd3f5-b18d-4b2d-816b-4a6ab9a04209" />

<img width="1378" height="604" alt="Screenshot 2026-03-29 182419" src="https://github.com/user-attachments/assets/9a791105-14cc-44f8-8abc-8108ca6b9251" />

<img width="1385" height="580" alt="Screenshot 2026-03-29 182428" src="https://github.com/user-attachments/assets/4be899d9-87e5-4802-ba35-6c35a72e9ca2" />

<img width="1555" height="442" alt="Screenshot 2026-03-29 182438" src="https://github.com/user-attachments/assets/b2b37d43-05f7-463c-a92a-0e296d2f24b1" />

---

## 🛠️ Stack Technique
* **Framework** : Spring Boot 3.5.x
* **Sécurité** : Spring Security
* **Design** : CSS aux couleurs institutionnelles (#346739, #F2EDC2)
* **Moteur** : Thymeleaf & Java 21

## 👤 Identifiants de test
| Utilisateur | Identifiant | Mot de passe |
| :--- | :--- | :--- |
| Administrateur | `responsable` | `admin2026` |
| Étudiant | `etudiant` | `pass123` |

---
*Projet réalisé par une étudiante en L3 SIR - 2026*
