package org.example;

public class TestFSM {

    // Стани автомата
    public enum State {
        START("0"),   // Нічого не знайдено
        HAVE_T("1"),  // Знайшли "T"
        HAVE_TE("2"), // Знайшли "TE"
        HAVE_TES("3"),// Знайшли "TES"
        F("F");       // Знайшли "TEST" (Фінал)

        private final String label;

        State(String label) {
            this.label = label;
        }

        @Override
        public String toString() {
            return label;
        }
    }

    private State currentState = State.START;

    public String process(String input) {
        currentState = State.START; // Скидаємо стан для нового рядка

        if (input == null || input.isEmpty()) {
            return currentState.toString();
        }

        for (char c : input.toCharArray()) {
            nextState(c);
            if (currentState == State.F) {
                break; // Якщо знайшли TEST, зупиняємось
            }
        }
        return currentState.toString();
    }

    private void nextState(char c) {
        switch (currentState) {
            case START:
                if (c == 'T') currentState = State.HAVE_T;
                break;

            case HAVE_T:
                if (c == 'E') {
                    currentState = State.HAVE_TE;
                } else if (c == 'T') {
                    currentState = State.HAVE_T; // "TT" -> залишаємось на першій букві
                } else {
                    currentState = State.START;
                }
                break;

            case HAVE_TE:
                if (c == 'S') {
                    currentState = State.HAVE_TES;
                } else if (c == 'T') {
                    currentState = State.HAVE_T; // "TET..." -> зрив, але починаємо з 'T'
                } else {
                    currentState = State.START;
                }
                break;

            case HAVE_TES:
                if (c == 'T') {
                    currentState = State.F; // Знайшли "TEST"!
                } else {
                    // Якщо після TES йде не T, перевіряємо, чи це не початок нового (наприклад T)
                    // Але тут ми просто скидаємо, бо TESA... не містить початку TEST (окрім самої T, якщо вона прийде)
                    if (c == 'T') { // (теоретично цей код недосяжний через if вище, але для логіки)
                        currentState = State.HAVE_T;
                    } else {
                        currentState = State.START;
                    }
                }
                break;

            case F:
                // Залишаємось у фінальному стані
                break;
        }
    }
}