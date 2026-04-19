# Zestaw Testów Algorytmów: Binary Search & Jump Search

Kompleksowy system testowania algorytmów wyszukiwania w posortowanych tablicach, zawierający rozbudowane testy jednostkowe, edge case'i oraz pomiary wydajności.


## Opis Projektu

Projekt zawiera implementacje dwóch algorytmów wyszukiwania oraz dokładny zestaw testów obejmujący:
- **Główne ścieżki wykonania** - standardowe scenariusze użycia
- **Corner case'i** - sytuacje graniczne i anomalii
- **Testy wydajności** - pomiary czasu na różnych rozmiarach zbiorów
- **Porównanie wydajności** - bezpośrednie zestawienie algorytmów

Wszystkie testy uruchamiają się automatycznie z jednego punktu wejścia (Main.java) i generują szczegółowy raport z wynikami.

---

## Algorytmy

### 1. Binary Search (Wyszukiwanie Dwójkowe)

**Plik:** `algorithms/BinarySearch.java`

**Złożoność:** O(log n)

**Opis:** Algorytm dziel-i-zwyciężaj, który iteracyjnie dzieli przedział poszukiwań na pół.

**Metoda:**
- `search(int[] array, int target)` - wyszukuje element w tablicy
- `searchLeftmost(int[] array, int target)` - wyszukuje lewy (pierwszy) indeks elementu w przypadku duplikatów

**Cechy:**
- Wymaga posortowanej tablicy
- Jedno z najszybszych rozwiązań dla dużych zbiorów
- Obsługuje duplicates
- Walidacja null array

---

### 2. Jump Search (Wyszukiwanie ze Skokami)

**Plik:** `algorithms/JumpSearch.java`

**Złożoność:** O(√n)

**Opis:** Algorytm wyszukiwania, który przeskakuje przez elementy co k elementów (gdzie k = √n), następnie wykonuje wyszukiwanie liniowe w znalezionym bloku.

**Metody:**
- `search(int[] array, int target)` - wyszukuje element w tablicy
- `isSorted(int[] array)` - waliduje czy tablica jest posortowana
- `calculateOptimalJumpSize(int arrayLength)` - oblicza optymalny rozmiar skoku

**Cechy:**
- Wymaga posortowanej tablicy
- Optymalny krok: k = √n
- Lepszy niż wyszukiwanie liniowe, gorszy niż binary search
- Obsługuje walidację posortowania

---

## Testy

### Struktura Testów

Każdy algorytm ma własną klasę testową z **37 testami** w sumie:
- **BinarySearchTest.java** - 18 testów
- **JumpSearchTest.java** - 19 testów

Każdy test zwraca obiekt `TestResult` zawierający:
- `algorithmName` - nazwa algorytmu
- `testName` - nazwa testu
- `passed` - wynik (pass/fail)
- `durationNs` - czas wykonania w nanosekundach
- `errorMessage` - opis błędu (jeśli fail)

---

### Kategorie Testów

#### 1️⃣ Main Execution Paths (Główne Ścieżki)

**Testy podstawowych scenariuszy użycia:**

| Test | Opis | Oczekiwany Wynik |
|------|------|-----------------|
| `testMainPath_ElementAtStart` | Element na начальkraju tablicy | Zwraca indeks 0 |
| `testMainPath_ElementAtMiddle` | Element w środku tablicy | Zwraca prawidłowy indeks |
| `testMainPath_ElementAtEnd` | Element na końcu tablicy | Zwraca prawidłowy indeks |
| `testMainPath_ElementNotFound` | Element nie istnieje w tablicy | Zwraca -1 |
| `testMainPath_SingleElementFound` | Tablica z jednym elementem (znaleziony) | Zwraca indeks 0 |
| `testMainPath_SingleElementNotFound` | Tablica z jednym elementem (nie znaleziony) | Zwraca -1 |
| `testMainPath_EmptyArray` | Pusta tablica | Zwraca -1 |

