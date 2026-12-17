package training;

import java.util.ArrayList;
import java.util.List;

/** Computes the rubric. Reviewers verify timed work and evidence outside this program. */
public final class Grade {
    private static final List<String> REQUIRED = List.of("0011", "0010", "1001", "1011", "0000");

    enum Verdict {
        PASS(0), FAIL(1), SELF(3), PROVISIONAL(3);

        final int exitCode;
        Verdict(int exitCode) { this.exitCode = exitCode; }
    }

    record Result(Verdict verdict, int score, List<String> reasons) {}

    private Grade() {}

    static Result evaluate(String... args) {
        if (args.length != 7) throw new IllegalArgumentException("Expected seven arguments");
        int minimum = switch (args[0]) {
            case "week", "E1", "E2" -> 85;
            case "E3", "E4", "E5A", "E5B", "exam" -> 90;
            default -> throw new IllegalArgumentException("Unknown assessment");
        };
        Verdict verification = switch (args[6]) {
            case "clear" -> Verdict.PASS;
            case "self" -> Verdict.SELF;
            case "recheck" -> Verdict.PROVISIONAL;
            case "blocked" -> Verdict.FAIL;
            default -> throw new IllegalArgumentException("Unknown evidence status");
        };

        int score = 0;
        List<String> reasons = new ArrayList<>();
        for (int i = 0; i < REQUIRED.size(); i++) {
            String bits = args[i + 1];
            char group = (char) ('A' + i);
            if (!bits.matches("[01]{4}")) throw new IllegalArgumentException("Invalid group " + group);
            int points = 5 * Integer.bitCount(Integer.parseInt(bits, 2));
            score += points;
            if (points < 15) reasons.add(group + " below 15/20");
            for (int j = 0; j < 4; j++) {
                if (REQUIRED.get(i).charAt(j) == '1' && bits.charAt(j) == '0') {
                    reasons.add("Missing " + group + (j + 1));
                }
            }
        }
        if (score < minimum) reasons.add("Below " + minimum);
        if (verification == Verdict.FAIL) reasons.add("External gate failed");
        return new Result(reasons.isEmpty() ? verification : Verdict.FAIL, score, List.copyOf(reasons));
    }

    public static void main(String[] args) {
        try {
            Result result = evaluate(args);
            result.reasons().forEach(System.out::println);
            System.out.printf("%s %d/100%n", result.verdict(), result.score());
            System.exit(result.verdict().exitCode);
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
            System.err.println("Usage: java training/Grade.java week|E1|E2|E3|E4|E5A|E5B|exam AAAA BBBB CCCC DDDD EEEE clear|blocked|self|recheck");
            System.exit(2);
        }
    }
}
