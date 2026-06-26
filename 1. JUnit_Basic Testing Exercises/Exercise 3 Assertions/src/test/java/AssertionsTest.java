import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AssertionsTest {
    @Test
    void testAssertions() {
        assertEquals(5, 2 + 3);
        assertTrue(10 > 5);
        assertFalse(3 > 8);
        assertNotNull("JUnit");
        assertNull(null);
    }
}