---

#### 2️⃣ Corner Cases (Przypadki Graniczne)

**Testy anomalii i sytuacji granicznych:**

| Test | Opis | Oczekiwany Wynik |
|------|------|-----------------|
| `testCornerCase_DuplicateElements` | Tablica z kilkoma identycznymi elementami | Zwraca prawidłowy indeks |
| `testCornerCase_DuplicateElementsLeftmost` | Wyszukuje lewy indeks przy duplikatach | Zwraca indeks pierwszego elementu |
| `testCornerCase_AllElementsIdentical` | Wszystkie elementy w tablicy są takie same | Zwraca prawidłowy indeks |
| `testCornerCase_NegativeNumbers` | Tablica z liczbami ujemnymi | Zwraca prawidłowy indeks |
| `testCornerCase_MixedPositiveNegative` | Tablica z liczbami ujemnymi i dodatnimi (m.in. 0) | Zwraca prawidłowy indeks |
| `testCornerCase_LargeNumbers` | Tablica z `Integer.MIN_VALUE` i `Integer.MAX_VALUE` | Zwraca prawidłowy indeks |
| `testCornerCase_NullArray` | Tablica null | Wyrzuca `IllegalArgumentException` |
| `testCornerCase_IsSortedValidation` | Walidacja funkcji sprawdzającej posortowanie | Poprawnie identyfikuje posortowanie |


---

#### 3️⃣ Performance Tests (Testy Wydajności)

**Pomiary czasu wykonania na różnych rozmiarach zbiorów:**

| Test | Rozmiar | Scenariusz | Cel |
|------|---------|-----------|-----|
| `testPerformance_1KElements` | 1,000 elementów | Element na środku | Baseline dla małych zbiorów |
| `testPerformance_10KElements` | 10,000 elementów | Element na końcu (worst case) | Test na średnim zbiorze |
| `testPerformance_100KElements` | 100,000 elementów | Element na środku | Test na dużym zbiorze |
| `testPerformance_ElementNotFoundWorstCase` | 50,000 elementów | Element nie istnieje (najmniejszy) | Najgorszy przypadek |
| `testPerformance_JumpSizeCalculation` | Brak | Obliczenie optymalnego skoku | Walidacja formułы k=√n |

**Pomiary Czasu:**
```
Array Size | BinarySearch | JumpSearch | Różnica
-----------|--------------|-----------|----------
1K         | 0.01 ms      | 0.01 ms   | +0.00 ms
10K        | 0.09 ms      | 0.12 ms   | +0.02 ms
100K       | 0.70 ms      | 1.67 ms   | +0.97 ms

Wnioski:
- Binary Search wyraźnie szybszy na dużych zbiorach (2.4x na 100K)
- Na małych zbiorach praktycznie bez różnicy
- O(log n) vs O(√n) wyraźnie widać dla n>10K
```

---

## Wyniki

### Najnowsze Uruchomienie

**Statystyka:**
- **Całkowitość testów:** 37
- **Sukces:** 37 (100%)
- **Porażka:** 0 (0%)

**Per Algorytm:**

| Algorytm | Total | Passed | Failed | Avg Time |
|----------|-------|--------|--------|----------|
| BinarySearch | 18 | 18 | 0 | 0.07 ms |
| JumpSearch | 19 | 19 | 0 | 0.12 ms |

**Performance Comparison (100K elements):**

| Algorytm | Czas |
|----------|------|
| BinarySearch | 0.70 ms |
| JumpSearch | 1.67 ms |

**Wnioski:**
- ✓ Oba algorytmy działają poprawnie na wszystkich test case'ach
- ✓ Binary Search szybciej scaluje się do O(log n)
- ✓ Jump Search wolniejszy ale wciąż O(√n) - mniej skomplikowany niż binary search

---

## Autor: Tomurek
Projekt testów algorytmów wyszukiwania - przedmiot ASD Sem 4

**Data:** Kwiecień 2026

---
