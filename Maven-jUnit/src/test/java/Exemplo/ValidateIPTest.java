package Exemplo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ValidateIPTest {

    @Test
    void testValidIP() {
        assertTrue(ValidateIP.validate("192.168.0.1"));
    }

    @Test
    void testInvalidIP() {
        assertFalse(ValidateIP.validate("999.999.999.999"));
    }
}