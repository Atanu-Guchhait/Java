import java.util.Scanner;
public class CurrencyConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Select base currency (e.g., USD, EUR, GBP): ");
        String baseCurrency = sc.nextLine();

        System.out.println("Select target currency (e.g., USD, EUR, GBP): ");
        String targetCurrency = sc.nextLine();

        System.out.println("Enter amount to convert: ");
        double amount = sc.nextDouble();

        double exchangeRate = fetchExchangeRate(baseCurrency, targetCurrency);

        double convertedAmount = amount * exchangeRate;

        System.out.printf("%.2f %s = %.2f %s\n", amount, baseCurrency, convertedAmount, targetCurrency);
    }

    private static double fetchExchangeRate(String baseCurrency, String targetCurrency) {

        return 1.10;
    }
}
