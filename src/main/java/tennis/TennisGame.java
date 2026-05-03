package tennis;

public class TennisGame {

    private static final String[] LABELS = {"0", "15", "30", "40"};

    public static void computeScore(String balls) {
        if (balls == null) throw new IllegalArgumentException("Input must not be null");
        if (balls.isEmpty()) throw new IllegalArgumentException("Input must not be empty");
        if (balls.length() > 50) throw new IllegalArgumentException("Input too long: max 50 characters");
        int scoreA = 0, scoreB = 0;
        for (char ball : balls.toUpperCase().toCharArray()) {
            if (ball != 'A' && ball != 'B')
                throw new IllegalArgumentException("Invalid character '" + ball + "': only 'A' or 'B' are allowed");
            if (ball == 'A') scoreA++;
            else scoreB++;
            printState(scoreA, scoreB);
            if (isGameOver(scoreA, scoreB)) break;
        }
    }

    private static boolean isGameOver(int a, int b) {
        return (a >= 4 && a >= b + 2) || (b >= 4 && b >= a + 2);
    }

    private static void printState(int a, int b) {
        if (a >= 4 && a >= b + 2) {
            System.out.println("Player A wins the game");
        } else if (b >= 4 && b >= a + 2) {
            System.out.println("Player B wins the game");
        } else if (a >= 3 && b >= 3) {
            if (a == b)     System.out.println("Deuce");
            else if (a > b) System.out.println("Advantage Player A");
            else            System.out.println("Advantage Player B");
        } else {
            System.out.println("Player A : " + LABELS[a] + " / Player B : " + LABELS[b]);
        }
    }
}
