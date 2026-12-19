
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AdditionTest {

    @Test
    public void testPositiveNumbers() {
        assertEquals(5, Addition.add(2, 3));
    }

    @Test
    public void testDifferentNumbers() {
        assertEquals(12, Addition.add(4, 8));
    }

    @Test
    public void testNegativeNumbers() {
        assertEquals(-9, Addition.add(-3, -6));
    }
}
