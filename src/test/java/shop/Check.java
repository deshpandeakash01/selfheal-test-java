package shop;

/** A tiny test helper: no test framework to download. */
final class Check {
    static int failures = 0;

    private Check() {
    }

    static void equal(String what, int actual, int expected) {
        if (actual != expected) {
            System.err.println("FAILED: " + what + " == " + expected + " (got " + actual + ")");
            failures++;
        }
    }
}
