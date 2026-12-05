package app;

public class App {

    public static void main(String[] args) {
        PasswordGenerator generator = new PasswordGenerator();

        int[] lengthsToTest = {1, 4, 8, 12, 20};

        for (int length : lengthsToTest) {
            String password = generator.generatePassword(length);
            boolean isValidLength = password.length() == length;

            System.out.printf(
                    "Довжина: %2d | Очікувана: %2d | Коректна: %-5s | Пароль: %s%n",
                    password.length(),
                    length,
                    isValidLength,
                    password
            );
        }
    }
}