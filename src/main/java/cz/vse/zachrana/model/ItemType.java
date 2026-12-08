package cz.vse.zachrana.model;

/**
 * Kategorie herních předmětů podle jejich role a způsobu použití ve hře.
 */
public enum ItemType {
    /** Součástka nezbytná pro opravu superpohonu / hyperpohonu. */
    DRIVE_PART,
    /** Palivo umožňující meziplanetární lety a závěrečný únik. */
    FUEL,
    /** Ochranné vybavení (např. Termoizolační plášť). */
    PROTECTION,
    /** Léčivý přípravek použitelný při diagnóze a léčbě kmene na planetě Amazon. */
    MEDICINE,
    /** Doplňkový nástroj pro opravu vybavení nebo pohonu. */
    REPAIR_KIT,
    /** Ostatní předměty bez specifické kategorie. */
    MISC
}
