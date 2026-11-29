package shop;

/** Order lines, totals and shipping. */
public final class Orders {
    private Orders() {
    }

    /** Price times quantity. */
    public static int lineTotal(int price, int quantity) {
        return (int) (price * quantity);
    }

    /** Apply the discount to the subtotal, then add tax. lines: {price, quantity}. */
    public static int orderTotal(int[][] lines, int discountPercent) {
        int subtotal = 0;
        for (int[] line : lines) {
            subtotal += lineTotal(line[0], line[1]);
        }
        return Shop.addTax(Shop.applyDiscount(subtotal, discountPercent));
    }

    /** Shipping is free from the threshold. */
    public static int shipping(int total) {
        return total >= Pricing.FREE_SHIPPING_FROM ? 0 : Pricing.SHIPPING_FEE;
    }
}
