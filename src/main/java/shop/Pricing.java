package shop;

/** Shared constants. Prices are whole cents, so all arithmetic is exact. */
public final class Pricing {
    /** Tax rate in percent. */
    public static final int DEFAULT_TAX_RATE = 18;
    /** Order total (cents) from which shipping is free. */
    public static final int FREE_SHIPPING_FROM = 50000;
    /** Shipping fee (cents) below the threshold. */
    public static final int SHIPPING_FEE = 4900;

    private Pricing() {
    }
}
