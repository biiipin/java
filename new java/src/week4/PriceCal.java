package week4;

public class PriceCal {
    public static void calculateTotal(double[] prices) {
        double totalPrice = 0;

        for (double price : prices) {
            totalPrice += price;
        }
        double finalPrice = 0;
        if (totalPrice > 1000) {
            finalPrice = calcDiscount(totalPrice, 20);
        } else if (totalPrice > 600) {
            finalPrice = calcDiscount(totalPrice, 10);
        } else {
            finalPrice = totalPrice;
        }
        System.out.println("final price = " + finalPrice);
    }

    public static double calcDiscount(double totalPrice, double discountRate) {
        return totalPrice - (totalPrice * (discountRate / 100));
    }

    public static void main(String[] args) {
        double[] prices = {30.12, 40.12, 50.12};
        calculateTotal(prices);
    }
}
