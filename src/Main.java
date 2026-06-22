public class Main {
    public static void main(String[] args) {
        int[] prices = {120, 340, 90, 560, 200};

        int max = prices[0];
        for (int price : prices) {
            if (price > max) {
                max = price;
            }
        }
        System.out.println("Максимальная цена: " + max);
    }
}


