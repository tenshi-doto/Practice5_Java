package org.example;

public class Main {
    public static void main(String[] args) {
        // Створюємо екземпляр нашого автомата
        TestFSM fsm = new TestFSM();

        // Список рядків для перевірки (можна додати свої)
        String[] testStrings = {
                "abcTESTabc",  // Очікується F
                "abcTES",      // Очікується 3
                "TTEST",       // Очікується F (складний кейс)
                "NoMatch",     // Очікується 0
                "TEST"         // Очікується F
        };

        System.out.println("--- Запуск ручного тестування ---");

        // Проганяємо кожен рядок через автомат
        for (String text : testStrings) {
            String result = fsm.process(text);
            System.out.printf("Вхід: '%-10s' -> Результат: %s%n", text, result);
        }
    }
}