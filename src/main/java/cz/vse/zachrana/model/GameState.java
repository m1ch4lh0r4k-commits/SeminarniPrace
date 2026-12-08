package cz.vse.zachrana.model;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * Sdílený běhový stav herní relace (pozice hráče, zdroje, stav hádanek a změny předmětů).
 * Slouží jako společný kontrakt mezi herním enginem, příkazy, hádankami planet a ukládáním hry.
 * Člen 1 jej může dále rozšířit o vazby na kompletní doménový model světa.
 */
public class GameState {

    /** Identifikátor výchozí lokality hráče (Lodní můstek). */
    public static final String START_LOCATION_ID = "lodni_mustek";
    /** Počáteční zásoba paliva při zahájení hry. */
    public static final int INITIAL_FUEL = 3;
    /** Maximální zásoba kyslíku při ponoru na planetě Atlantlis. */
    public static final int MAX_OXYGEN = 3;
    /** Počet součástek nutných k opravě pohonu. */
    public static final int REQUIRED_DRIVE_PARTS = 4;

    private String currentLocationId;
    private int fuel;
    private int oxygen;
    private boolean hasSandwalk;
    private boolean driveRepaired;
    private GameStatus status;
    private final Set<String> flags = new HashSet<>();
    private final Set<String> collectedItemIds = new HashSet<>();
    private final Set<String> consumedItemIds = new HashSet<>();

    /**
     * Vytvoří výchozí stav nové hry podle herního návrhu (Lodní můstek, 3 paliva, běžící hra).
     */
    public GameState() {
        this.currentLocationId = START_LOCATION_ID;
        this.fuel = INITIAL_FUEL;
        this.oxygen = MAX_OXYGEN;
        this.hasSandwalk = false;
        this.driveRepaired = false;
        this.status = GameStatus.RUNNING;
    }

    /**
     * Vrátí identifikátor aktuální lokality hráče.
     *
     * @return identifikátor lokality
     */
    public String getCurrentLocationId() {
        return currentLocationId;
    }

    /**
     * Nastaví identifikátor aktuální lokality hráče.
     *
     * @param currentLocationId nový identifikátor lokality (nesmí být {@code null} ani prázdný)
     */
    public void setCurrentLocationId(String currentLocationId) {
        if (currentLocationId == null || currentLocationId.isBlank()) {
            throw new IllegalArgumentException("Identifikátor lokality nesmí být prázdný.");
        }
        this.currentLocationId = currentLocationId;
    }

    /**
     * Vrátí aktuální počet jednotek paliva.
     *
     * @return zásoba paliva
     */
    public int getFuel() {
        return fuel;
    }

    /**
     * Nastaví zásobu paliva (nesmí být záporná).
     *
     * @param fuel nová zásoba paliva
     */
    public void setFuel(int fuel) {
        if (fuel < 0) {
            throw new IllegalArgumentException("Zásoba paliva nesmí být záporná.");
        }
        this.fuel = fuel;
    }

