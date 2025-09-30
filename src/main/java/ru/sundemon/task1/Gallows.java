package ru.sundemon.task1;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class Hangman {
    public static void printGreeting() {
        PrintStream out = System.out;
        out.print(
            String.join("\n",
                "=== Игра \"Виселица\" ===",
                "Угадай русское слово, вводя по одной букве за раз.",
                "Если буква отсутствует в слове, то теряешь жизнь.",
                "Игра началась!"
            )
        );
        out.println();
    }

    public static List<String> readRussianWordsFromFile(String filename) throws IOException {
        try (InputStream inputStream = Hangman.class.getClassLoader().getResourceAsStream(filename)) {
            if (inputStream == null) {
                System.err.println("Файл " + filename + " не найден в resources!");
                throw new FileNotFoundException(filename);
            }
            BufferedReader br = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
            String line;
            int lineNumber = 0;
            Set<String> uniqueWords = new HashSet<>();
            while ((line = br.readLine()) != null) {
                lineNumber++;
                line = line.trim().toLowerCase(); // приводим к нижнему регистру
                if (line.isEmpty()) continue;
                if (!line.matches("[а-яё]+")) { // Проверка на русские буквы
                    System.err.println(
                        "Ошибка в строке " + lineNumber + ": слово '" + line + "' содержит недопустимые символы!"
                    );
                    continue;
                }
                if (!uniqueWords.add(line)) { // Проверка на повтор
                    System.err.println(
                        "Ошибка в строке " + lineNumber + ": слово '" + line + "' повторяется в строке " + lineNumber
                    );
                    continue;
                }
                uniqueWords.add(line);
            }
            return new ArrayList<>(uniqueWords);
        } catch (IOException exception) {
            System.err.println("Ошибка ввода/вывода при чтении из файла " + filename);
            throw exception;
        }
    }

    public static void main(String[] args) throws IOException {
        String russianWordsFilename = "hangman_unique_russian_nouns.txt";
        List<String> words = readRussianWordsFromFile(russianWordsFilename);
        if (words.isEmpty()) {
            System.err.println("Ошибка: файл " + russianWordsFilename + " не содержит какого-либо русского слова");
            return;
        }

        printGreeting();

        Random random = new Random(); // Случайный выбор слова
        String word = words.get(random.nextInt(words.size()));
        play(word);
    }

    private static void play(String word) {
        Scanner scanner = new Scanner(System.in);
        int MAX_LIVES = 6;
        char[] guessed = new char[word.length()];
        Arrays.fill(guessed, '_');

        int lives = MAX_LIVES;
        Set<Character> usedLetters = new HashSet<>();

        while (lives > 0) {
            System.out.println("\nСлово: " + String.valueOf(guessed));
            System.out.println("Оставшиеся жизни: " + lives);
            System.out.println("Использованные буквы: " + usedLetters);
            System.out.print("Введите букву: ");

            String input = scanner.nextLine().toLowerCase().trim();
            if (input.length() != 1 || !input.matches("[а-яё]")) {
                System.out.println("Введите одну русскую букву!");
                continue;
            }

            char guess = Character.toLowerCase(input.charAt(0));

            if (usedLetters.contains(guess)) {
                System.out.println("Эта буква уже была!");
                continue;
            }

            usedLetters.add(guess);

            if (word.indexOf(guess) >= 0) {
                System.out.println("Верно!");
                for (int i = 0; i < word.length(); i++) {
                    if (word.charAt(i) == guess) guessed[i] = guess;
                }
                if (String.valueOf(guessed).equals(word)) {
                    System.out.println("Поздравляем! Вы угадали слово: " + word);
                    return;
                }
            } else {
                lives--;
                System.out.println("Неверно!");
                drawHangman(MAX_LIVES - lives);
            }
        }

        System.out.println("Вы проиграли! Загаданное слово было: " + word);
    }

    private static void drawGibbet(int stage) {
        switch (stage) {
            case 1 -> System.out.println("  O");
            case 2 -> System.out.println("  O\n  |");
            case 3 -> System.out.println("  O\n /|");
            case 4 -> System.out.println("  O\n /|\\");
            case 5 -> System.out.println("  O\n /|\\\n /");
            case 6 -> System.out.println("  O\n /|\\\n / \\");
        }
    }
}
