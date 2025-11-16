import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class TempConvProgram_refactoredTest {

    @Test
    public void testConvertCelsiusToFahrenheit() {
        // 0°C → 32°F
        assertEquals(32.0,
                TempConvProgram_refactored.convertCelsiusToFahrenheit(0),
                0.01);

        // 100°C → 212°F
        assertEquals(212.0,
                TempConvProgram_refactored.convertCelsiusToFahrenheit(100),
                0.01);
    }

    @Test
    public void testConvertFahrenheitToCelsius() {
        // 32°F → 0°C
        assertEquals(0.0,
                TempConvProgram_refactored.convertFahrenheitToCelsius(32),
                0.01);

        // 212°F → 100°C
        assertEquals(100.0,
                TempConvProgram_refactored.convertFahrenheitToCelsius(212),
                0.01);
    }

    @Test
    public void testConvertCelsiusToKelvin() {
        // 0°C → 273.15 K
        assertEquals(273.15,
                TempConvProgram_refactored.convertCelsiusToKelvin(0),
                0.01);

        // -273.15°C → 0 K
        assertEquals(0.0,
                TempConvProgram_refactored.convertCelsiusToKelvin(-273.15),
                0.01);
    }
}
