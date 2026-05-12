# LAB 18 — ViewModel & LiveData en Android (Java)

## Objectif du TP

Ce TP a pour objectif de comprendre le fonctionnement du cycle de vie des Activities Android et de découvrir l’architecture moderne recommandée par Google avec :

* ViewModel
* LiveData
* MVVM (Model View ViewModel)
* LifecycleOwner
* Observer
* MutableLiveData

Le TP montre également la différence entre :

1. Une application Android classique utilisant uniquement des variables normales.
2. Une application Android moderne utilisant ViewModel + LiveData.

---

# Technologies utilisées

* Android Studio
* Java
* Android Jetpack
* ViewModel
* LiveData
* API 24+
* Gradle Kotlin DSL

---

# Nom du projet

`ViewModelLiveDataDemoEnrichi`

---

# Structure du projet

```text
ViewModelLiveDataDemoEnrichi/
│
├── java/com/example/viewmodellivedatademoenrichi/
│   ├── MainActivity.java
│   └── CounterViewModel.java
│
├── res/layout/
│   └── activity_main.xml
│
├── res/values/
│   ├── strings.xml
│   ├── colors.xml
│   └── themes.xml
│
└── AndroidManifest.xml
```

---

# Partie 1 — Version classique (sans ViewModel)

## Principe

Dans cette version, le compteur est stocké dans une simple variable :

```java
private int count = 0;
```

Lors d’une rotation de l’écran :

* Android détruit l’Activity.
* Une nouvelle Activity est recréée.
* Toutes les variables sont réinitialisées.

Résultat :
Le compteur revient à 0.

---

# Fonctionnement

L’utilisateur peut :

* incrémenter le compteur,
* décrémenter le compteur,
* réinitialiser le compteur.

Mais après une rotation :

❌ les données sont perdues.

---

---

# Vidéo démonstration — Cas 1

https://github.com/user-attachments/assets/0b6755bb-20b9-487d-b05b-1cdc6acd0497

---

# Limites de l’ancienne méthode

La méthode classique présente plusieurs problèmes :

* perte des données,
* gestion manuelle du cycle de vie,
* code difficile à maintenir,
* risque de crash,
* mauvaise séparation entre UI et logique.

---

# Partie 2 — Version moderne avec ViewModel + LiveData

## Principe

Dans cette version :

* les données sont stockées dans un ViewModel,
* le compteur est observé avec LiveData,
* l’UI se met à jour automatiquement.

Le ViewModel survit aux rotations d’écran grâce au ViewModelStore.

---

# CounterViewModel

Le ViewModel contient :

* MutableLiveData<Integer>
* increment()
* decrement()
* reset()
* incrementFromBackground()

---

# Fonctionnement de LiveData

LiveData est lifecycle-aware.

Cela signifie que :

* l’UI est mise à jour uniquement quand l’Activity est active,
* les observers sont supprimés automatiquement,
* aucun memory leak.

---

# Fonctionnement MVVM

## Model

Contient les données.

## View

Affiche les données.

## ViewModel

Contient la logique métier.

---

# Vidéo démonstration — Cas 2


https://github.com/user-attachments/assets/821057da-bc48-41d7-8b3b-6b6d0cfd68a0


---

# Tableau comparatif

| Critère                  | Sans ViewModel | Avec ViewModel |
| ------------------------ | -------------- | -------------- |
| Rotation écran           | ❌ Non          | ✅ Oui          |
| Mise à jour automatique  | ❌ Non          | ✅ Oui          |
| Lifecycle-aware          | ❌ Non          | ✅ Oui          |
| Architecture MVVM        | ❌ Non          | ✅ Oui          |
| Séparation logique/UI    | ❌ Non          | ✅ Oui          |
| Gestion threads          | ❌ Risquée      | ✅ Sécurisée    |
| Support objets complexes | ❌ Limité       | ✅ Oui          |

---

# Conclusion

Ce TP a permis de comprendre l’importance de l’architecture Android moderne.

Avant Jetpack :

* perte fréquente des données,
* gestion complexe du cycle de vie,
* architecture difficile à maintenir.

Avec ViewModel + LiveData :

* les données survivent aux rotations,
* l’UI est automatiquement synchronisée,
* l’application respecte le cycle de vie Android,
* le code est plus propre et maintenable.

Cette architecture est utilisée dans les applications professionnelles modernes comme :

* Spotify
* Netflix
* Google Apps
* applications bancaires
* applications e-commerce

---

# Auteur

ASSEKNOUR SANA

ENSA Marrakech — Génie Cyberdéfense et Systèmes de Télécommunications 
