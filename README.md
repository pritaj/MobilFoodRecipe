## MobilFoodRecipe

> Android alkalmazás receptek böngészéséhez, kereséshez és kedvencek kezeléséhez

---

## Az alkalmazásról

A **RecipeBox** egy modern Android alkalmazás, amellyel több száz recept között lehet böngészni, keresni, és a kedvenceket offline is elérhetővé tenni. Az alkalmazás a TheMealDB nyilvános REST API-t használja az adatok lekéréséhez, és lokális Room adatbázisban tárolja a felhasználó által kedvencnek jelölt recepteket.

---

## Funkciók

- **Receptek böngészése** – kategóriánként listázva
- **Részletes nézet** – hozzávalók, elkészítési lépések, étel képe
- **Kedvencek** – receptek mentése offline Room adatbázisba
- **Keresés** – recept neve alapján, azonnali eredményekkel
- **Képbetöltés** – Glide könyvtárral, gyors és optimalizált

---

## Technológiák

| Technológia          | Felhasználás                  |
| -------------------- | ----------------------------- |
| Java                 | Fejlesztési nyelv             |
| Android Studio       | Fejlesztőkörnyezet            |
| Retrofit 2           | REST API hívások              |
| Glide                | Képek betöltése URL-ből       |
| Room                 | Lokális adatbázis (kedvencek) |
| RecyclerView         | Listás megjelenítés           |
| ConstraintLayout     | Felületek kialakítása         |
| Navigation Component | Fragment navigáció            |
| ViewModel + LiveData | MVVM architektúra             |

---

## API

Az alkalmazás a **[TheMealDB API](https://www.themealdb.com/api.php)** következő végpontjait használja:

| Végpont                    | Leírás                      |
| -------------------------- | --------------------------- |
| `/categories.php`          | Kategóriák listája          |
| `/filter.php?c={category}` | Receptek kategória szerint  |
| `/search.php?s={name}`     | Keresés recept neve alapján |
| `/lookup.php?i={id}`       | Recept részletes adatai     |

> Az API ingyenes és nem igényel regisztrációt.

---

## Képernyők

### Főoldal

Receptkategóriák kártyás listában (RecyclerView + GridLayoutManager). Egy kategóriára kattintva megjelennek az abba tartozó receptek.

### Keresés

A felhasználó receptre kereshet cím alapján. Az eredmények valós időben frissülnek, és RecyclerView-ban jelennek meg.

### Kedvencek

A lokálisan elmentett receptek listája. Room adatbázisból töltődik be, internet-kapcsolat nélkül is elérhető.

### Részletes nézet

Egy kiválasztott recept teljes adatlapja: kép (Glide), hozzávalók, elkészítési lépések, és egy gomb a kedvencekhez adáshoz/eltávolításhoz.

---

### Követelmények teljesítése

- Egyetlen Activity, több Fragment
- ConstraintLayout alapú felületek
- RecyclerView listás megjelenítés
- Bottom Navigation navigáció
- REST API – Retrofit csomag
- Képek betöltése – Glide csomag
- Lokális adatbázis – Room (Architecture Components)
- Keresési és szűrési funkció
- readme.md az alkalmazás céljával és funkcióival
