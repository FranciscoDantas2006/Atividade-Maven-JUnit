package Exemplo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CompareSubstringsTest {

    @Test
    void testSubstrings() {
        String result = CompareSubstrings.getSmallestAndLargest("welcometojava", 3);
        assertEquals("ava\nwel", result);
    }
}