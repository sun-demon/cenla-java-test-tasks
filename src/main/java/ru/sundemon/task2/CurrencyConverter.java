package ru.sundemon.task2;

import java.util.Scanner;

public class CurrencyConverter {

    // Курсы валют относительно рубля (пример)
    private static final double USD_RATE = 82.61;   // 1 USD = 82.61 RUB
    private static final double EUR_RATE = 96.86;   // 1 EUR = 96.86 RUB
    private static final double GBP_RATE = 110.85;  // 1 GBP = 110.85 RUB
    private static final double JPY_RATE = 0.5551;    // 1 JPY = 0.5551 RUB
    private static final double CNY_RATE = 11.55;   // 1 CNY = 11.55 RUB

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Конвертер валют ===");
        System.out.println("Поддерживаются валюты: RUB, USD, EUR, GBP, JPY, CNY");
        System.out.println("Введите сумму и валюту исходной суммы.");

        double amount;
        String currency;

        // Ввод суммы
        while (true) {
            System.out.print("Сумма: ");
            String input = scanner.nextLine().trim();
            try {
                amount = Double.parseDouble(input.replace(',', '.'));
                if (amount < 0) {
                    System.out.println("Сумма не может быть отрицательной.");
                    continue;
                }
                break;
            } catch (NumberFormatException e) {
                System.out.println("Введите корректное число!");
            }
        }

        // Ввод исходной валюты
        while (true) {
            System.out.print("Валюта исходной суммы (RUB, USD, EUR, GBP, JPY, CNY): ");
            currency = scanner.nextLine().trim().toUpperCase();
            if (currency.matches("RUB|USD|EUR|GBP|JPY|CNY")) break;
            System.out.println("Введена неподдерживаемая валюта. Попробуйте снова.");
        }

        convertAndPrint(amount, currency);
    }

    private static void convertAndPrint(double amount, String fromCurrency) {
        // Сначала переводим в RUB
        double amountInRUB = switch (fromCurrency) {
            case "RUB" -> amount;
            case "USD" -> amount * USD_RATE;
            case "EUR" -> amount * EUR_RATE;
            case "GBP" -> amount * GBP_RATE;
            case "JPY" -> amount * JPY_RATE;
            case "CNY" -> amount * CNY_RATE;
            default -> 0; // недостижимый вариант
        };

        System.out.println("\nРезультаты конвертации:");

        System.out.printf("RUB: %.2f%n", amountInRUB);
        System.out.printf("USD: %.2f%n", amountInRUB / USD_RATE);
        System.out.printf("EUR: %.2f%n", amountInRUB / EUR_RATE);
        System.out.printf("GBP: %.2f%n", amountInRUB / GBP_RATE);
        System.out.printf("JPY: %.2f%n", amountInRUB / JPY_RATE);
        System.out.printf("CNY: %.2f%n", amountInRUB / CNY_RATE);
    }
}
