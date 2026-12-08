package cz.vse.zachrana.command;

import cz.vse.zachrana.model.GameState;
import java.util.List;

/**
 * Rozhraní pro textové příkazy hráče (návrhový vzor Command).
 * Implementuje Člen 2 (herní příkazy) a Člen 4 (příkazy {@code uloz} a {@code nacti}).
 */
public interface Command {

    /**
     * Vrátí kanonický název příkazu (bez diakritiky a malými písmeny).
     *
     * @return název příkazu
     */
    String getName();

    /**
     * Vrátí volitelné alternativní názvy (aliasy) příkazu.
     *
     * @return seznam aliasů
     */
    default List<String> getAliases() {
        return List.of();
    }

    /**
     * Vrátí stručný popis příkazu zobrazovaný v nápovědě.
     *
     * @return popis použití příkazu
     */
    String getDescription();

    /**
     * Vykoná příkaz nad předaným stavem hry a vrátí textovou odpověď pro hráče.
     *
     * @param args  argumenty příkazu zadané za jeho názvem
     * @param state aktuální stav hry
     * @return výstupní zpráva pro hráče
     */
    String execute(String[] args, GameState state);
}
