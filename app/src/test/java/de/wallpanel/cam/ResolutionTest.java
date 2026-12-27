package de.wallpanel.cam;

import org.junit.Test;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertEquals;

public class ResolutionTest {
    @Test
    public void knownResolutionsAreKept() {
        for (int[] option : Prefs.RESOLUTIONS) {
            assertArrayEquals(option, Prefs.resolution(option[0], option[1]));
        }
    }

    @Test
    public void unknownResolutionFallsBackToDefault() {
        assertArrayEquals(new int[] {528, 648}, Prefs.resolution(0, 0));
        assertArrayEquals(new int[] {528, 648}, Prefs.resolution(1920, 1080));
        assertArrayEquals(new int[] {528, 648}, Prefs.resolution(1056, 1056));
    }

    @Test
    public void configNormalizesResolutionAndFps() {
        Prefs.Config valid = new Prefs.Config("broker", 1883, "u", "p", 10, 704, 864);
        assertEquals(10, valid.fps);
        assertEquals(704, valid.width);
        assertEquals(864, valid.height);

        Prefs.Config invalid = new Prefs.Config("broker", 1883, "u", "p", 12, 100, 100);
        assertEquals(20, invalid.fps);
        assertEquals(Prefs.DEFAULT_WIDTH, invalid.width);
        assertEquals(Prefs.DEFAULT_HEIGHT, invalid.height);
    }
}
