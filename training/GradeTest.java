package training;

import java.util.Arrays;
import java.util.Set;

import static training.Grade.Verdict.*;

/** Standalone regression tests for the assessment rules, runnable on JDK 21. */
public final class GradeTest {
    private static int checks;

    private GradeTest() {}

    private static void expect(Grade.Verdict verdict, int score, String input) {
        Grade.Result result = Grade.evaluate(input.split(" "));
        if (result.verdict() != verdict || result.score() != score) {
            throw new AssertionError(input + " -> " + result);
        }
        checks++;
    }

    private static void invalid(String input) {
        try {
            Grade.evaluate(input.split(" "));
            throw new AssertionError("Accepted invalid input: " + input);
        } catch (IllegalArgumentException expected) {
            checks++;
        }
    }

    public static void main(String[] args) {
        for (String stage : new String[]{"week", "E1", "E2"}) {
            expect(PASS, 85, stage + " 1111 1110 1101 1111 1110 clear");
            expect(FAIL, 80, stage + " 0111 1110 1101 1111 1110 clear");
        }
        for (String stage : new String[]{"E3", "E4", "E5A", "E5B", "exam"}) {
            expect(PASS, 90, stage + " 1111 1110 1111 1111 1110 clear");
            expect(FAIL, 85, stage + " 1111 1110 1101 1111 1110 clear");
        }
        Set<String> mandatory = Set.of("A3", "A4", "B3", "C1", "C4", "D1", "D3", "D4");
        for (int group = 0; group < 5; group++) {
            for (int bit = 0; bit < 4; bit++) {
                String[] rows = new String[5];
                Arrays.fill(rows, "1111");
                rows[group] = "1".repeat(bit) + "0" + "1".repeat(3 - bit);
                String criterion = "" + (char) ('A' + group) + (bit + 1);
                expect(mandatory.contains(criterion) ? FAIL : PASS, 95,
                        "E3 " + String.join(" ", rows) + " clear");
            }
        }
        expect(FAIL, 90, "E3 1111 1111 1111 1111 1001 clear");
        expect(FAIL, 100, "E4 1111 1111 1111 1111 1111 blocked");
        expect(SELF, 100, "E1 1111 1111 1111 1111 1111 self");
        expect(PROVISIONAL, 90, "E5B 1111 1110 1111 1111 1110 recheck");
        expect(FAIL, 95, "E1 1111 1111 0111 1111 1111 self");
        expect(FAIL, 85, "E5A 1111 1110 1101 1111 1110 recheck");
        invalid("E0 1111 1111 1111 1111 1111 clear");
        invalid("week 1111 1111 1111 1111 1111 unknown");
        invalid("week 1111 1111 1111 1111 11x1 clear");
        invalid("week 1111 1111 1111 1111 clear");
        System.out.println(checks + " grading checks passed");
    }
}
