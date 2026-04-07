package lab1;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.concurrent.ThreadLocalRandom;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.lab1.Trigonometry.Trigonometry;

public class FuzzingTest {
    @Test
    @DisplayName("Fuzzy testing")
    void fuzzyTesting() {
        for (int i = 0; i < 1000000; i++) {
            double randomValue = ThreadLocalRandom.current().nextDouble(-1.56, 1.56);
            double expected = 1.0 / Math.cos(randomValue);
            double actual = Trigonometry.sec(randomValue, 10);
            assertEquals(expected, actual, 0.1);
        }
    }
}
