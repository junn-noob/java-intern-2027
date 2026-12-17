package training;

/** Scoring arithmetic only. The reviewer verifies evidence, time and exam conditions. */
public final class Grade {
    private static final String[] REQUIRED = {"0011", "0010", "1001", "1011", "0000"};

    public static void main(String[] args) {
        if (args.length != 7 || !args[0].matches("week|exam") ||
                !args[6].matches("clear|blocked|self")) {
            usage();
        }
        int score = 0;
        int minimum = args[0].equals("week") ? 85 : 90;
        boolean valid = true;
        for (int i = 0; i < REQUIRED.length; i++) {
            String bits = args[i + 1];
            if (!bits.matches("[01]{4}")) usage();
            char group = (char) ('A' + i);
            int points = 5 * Integer.bitCount(Integer.parseInt(bits, 2));
            score += points;
            if (points < 15) {
                System.out.printf("%c below 15/20%n", group);
                valid = false;
            }
            for (int j = 0; j < 4; j++) {
                if (REQUIRED[i].charAt(j) == '1' && bits.charAt(j) == '0') {
                    System.out.printf("Missing %c%d%n", group, j + 1);
                    valid = false;
                }
            }
        }
        if (score < minimum) System.out.println("Below " + minimum);
        if (args[6].equals("blocked")) System.out.println("External gate failed");
        boolean qualified = valid && score >= minimum && !args[6].equals("blocked");
        String verdict = !qualified ? "FAIL" : args[6].equals("self") ? "SELF" : "PASS";
        System.out.printf("%s %d/100%n", verdict, score);
        if (!verdict.equals("PASS")) System.exit(1);
    }

    private static void usage() {
        System.err.println("Usage: java training/Grade.java week|exam AAAA BBBB CCCC DDDD EEEE clear|blocked|self");
        System.exit(2);
    }
}
