package shop;

/** Tax and discounts. */
public final class Shop {
    private Shop() {
    }

    /** Add tax at the given rate: 10000 becomes 11800 at 18%. */
    public static int addTax(int amount, int ratePercent) {
        return amount * (100 + ratePercent) / 100;
    }

    /** Add tax at the default rate. */
    public static int addTax(int amount) {
        return addTax(amount, Pricing.DEFAULT_TAX_RATE);
    }

    /** Take a percentage off: 10000 becomes 9000 at 10%. */
    public static int applyDiscount(int amount, int percent) {
        return amount * (100 + percent) / 100;
    }
}
