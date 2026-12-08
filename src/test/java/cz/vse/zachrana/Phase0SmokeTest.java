package cz.vse.zachrana;

import cz.vse.zachrana.engine.TextNormalizer;
import cz.vse.zachrana.model.GameState;
import cz.vse.zachrana.model.GameStatus;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Základní kouřové testy (smoke tests) ověřující společnou kostru projektu z Fáze 0.
 */
class Phase0SmokeTest {

    @Test
    void textNormalizerRemovesDiacriticsTrimsAndCollapsesWhitespace() {
        assertEquals("prohledni prid", TextNormalizer.normalize("Prohlédni Příď"));
        assertEquals("lodni mustek", TextNormalizer.normalize("  Lodní   Můstek "));
        assertEquals("", TextNormalizer.normalize(null));
    }

    @Test
    void gameStateInitializesDefaultsAndTracksChanges() {
        GameState state = new GameState();

        assertEquals(GameState.START_LOCATION_ID, state.getCurrentLocationId());
        assertEquals(GameState.INITIAL_FUEL, state.getFuel());
        assertEquals(3, state.getFuel());
        assertEquals(GameStatus.RUNNING, state.getStatus());
        assertFalse(state.isHasSandwalk());
        assertFalse(state.isDriveRepaired());

        state.consumeFuel(1);
        assertEquals(2, state.getFuel());
        state.addFuel(2);
        assertEquals(4, state.getFuel());
        assertThrows(IllegalStateException.class, () -> state.consumeFuel(10));

        state.addFlag("pyros_drone_diverted");
        assertTrue(state.hasFlag("pyros_drone_diverted"));
        state.removeFlag("pyros_drone_diverted");
        assertFalse(state.hasFlag("pyros_drone_diverted"));

        state.markItemCollected("kvantovy_kondenzator");
        assertTrue(state.isItemCollected("kvantovy_kondenzator"));
        state.markItemConsumed("lek_spravny");
        assertTrue(state.isItemConsumed("lek_spravny"));
    }
}
