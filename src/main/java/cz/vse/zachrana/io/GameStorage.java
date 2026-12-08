package cz.vse.zachrana.io;

import cz.vse.zachrana.model.GameState;
import java.io.IOException;
import java.nio.file.Path;

/**
 * Rozhraní pro ukládání a načítání rozehrané herní relace (implementuje Člen 4).
 * Umožňuje oddělit herní logiku od konkrétního formátu persistence (např. JSON delta save).
 */
public interface GameStorage {

    /**
     * Uloží aktuální stav hry (změny oproti výchozímu světu) do zadaného souboru.
     *
     * @param state    aktuální stav hry k uložení
     * @param filePath cesta k výstupnímu souboru
     * @throws IOException při chybě zápisu na disk nebo serializace
     */
    void save(GameState state, Path filePath) throws IOException;

    /**
     * Načte uložený stav hry ze zadaného souboru a vrátí obnovený {@link GameState}.
     *
     * @param filePath cesta k uloženému souboru
     * @return obnovený stav hry
     * @throws IOException pokud soubor neexistuje, je nečitelný nebo poškozený
     */
    GameState load(Path filePath) throws IOException;
}
