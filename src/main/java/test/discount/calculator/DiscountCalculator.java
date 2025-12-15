package test.discount.calculator;
public class DiscountCalculator {

    public int calculateDiscount(String customerType, int totalOrdersInLastYear, boolean isSubscribedToNewsletter) {

        if ("NEW".equalsIgnoreCase(customerType) && totalOrdersInLastYear >= 10) {
            throw new IllegalArgumentException("Constraint Violation: 'NEW' status cannot coexist with 10 or more loyalty orders ");
        }

        int totalDiscount = 0;

        totalDiscount += 5;

        if (isSubscribedToNewsletter) {
            totalDiscount += 2;
        }

        switch (customerType.toUpperCase()) {
            case "NEW":
                break;
            case "REGULAR":
                totalDiscount += 3;
                break;
            case "PREMIUM":
                totalDiscount += 5;
                break;
            default:

                break;
        }

        if (totalOrdersInLastYear >= 10) {
            totalDiscount += 5;
        }

        return Math.min(totalDiscount, 15);
    }
}
