package tennis;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TennisGameTest {

    private String captureOutput(String balls) {
        ByteArrayOutputStream buf = new ByteArrayOutputStream();
        PrintStream original = System.out;
        System.setOut(new PrintStream(buf));
        try {
            TennisGame.computeScore(balls);
        } finally {
            System.setOut(original);
        }
        return buf.toString().replace("\r\n", "\n").trim();
    }

    @Test
    void kataExample_ABABAA() {
        String output = captureOutput("ABABAA");
        String expected = String.join("\n",
            "Player A : 15 / Player B : 0",
            "Player A : 15 / Player B : 15",
            "Player A : 30 / Player B : 15",
            "Player A : 30 / Player B : 30",
            "Player A : 40 / Player B : 30",
            "Player A wins the game"
        );
        assertEquals(expected, output);
    }

    @Test
    void straightWinForA() {
        String output = captureOutput("AAAA");
        String expected = String.join("\n",
            "Player A : 15 / Player B : 0",
            "Player A : 30 / Player B : 0",
            "Player A : 40 / Player B : 0",
            "Player A wins the game"
        );
        assertEquals(expected, output);
    }

    @Test
    void straightWinForB() {
        String output = captureOutput("BBBB");
        String expected = String.join("\n",
            "Player A : 0 / Player B : 15",
            "Player A : 0 / Player B : 30",
            "Player A : 0 / Player B : 40",
            "Player B wins the game"
        );
        assertEquals(expected, output);
    }

    @Test
    void deuceAdvantageAndWin() {
        // AAA BBB → Deuce, A → Advantage A, B → Deuce, A → Advantage A, A → A wins
        String output = captureOutput("AAABBBABA");
        String expected = String.join("\n",
            "Player A : 15 / Player B : 0",
            "Player A : 30 / Player B : 0",
            "Player A : 40 / Player B : 0",
            "Player A : 40 / Player B : 15",
            "Player A : 40 / Player B : 30",
            "Deuce",
            "Advantage Player A",
            "Deuce",
            "Advantage Player A"
        );
        assertEquals(expected, output);
    }

    @Test
    void stopsAfterWinner() {
        String output = captureOutput("AAAAA");
        String expected = String.join("\n",
            "Player A : 15 / Player B : 0",
            "Player A : 30 / Player B : 0",
            "Player A : 40 / Player B : 0",
            "Player A wins the game"
        );
        assertEquals(expected, output);
    }

    @Test
    void emptyInputThrows() {
        IllegalArgumentException ex = assertThrows(
            IllegalArgumentException.class,
            () -> TennisGame.computeScore("")
        );
        assertEquals("Input must not be empty", ex.getMessage());
    }

    @Test
    void lowercaseInputIsAccepted() {
        String output = captureOutput("ababaa");
        String expected = String.join("\n",
            "Player A : 15 / Player B : 0",
            "Player A : 15 / Player B : 15",
            "Player A : 30 / Player B : 15",
            "Player A : 30 / Player B : 30",
            "Player A : 40 / Player B : 30",
            "Player A wins the game"
        );
        assertEquals(expected, output);
    }

    @Test
    void mixedCaseInputIsAccepted() {
        // 'b' normalized to 'B', 'a' normalized to 'A' → same as "ABAB"
        String output = captureOutput("AbAb");
        String expected = String.join("\n",
            "Player A : 15 / Player B : 0",
            "Player A : 15 / Player B : 15",
            "Player A : 30 / Player B : 15",
            "Player A : 30 / Player B : 30"
        );
        assertEquals(expected, output);
    }

    @Test
    void inputTooLongThrows() {
        String tooLong = "A".repeat(51);
        IllegalArgumentException ex = assertThrows(
            IllegalArgumentException.class,
            () -> TennisGame.computeScore(tooLong)
        );
        assertEquals("Input too long: max 50 characters", ex.getMessage());
    }

    @Test
    void invalidCharacterThrows() {
        IllegalArgumentException ex = assertThrows(
            IllegalArgumentException.class,
            () -> TennisGame.computeScore("ABCA")
        );
        assertEquals("Invalid character 'C': only 'A' or 'B' are allowed", ex.getMessage());
    }

    @Test
    void invalidCharacterMidSequenceStopsAtFirstBadChar() {
        assertThrows(IllegalArgumentException.class, () -> TennisGame.computeScore("AB1B"));
    }

    @Test
    void nullInputThrows() {
        assertThrows(IllegalArgumentException.class, () -> TennisGame.computeScore(null));
    }

    @Test
    void deuceBackAndForth() {
        // AAA BBB → Deuce, A → Advantage A, B → Deuce
        String output = captureOutput("AAABBBA B".replace(" ", ""));
        String expected = String.join("\n",
            "Player A : 15 / Player B : 0",
            "Player A : 30 / Player B : 0",
            "Player A : 40 / Player B : 0",
            "Player A : 40 / Player B : 15",
            "Player A : 40 / Player B : 30",
            "Deuce",
            "Advantage Player A",
            "Deuce"
        );
        assertEquals(expected, output);
    }
}
