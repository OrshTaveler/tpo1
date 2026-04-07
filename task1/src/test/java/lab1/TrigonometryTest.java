package lab1;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import com.lab1.Trigonometry.Trigonometry;

import static org.junit.jupiter.api.Assertions.*;

public class TrigonometryTest {

    @ParameterizedTest(name = "sec({0}) valid")
    @ValueSource(doubles = {
        -1.6, -1.54, -0.0, 0.0, 1.54, 1.6
    })
    void shouldCalculateSec(double param) {
        assertEquals(1.0 / Math.cos(param), Trigonometry.sec(param, 10), 0.01);
    }

    @ParameterizedTest(name = "sec({0}) invalid near pi/2")
    @ValueSource(doubles = {
        (-1)*Math.PI / 2, Math.PI / 2, (Math.PI / 2 + 0.0001), (Math.PI / 2 - 0.0001)
    })
    void shouldThrowForPiHalf(double param) {
        assertThrows(IllegalArgumentException.class,
            () -> Trigonometry.sec(param, 10));
    }

    @ParameterizedTest(name = "sec({0}) special values")
    @ValueSource(doubles = {
        Double.NaN,
        Double.MIN_VALUE,
        Double.MAX_VALUE
    })
    void shouldHandleSpecialValues(double param) {
        assertDoesNotThrow(() ->
            Trigonometry.sec(param, 10)
        );
    }

    @Test
    @DisplayName("Test with different number of terms")
    void testDifferentTerms() {
        double x = 0.5;
        double expected = 1.0 / Math.cos(x);
        
        for (int terms = 10; terms <= 20; terms++) {
            double actual = Trigonometry.sec(x, terms);
            assertTrue(Math.abs(expected - actual) <= 0.1 , 
                "Terms: " + terms + ", error: " + Math.abs(expected - actual));
        }
    }

    @Test
    @DisplayName("Test invalid terms")
    void testInvalidTerms() {
        assertThrows(IllegalArgumentException.class, () -> Trigonometry.sec(0.5, 0));
        assertThrows(IllegalArgumentException.class, () -> Trigonometry.sec(0.5, -5));
    }
}