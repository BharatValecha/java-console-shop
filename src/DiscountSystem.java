/*
Bharat Valecha
2600240489-2
*/

class DiscountSystem {
    private String[] validCoupons = {"ISSE", "Ritsumeikan"};
    private double[] discounts = {0.10, 0.20};

    public double applyDiscount(double totalPrice, String couponCode) {
        for (int i = 0; i < validCoupons.length; i++) {
            if (validCoupons[i].equalsIgnoreCase(couponCode)) {
                return totalPrice * (1 - discounts[i]);
            }
        }
        System.out.println("Invalid coupon code!");
        return totalPrice;
    }
}
