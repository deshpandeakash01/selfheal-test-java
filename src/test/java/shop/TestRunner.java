package shop;

/** Runs every test class; exits with 1 if any check failed. */
public final class TestRunner {
    private TestRunner() {
    }

    public static void main(String[] args) {
        ShopTest.run();
        OrdersTest.run();
        if (Check.failures > 0) {
            System.err.println(Check.failures + " check(s) failed");
            System.exit(1);
        }
        System.out.println("all checks passed");
    }
}
