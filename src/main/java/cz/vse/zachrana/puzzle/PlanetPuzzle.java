package cz.vse.zachrana.puzzle;

import cz.vse.zachrana.model.GameState;

/**
 * Kontrakt pro speciální hádanky, překážky a rizikové situace na jednotlivých planetách.
 * Každá z pěti planet (Atlantlis, Amazon, Pyros, Cryonis, Brrakis) má vlastní implementaci
 * zajišťující polymorfní vyhodnocení akcí hráče (implementuje Člen 3).
 */
public interface PlanetPuzzle {

    /**
     * Vrátí identifikátor planety, ke které hádanka náleží.
     *
     * @return identifikátor planety
     */
    String getPlanetId();

    /**
     * Ověří, zda již byla hlavní překážka na planetě vyřešena.
     *
     * @param state aktuální stav hry
     * @return {@code true}, pokud je hádanka vyřešena
     */
    boolean isSolved(GameState state);

    /**
     * Poskytne hráči nápovědu odpovídající aktuálnímu postupu na dané planetě.
     *
     * @param state aktuální stav hry
     * @return text nápovědy
     */
    String getHint(GameState state);

    /**
     * Zpracuje herní akci specifickou pro danou planetu (např. ponor, zadání kódu, stisk desek, aplikaci léku).
     *
     * @param action název akce (normalizovaný)
     * @param target cílový objekt nebo parametr akce
     * @param state  aktuální stav hry
     * @return textová reakce hry na provedenou akci
     */
    String handleAction(String action, String target, GameState state);
}
