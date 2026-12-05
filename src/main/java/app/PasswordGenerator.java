package app;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PasswordGenerator {

    private static final String CHAR_LOWER = "abcdefghijklmnopqrstuvwxyz";
    private static final String CHAR_UPPER = CHAR_LOWER.toUpperCase();
    private static final String NUMBER = "0123456789";
    private static final String OTHER_CHAR = "!@#$%&*()_+-=[]?";

    private static final String ALL_CHARS = CHAR_LOWER + CHAR_UPPER + NUMBER + OTHER_CHAR;
    private static final SecureRandom RANDOM = new SecureRandom();

    /**
     * Генерує випадковий пароль заданої довжини.
     * Якщо довжина >= 4, гарантує наявність хоча б одного символу з кожної категорії.
     */
    public String generatePassword(int length) {
        if (length < 1) {
            throw new IllegalArgumentException("Довжина пароля має бути більше 0");
        }

        List<Character> passwordChars = new ArrayList<>(length);

        if (length >= 4) {
            passwordChars.add(randomChar(CHAR_LOWER));
            passwordChars.add(randomChar(CHAR_UPPER));
            passwordChars.add(randomChar(NUMBER));
            passwordChars.add(randomChar(OTHER_CHAR));
        }

        while (passwordChars.size() < length) {
            passwordChars.add(randomChar(ALL_CHARS));
        }

        Collections.shuffle(passwordChars, RANDOM);

        StringBuilder result = new StringBuilder(length);
        for (char c : passwordChars) {
            result.append(c);
        }
        return result.toString();
    }

    private char randomChar(String pool) {
        return pool.charAt(RANDOM.nextInt(pool.length()));
    }

    public static void main(String[] args) {
        PasswordGenerator generator = new PasswordGenerator();
        System.out.println("Приклад (12 символів): " + generator.generatePassword(12));
    }
}