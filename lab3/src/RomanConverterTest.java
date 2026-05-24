import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

class RomanConverterTest {

    private RomanConverter converter;
    @BeforeEach
    void setUp() {
        converter = new RomanConverter();
    }

    @Test
    @DisplayName("Should convert single roman numerals to their integer values")
    void shouldConvertSingleSymbols() {
        assertEquals(1, converter.romanToInt("I"));
        assertEquals(5, converter.romanToInt("V"));
        assertEquals(10, converter.romanToInt("X"));
        assertEquals(50, converter.romanToInt("L"));
    }

    @Test
    @DisplayName("Should convert simple additive combinations like XVI (16)")
    void shouldConvertSimpleAddition() {
        assertEquals(3, converter.romanToInt("III"));
        assertEquals(15, converter.romanToInt("XV"));
        assertEquals(700, converter.romanToInt("DCC"));
    }

    @Test
    @DisplayName("Should handle subtraction cases like IV (4) or XC (90)")
    void shouldConvertSubtractionLogic() {
        assertEquals(4, converter.romanToInt("IV"));
        assertEquals(9, converter.romanToInt("IX"));
        assertEquals(40, converter.romanToInt("XL"));
        assertEquals(90, converter.romanToInt("XC"));
    }

    @Test
    @DisplayName("Should convert complex numbers like MCMXCIV (1994)")
    void shouldConvertComplexNumber() {
        // 1000 + (1000-100) + (100-10) + (5-1) = 1994
        assertEquals(1994, converter.romanToInt("MCMXCIV"));
        assertEquals(2026, converter.romanToInt("MMXXVI"));
    }

    @Test
    @DisplayName("Should convert the maximum standard roman numeral 3999")
    void shouldConvertMaxStandardNumber() {
        assertEquals(3999, converter.romanToInt("MMMCMXCIX"));
    }

    @Test
    @DisplayName("Should throw IllegalArgumentException when input is null")
    void shouldThrowExceptionWhenInputIsNull() {
        assertThrows(IllegalArgumentException.class, () -> {
            converter.romanToInt(null);
        });
    }

    @Test
    @DisplayName("Should throw IllegalArgumentException when input is empty")
    void shouldThrowExceptionWhenInputIsEmpty() {
        assertThrows(IllegalArgumentException.class, () -> {
            converter.romanToInt("");
        });
    }

    @Test
    @DisplayName("Should throw IllegalArgumentException for invalid characters")
    void shouldThrowExceptionForInvalidCharacters() {
        assertThrows(IllegalArgumentException.class, () -> {
            converter.romanToInt("X1V");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            converter.romanToInt("ABC");
        });
    }

    @Test
    @DisplayName("Should throw IllegalArgumentException when a symbol repeats more than 3 times")
    void shouldThrowExceptionForInvalidRepetition() {
        assertThrows(IllegalArgumentException.class, () -> {
            converter.romanToInt("IIII");
        });
    }

    @Test
    @DisplayName("Should throw IllegalArgumentException for incorrect roman logic like 'IL'")
    void shouldThrowExceptionForInvalidCombinations() {
        assertThrows(IllegalArgumentException.class, () -> {
            converter.romanToInt("IL"); // I can only be subtracted from V and X
        });
    }
}