# Edzésterv generátor – Android alkalmazás

Jetpack Compose alapú Android alkalmazás Kotlin nyelven.

## A projekt célja
Az alkalmazás célja, hogy a felhasználó a kiválasztott izomcsoportok és az elérhető eszközök alapján gyorsan kapjon egy véletlenszerűen összeállított edzésjavaslatot vagy gyakorlatsort.

## Főbb funkciók
- Izomcsoportok kiválasztása
- Elérhető eszközök kiválasztása
- Véletlenszerű edzésterv generálása
- Magyar és angol nyelv közötti váltás
- Material 3 alapú felhasználói felület
- Gyakorlatkártyák ikonokkal
- Automatikus görgetés a generált eredményhez

## Megnyitás Android Studio-ban
1. Csomagold ki a ZIP fájlt.
2. Nyisd meg az Android Studio programot.
3. Válaszd az **Open** lehetőséget.
4. Tallózd be a `WorkoutGeneratorApp` projektmappát.
5. Várd meg, amíg a **Gradle Sync** lefut.
6. Válassz emulátort vagy csatlakoztatott Android eszközt.
7. Indítsd el az alkalmazást a **Run** gombbal.

## Fontos megjegyzés
Az első megnyitáskor az Android Studio/Gradle internetkapcsolat mellett automatikusan letöltheti a projekt futtatásához szükséges függőségeket.

## Fejlesztői megjegyzés
A gyakorlatok listája itt bővíthető:
- `app/src/main/java/com/example/workoutgenerator/ExerciseRepository.kt`

## Készítők
- Boros Ádám
- Jenei Tibor
- Horváth Péter