    /**
     * Přidá zadané množství paliva.
     *
     * @param amount kladný počet jednotek paliva k přidání
     */
    public void addFuel(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Nelze přidat záporné množství paliva.");
        }
        this.fuel += amount;
    }

    /**
     * Spotřebuje zadané množství paliva.
     *
     * @param amount počet jednotek paliva ke spotřebování (nezáporné číslo)
     * @throws IllegalStateException pokud hráč nemá dostatek paliva
     */
    public void consumeFuel(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Nelze spotřebovat záporné množství paliva.");
        }
        if (this.fuel < amount) {
            throw new IllegalStateException("Nedostatek paliva: požadováno " + amount + ", dostupné " + this.fuel + ".");
        }
        this.fuel -= amount;
    }

    /**
     * Vrátí aktuální úroveň kyslíku.
     *
     * @return úroveň kyslíku
     */
    public int getOxygen() {
        return oxygen;
    }

    /**
     * Nastaví úroveň kyslíku (nesmí být záporná).
     *
     * @param oxygen nová hodnota kyslíku
     */
    public void setOxygen(int oxygen) {
        if (oxygen < 0) {
            throw new IllegalArgumentException("Hodnota kyslíku nesmí být záporná.");
        }
        this.oxygen = oxygen;
    }

    /**
     * Určuje, zda se hráč naučil písečnou chůzi od Spargara na planetě Brrakis.
     *
     * @return {@code true}, pokud hráč ovládá písečnou chůzi
     */
    public boolean isHasSandwalk() {
        return hasSandwalk;
    }

    /**
     * Nastaví znalost písečné chůze.
     *
     * @param hasSandwalk {@code true}, pokud se hráč písečnou chůzi naučil
     */
    public void setHasSandwalk(boolean hasSandwalk) {
        this.hasSandwalk = hasSandwalk;
    }

    /**
     * Určuje, zda je superpohon lodi již opravený.
     *
     * @return {@code true}, pokud je pohon opraven
     */
    public boolean isDriveRepaired() {
        return driveRepaired;
    }

    /**
     * Nastaví stav opravy superpohonu.
     *
     * @param driveRepaired {@code true}, pokud byl pohon opraven
     */
    public void setDriveRepaired(boolean driveRepaired) {
        this.driveRepaired = driveRepaired;
    }

    /**
     * Vrátí aktuální stav průběhu hry.
     *
     * @return stav hry
     */
    public GameStatus getStatus() {
        return status;
    }

    /**
     * Nastaví aktuální stav průběhu hry.
     *
     * @param status nový stav hry (nesmí být {@code null})
     */
    public void setStatus(GameStatus status) {
        if (status == null) {
            throw new IllegalArgumentException("Stav hry (status) nesmí být null.");
        }
        this.status = status;
    }

    /**
     * Ověří, zda je nastaven daný stavový příznak (např. vyřešený úkol či odemčená cesta).
     *
     * @param flag název příznaku
     * @return {@code true}, pokud je příznak aktivní
     */
    public boolean hasFlag(String flag) {
        return flag != null && flags.contains(flag);
    }

    /**
     * Přidá stavový příznak do množiny aktivních příznaků.
     *
     * @param flag název příznaku (nesmí být {@code null} ani prázdný)
     */
    public void addFlag(String flag) {
        if (flag == null || flag.isBlank()) {
            throw new IllegalArgumentException("Název příznaku nesmí být prázdný.");
        }
        flags.add(flag);
    }

    /**
     * Odebere stavový příznak z množiny aktivních příznaků.
     *
     * @param flag název příznaku
     */
    public void removeFlag(String flag) {
        if (flag != null) {
            flags.remove(flag);
        }
    }

    /**
     * Vrátí nemodifikovatelný pohled na všechny aktivní stavové příznaky.
     *
     * @return nemodifikovatelná množina příznaků
     */
    public Set<String> getFlags() {
        return Collections.unmodifiableSet(flags);
    }

    /**
     * Označí předmět jako sebraný z původní lokality.
     *
     * @param itemId identifikátor předmětu
     */
    public void markItemCollected(String itemId) {
        if (itemId == null || itemId.isBlank()) {
            throw new IllegalArgumentException("Identifikátor předmětu nesmí být prázdný.");
        }
        collectedItemIds.add(itemId);
    }

    /**
     * Ověří, zda již byl předmět sebrán.
     *
     * @param itemId identifikátor předmětu
     * @return {@code true}, pokud byl předmět sebrán
     */
    public boolean isItemCollected(String itemId) {
        return itemId != null && collectedItemIds.contains(itemId);
    }

    /**
     * Vrátí nemodifikovatelnou množinu identifikátorů sebraných předmětů.
     *
     * @return množina ID sebraných předmětů
     */
    public Set<String> getCollectedItemIds() {
        return Collections.unmodifiableSet(collectedItemIds);
    }

    /**
     * Označí předmět jako spotřebovaný.
     *
     * @param itemId identifikátor předmětu
     */
    public void markItemConsumed(String itemId) {
        if (itemId == null || itemId.isBlank()) {
            throw new IllegalArgumentException("Identifikátor předmětu nesmí být prázdný.");
        }
        consumedItemIds.add(itemId);
    }

    /**
     * Ověří, zda již byl předmět spotřebován.
     *
     * @param itemId identifikátor předmětu
     * @return {@code true}, pokud byl předmět spotřebován
     */
    public boolean isItemConsumed(String itemId) {
        return itemId != null && consumedItemIds.contains(itemId);
    }

    /**
     * Vrátí nemodifikovatelnou množinu identifikátorů spotřebovaných předmětů.
     *
     * @return množina ID spotřebovaných předmětů
     */
    public Set<String> getConsumedItemIds() {
        return Collections.unmodifiableSet(consumedItemIds);
    }
}
