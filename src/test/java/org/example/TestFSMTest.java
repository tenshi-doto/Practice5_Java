package org.example;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;

class TestFSMTest {

    private final TestFSM fsm = new TestFSM();

    @ParameterizedTest(name = "Input: {0} -> Expected: {1}")
    @CsvSource({
            // Прості кейси
            "TEST, F",
            "abcTESTabc, F",
            "abcTES, 3",
            "abcTE, 2",
            "abcT, 1",
            "abc, 0",

            // Завдання із зірочкою (Overlap cases)
            "TTEST, F",      // TT... -> друга T стає початком
            "TETEST, F",     // TET... -> друга T стає початком після зриву
            "TESTEST, F",    // Знайде перший TEST

            // Негативні кейси
            "TISA, 0",       // Зрив на останній літері
            "TEZT, 1",       // TEZ -> 0, потім T -> 1
            "", 0,           // Порожній рядок
    })
    void checkStateMachine(String input, String expectedState) {
        // Обробка null для CsvSource, якщо раптом передасться порожнє значення як null
        if (input == null) input = "";

        String result = fsm.process(input);
        assertEquals(expectedState, result, "Помилка на вхідному рядку: " + input);
    }
}