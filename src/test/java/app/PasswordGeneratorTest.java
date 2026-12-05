package test.java.app; // замініть на ваш пакет, якщо він інший

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PasswordGeneratorTest {

    private PasswordGenerator generator;

    @BeforeEach
    void setUp() {
        generator = new PasswordGenerator();
    }

    @Test
    void shouldMatchRequestedLength() {
        for (int length : new int[]{1, 4, 12, 32}) {
            String password = generator.generatePassword(length);
            assertEquals(length, password.length(),
                    "Довжина пароля має дорівнювати " + length);
        }
    }

    @Test
    void shouldGenerateDifferentPasswordsOnSubsequentCalls() {
        String p1 = generator.generatePassword(16);
        String p2 = generator.generatePassword(16);
        assertNotEquals(p1, p2, "Послідовні паролі не повинні співпадати");
    }

    @Test
    void shouldContainAllCharacterCategoriesWhenLengthAtLeastFour() {
        String password = generator.generatePassword(16);

        boolean hasLower = password.chars().anyMatch(c -> "abcdefghijklmnopqrstuvwxyz".indexOf(c) >= 0);
        boolean hasUpper = password.chars().anyMatch(c -> "ABCDEFGHIJKLMNOPQRSTUVWXYZ".indexOf(c) >= 0);
        boolean hasDigit = password.chars().anyMatch(c -> "0123456789".indexOf(c) >= 0);
        boolean hasSpecial = password.chars().anyMatch(c -> "!@#$%&*()_+-=[]?".indexOf(c) >= 0);

        assertTrue(hasLower, "Має містити малу літеру");
        assertTrue(hasUpper, "Має містити велику літеру");
        assertTrue(hasDigit, "Має містити цифру");
        assertTrue(hasSpecial, "Має містити спецсимвол");
    }

    @Test
    void shouldThrowIllegalArgumentExceptionForNonPositiveLength() {
        assertThrows(IllegalArgumentException.class, () -> generator.generatePassword(0));
        assertThrows(IllegalArgumentException.class, () -> generator.generatePassword(-5));
    }
}