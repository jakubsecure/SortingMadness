# SortingMadness
Aplikacja służąca do sortowania zbiorów danych różnymi algorytmami. Ma pomóc użytkownikowi w ocenie, która metoda może się najlepiej sprawdzić w konkretnych przypadkach oraz, oczywiście, w uporządkowaniu danych. Dane liczbowe są sortowane standardowo, natomiast tekstowe - leksykograficznie. Należy zaimplementować co najmniej 6 różnych metod sortowania. Aplikacja będzie dostępna poprzez GUI, a także jako zdalne API, dzięki czemu można zintegrować z istniejącymi narzędziami.

<a href="https://docs.google.com/spreadsheets/d/e/2PACX-1vSGgroDVhmkMiD2cUJbTqPbxFOiqqmapfAT0G7Vh1thQ-CVYWhWyENtSvMRt6HsWg/pub?output=xlsx">Arkusz projektu</a> 


# Formaty danych


## Sortowanie liczb (/numbers-sort)

Wejściowy format danych:

```json
{
  "data": [8, 3, 5, 1],
  "algorithm": "quick/bubble/merge/insertion/selection/heap/bogo/auto",
  "order": "asc/desc",
  "iterations": 100
}
```

Wyjściowy format danych:

```json
{
  "result": [1, 3, 5, 8],
  "algorithm": "quick/bubble/merge/insertion/selection/heap/bogo/auto",
  "time": 0.0005 // [s]
}
```

## Sortowanie obiektów według atrybutu (/objects-sort)

Wejściowy format danych:

```json
{
  "data": [[8, 3, 5], [1, 3, 6]],
  "algorithm": "quick/bubble/merge/insertion/selection/heap/bogo/auto",
  "order": "asc/desc",
  "index": 0,
  "iterations": 100
}
```

## Sortowanie tekstu (/strings-sort)

Napisy są sortowane leksykograficznie według kolejności znaków Unicode (z rozróżnieniem wielkości liter). Endpoint obsługuje wszystkie dostępne algorytmy: `bubble`, `insertion`, `selection`, `merge`, `quick`, `heap`, `bogo`.

Wejściowy format danych:

```json
{
  "data": ["gruszka", "jabłko", "banan"],
  "algorithm": "quick",
  "order": "asc",
  "iterations": 100
}
```

Wyjściowy format danych:

```json
{
  "result": ["banan", "gruszka", "jabłko"],
  "algorithm": "quick",
  "time": 0.0005
}
```

## Sortowanie obiektów tekstowych według atrybutu (/string-objects-sort)

Każdy wiersz reprezentuje obiekt, a `index` wskazuje tekstowy atrybut używany do sortowania leksykograficznego. Dostępne są te same algorytmy i kierunki sortowania co dla pozostałych endpointów.

```json
{
  "data": [["Anna", "Kowalska"], ["Jan", "Nowak"], ["Alicja", "Wiśniewska"]],
  "algorithm": "merge",
  "order": "asc",
  "index": 0
}
```

Odpowiedź zawiera posortowane wiersze w polu `result`, nazwę algorytmu w `algorithm` oraz czas wykonania w sekundach w `time`.

Wyjściowy format danych:

```json
{
  "result": [
    ["Alicja", "Wiśniewska"],
    ["Anna", "Kowalska"],
    ["Jan", "Nowak"]
  ],
  "algorithm": "merge",
  "time": 0.001
}
```

## Dodatkowe informacje

Wejściowy parametr "iterations" jest opcjonalny i określa on maksymalną liczbę wykonanych iteracji algorytmu sortującego.\
Podanie wartości null dla parametru "iterations" defniuje nieograniczoną liczbę kroków.
