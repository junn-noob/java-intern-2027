package training;

import GiaiDoan1.challenge04.BaseAccount;
import GiaiDoan1.challenge04.CheckingAccount;
import GiaiDoan1.challenge04.CreditAccount;
import GiaiDoan1.challenge04.SavingsAccount;
import GiaiDoan1.challenge04.Transaction;
import GiaiDoan1.challenge04.TransferService;
import GiaiDoan1.day06.NoRepeatSubstring;

import java.util.Arrays;
import java.util.List;

/** Public acceptance checks for the legacy exercises. No test framework required. */
public final class ReadinessCheck {
    private int passed;
    private int total;

    public static void main(String[] args) {
        ReadinessCheck exam = new ReadinessCheck();
        String group = args.length == 0 ? "all" : args[0];
        if (args.length > 1 || !List.of("text", "transfer", "all").contains(group)) {
            System.err.println("Usage: training.ReadinessCheck [all|text|transfer]");
            System.exit(2);
        }
        if (!group.equals("transfer")) exam.text();
        if (!group.equals("text")) exam.transfers();
        System.out.printf("%d/%d passed%n", exam.passed, exam.total);
        if (exam.passed != exam.total) System.exit(1);
    }

    private void check(String name, Runnable test) {
        total++;
        try {
            test.run();
            passed++;
            System.out.println("PASS " + name);
        } catch (RuntimeException | AssertionError e) {
            System.out.println("FAIL " + name + " | " + e);
        }
    }

    private static void expect(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }

    private void length(String name, String input, int expected) {
        check(name, () -> {
            int actual = new NoRepeatSubstring().lengthOfLongestSubstring(input);
            expect(actual == expected, "expected " + expected + ", got " + actual);
        });
    }

    private void text() {
        length("U1 null", null, 0);
        length("U2 empty", "", 0);
        length("U3 moving left boundary", "abba", 2);
        length("U4 Vietnamese", "aĐba", 3);
        length("U5 supplementary code point", "a😀b😀", 3);
        length("U6 combining mark, no normalization", "a\u0301a", 2);
    }

    private static CheckingAccount checking(String id, double balance) {
        return new CheckingAccount("Fixture", id, balance,
                new Transaction[]{new Transaction("seed-" + id, balance, "OPEN")});
    }

    private record Entry(String id, double amount, String description) {}

    private record Snapshot(double balance, List<Entry> history) {
        static Snapshot read(BaseAccount account) {
            return new Snapshot(account.getBalance(), Arrays.stream(account.getTransactions())
                    .map(t -> new Entry(t.getTransactionId(), t.getAmount(), t.getDescription())).toList());
        }
    }

    private static void rejected(BaseAccount from, BaseAccount to, double amount) {
        Snapshot source = Snapshot.read(from);
        Snapshot target = Snapshot.read(to);
        boolean result = new TransferService().transfer(from, to, amount);
        expect(!result, "invalid transfer accepted");
        expect(source.equals(Snapshot.read(from)), "source balance or history changed");
        expect(target.equals(Snapshot.read(to)), "target balance or history changed");
    }

    private static void accepted(BaseAccount from, double expectedBalance) {
        CheckingAccount to = checking("B", 100);
        Snapshot before = Snapshot.read(from);
        expect(new TransferService().transfer(from, to, 100_000), "valid transfer rejected");
        expect(from.getBalance() == expectedBalance, "wrong source balance: " + from.getBalance());
        expect(to.getBalance() == 100_100, "wrong target balance: " + to.getBalance());
        List<Entry> entries = Snapshot.read(from).history();
        int previous = before.history().size();
        expect(entries.size() == previous + 1, "expected exactly one new debit");
        expect(entries.subList(0, previous).equals(before.history()), "old entries changed");
        expect(entries.get(previous).amount() == before.balance() - expectedBalance, "wrong debit");
    }

    private void transfers() {
        check("T1 ordinary checking", () -> accepted(checking("A", 200_000), 99_000));
        check("T2 short by one", () -> rejected(checking("A", 100_999), checking("B", 0), 100_000));
        check("T3 zero checking", () -> rejected(checking("A", 200_000), checking("B", 0), 0));
        check("T4 same object", () -> {
            CheckingAccount a = checking("A", 200_000);
            rejected(a, a, 100_000);
        });
        check("T5 savings as source", () ->
                rejected(new SavingsAccount("Fixture", "S", 2_000_000, null), checking("B", 0), 100_000));
        check("T6 exact checking fee boundary", () -> accepted(checking("A", 101_000), 0));
        check("T7 exact credit limit", () ->
                accepted(new CreditAccount("Fixture", "C", 0, null, 104_000), -104_000));
        check("T8 zero credit", () ->
                rejected(new CreditAccount("Fixture", "C", 0, null, 104_000), checking("B", 0), 0));
        check("T9 same account ID", () -> rejected(checking("A", 200_000), checking("A", 0), 100_000));
        check("T10 destination refuses before credit", () -> {
            SavingsAccount refusing = new SavingsAccount("Fixture", "S", 2_000_000, null) {
                @Override public boolean deposit(double amount) { return false; }
            };
            rejected(checking("A", 200_000), refusing, 100_000);
        });
        check("T11 destination throws before credit", () -> {
            IllegalStateException failure = new IllegalStateException("simulated failure");
            SavingsAccount unavailable = new SavingsAccount("Fixture", "S", 2_000_000, null) {
                @Override public boolean deposit(double amount) { throw failure; }
            };
            CheckingAccount source = checking("A", 200_000);
            Snapshot before = Snapshot.read(source);
            Snapshot target = Snapshot.read(unavailable);
            try {
                new TransferService().transfer(source, unavailable, 100_000);
                throw new AssertionError("expected original failure");
            } catch (IllegalStateException e) {
                expect(e == failure, "lost original failure");
            }
            expect(before.equals(Snapshot.read(source)), "source balance or history changed");
            expect(target.equals(Snapshot.read(unavailable)), "target balance or history changed");
        });
        check("T12 ordinary credit", () ->
                accepted(new CreditAccount("Fixture", "C", 0, null, 200_000), -104_000));
        check("T13 savings as destination", () -> {
            CheckingAccount source = checking("A", 200_000);
            SavingsAccount target = new SavingsAccount("Fixture", "S", 2_000_000, null);
            expect(new TransferService().transfer(source, target, 100_000), "savings credit rejected");
            expect(source.getBalance() == 99_000 && target.getBalance() == 2_100_000, "wrong balances");
        });
        check("T14 negative", () -> rejected(checking("A", 200_000), checking("B", 0), -100));
    }
}
