package cz.vse.zachrana.model;

import java.util.Objects;

/**
 * Společný abstraktní předek všech herních entit (lokality, předměty, NPC, úkoly).
 * Zajišťuje jednotné identifikační údaje, název, popis a porovnávání podle {@code id}.
 */
public abstract class GameEntity {

    private final String id;
    private final String name;
    private final String description;

    /**
     * Vytvoří novou herní entitu.
     *
     * @param id          unikátní neprázdný identifikátor entity
     * @param name        zobrazovaný název entity (nesmí být prázdný)
     * @param description popis entity (pokud je {@code null}, nastaví se prázdný řetězec)
     * @throws IllegalArgumentException pokud je {@code id} nebo {@code name} {@code null} či prázdné
     */
    protected GameEntity(String id, String name, String description) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Identifikátor entity (id) nesmí být prázdný.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Název entity (name) nesmí být prázdný.");
        }
        this.id = id;
        this.name = name;
        this.description = description != null ? description : "";
    }

    /**
     * Vrátí unikátní identifikátor entity.
     *
     * @return identifikátor entity
     */
    public String getId() {
        return id;
    }

    /**
     * Vrátí zobrazovaný název entity.
     *
     * @return název entity
     */
    public String getName() {
        return name;
    }

    /**
     * Vrátí textový popis entity.
     *
     * @return popis entity (nikdy {@code null})
     */
    public String getDescription() {
        return description;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        GameEntity that = (GameEntity) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{id='" + id + "', name='" + name + "'}";
    }
}
