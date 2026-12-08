package cz.vse.zachrana.model;

/**
 * Aktuální životní cyklus a výsledek herní relace.
 */
public enum GameStatus {
    /** Hra aktivně běží. */
    RUNNING,
    /** Hráč opravil pohon a úspěšně unikl ze soustavy. */
    VICTORY,
    /** Hráč zemřel (např. nedostatek kyslíku, pouštní červi nebo extrémní klima). */
    DEFEAT_DEAD,
    /** Hráči došlo palivo a zůstal navždy uvězněn v soustavě. */
    DEFEAT_STRANDED,
    /** Hráč hru dobrovolně ukončil příkazem {@code konec}. */
    EXITED
}
