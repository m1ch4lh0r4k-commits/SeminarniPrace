package cz.vse.zachrana;

import cz.vse.zachrana.model.GameState;

/**
 * Vstupní bod textové adventury Záchrana z neznámé soustavy.
 * V této kostře projektu vypíše úvodní stav; v další fázi jej Člen 2 propojí s {@code GameEngine}.
 */
public class Main {

    /**
     * Spustí aplikaci v konzoli.
     *
     * @param args argumenty příkazové řádky (nevyužité)
     */
    public static void main(String[] args) {
        GameState state = new GameState();
        System.out.println("=== ZÁCHRANÁŘSKÁ MISE: Záchrana z neznámé soustavy ===");
        System.out.println("Výchozí lokalita: " + state.getCurrentLocationId());
        System.out.println("Palivo: " + state.getFuel() + " jednotky | Stav hry: " + state.getStatus());
        System.out.println("Kostra projektu (Fáze 0) je připravena pro napojení herního enginu.");
    }
}
