package dk.tinker.digstapi;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class DigstApiTest {

    @Test
    void versionDoesNotThrow() {
        assertDoesNotThrow(DigstApi::version);
    }
}
