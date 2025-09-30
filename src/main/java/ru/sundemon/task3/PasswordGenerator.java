package ru.sundemon.task3;

import java.security.SecureRandom;
import java.util.Scanner;

public class PasswordGenerator {

    private static final String LOWERCASE = "abcdefghijklmnopqrstuvwxyz";
    private static final String UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String DIGITS = "0123456789";
    private static final String SPECIALS = "!@#$%^&*()-_=+[]{}|;:,.<>?";

    private static final String ALL_CHARS = LOWERCASE + UPPERCASE + DIGITS + SPECIALS;
    private static final SecureRandom random = new SecureRandom();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Генератор безопасных паролей ===");
        int length;

        // Ввод длины пароля
        while (true) {
            System.out.print("Введите длину пароля (от 8 до 12): ");
            String input = scanner.nextLine().trim();
            try {
                length = Integer.parseInt(input);
                if (length < 8 || length > 12) {
                    System.out.println("Длина должна быть от 8 до 12 символов.");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Введите корректное число.");
            }
        }

        String password = generatePassword(length);
        System.out.println("Сгенерированный пароль: " + password);
    }

    private static String generatePassword(int length) {
        char[] password = new char[length];

        // Гарантируем хотя бы один символ каждого типа
        password[0] = LOWERCASE.charAt(random.nextInt(LOWERCASE.length()));
        password[1] = UPPERCASE.charAt(random.nextInt(UPPERCASE.length()));
        password[2] = DIGITS.charAt(random.nextInt(DIGITS.length()));
        password[3] = SPECIALS.charAt(random.nextInt(SPECIALS.length()));

        // Остальные символы случайно из всех типов
        for (int i = 4; i < length; i++) {
            password[i] = ALL_CHARS.charAt(random.nextInt(ALL_CHARS.length()));
        }

        // Перемешиваем массив, чтобы первые 4 символа не были всегда в одном порядке
        for (int i = 0; i < password.length; i++) {
            int swapIndex = random.nextInt(password.length);
            char temp = password[i];
            password[i] = password[swapIndex];
            password[swapIndex] = temp;
        }

        return new String(password);
    }
}
