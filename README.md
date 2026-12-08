# Záchrana z neznámé soustavy

Textová adventura v jazyce Java vytvořená podle herního návrhu (GDD) **Záchrana z neznámé soustavy**. Hráč jako pilot poškozené průzkumné lodě prozkoumává pět planet neznámé soustavy, sbírá klíčové součástky superpohonu, hospodaří s palivem a snaží se opravit loď a uniknout.

## Požadavky a spuštění (Maven)

- **Java**: JDK 21+ (projekt je konfigurován s `<maven.compiler.release>21</maven.compiler.release>`)
- **Build nástroj**: Maven 3.9+

```bash
# Spuštění unit testů (JUnit 5)
mvn test

# Kompilace a spuštění hry
mvn compile exec:java
```

## Struktura balíčků (`cz.vse.zachrana`)

- `model/` – doménový model a běhový stav (`GameEntity`, `ItemType`, `GameStatus`, `GameState`, dále rozšíří Člen 1)
- `command/` – rozhraní `Command` a implementace textových příkazů hráče
- `puzzle/` – rozhraní `PlanetPuzzle` a logika hádanek a rizik na jednotlivých planetách
- `io/` – rozhraní `GameStorage`, načítání herních dat z JSON a delta ukládání/načítání hry
- `engine/` – `TextNormalizer`, parser příkazů a hlavní herní smyčka (`GameEngine`)
- `src/main/resources/data/` – vstupní datové soubory JSON (lokality, předměty, NPC, dialogy, úkoly)

## Týmové rozdělení a Git workflow (4 členové)

Ze společného základu na větvi `main` si každý člen týmu založí vlastní feature větev, průběžně commituje po menších logických celcích a po dokončení sloučí změny přes Pull Request:

| Člen | Větev | Odpovědnost | Testy |
| :--- | :--- | :--- | :--- |
| **Člen 1** | `feature/domain-model` | Třídy v `model/` (`Location`, `Item`, `Npc`, `Quest`, `Player`, `Inventory`, rozšíření `GameState`) + datové JSON soubory v `resources/data/` | `InventoryTest`, `PlayerTest` |
| **Člen 2** | `feature/engine-commands` | `GameEngine`, `CommandParser`, `Main` + příkazy v `command/` (`jdi`, `let`, `ponor`, `vyplav`, `prohledni`, `vezmi`, `poloz`, `pouzij`, `inventar`, `mluv`, `ukoly`, `stav`, `mapa`, `oprav`, `odlet`, `napoveda`, `konec`) | `CommandParserTest`, `FlightAndFuelTest` |
| **Člen 3** | `feature/planet-puzzles` | Implementace `PlanetPuzzle` pro všech 5 planet (**Atlantlis**, **Amazon**, **Pyros**, **Cryonis**, **Brrakis**) + vyhodnocení podmínek výhry a smrti | `PlanetPuzzlesTest` |
| **Člen 4** | `feature/persistence-io` | `WorldLoader` (načítání JSON z `resources`), `JsonSaveManager` implementující `GameStorage` (delta save/load) + příkazy `uloz` a `nacti` | `WorldLoaderTest`, `SaveLoadTest`, `FullPlaythroughTest` |

### Doporučený postup v Gitu

```bash
git checkout main
git pull
git checkout -b feature/<nazev-vetve>

# průběžná práce a menší commity
git add <soubory>
git commit -m "Stručný popis změny"
git push -u origin feature/<nazev-vetve>
```
