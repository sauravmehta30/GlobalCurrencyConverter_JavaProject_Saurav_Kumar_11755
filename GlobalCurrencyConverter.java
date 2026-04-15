import java.util.Scanner;


class ConverterEngine {

    // Static exchange rate constants
    public static final double USD_TO_INR = 83.0;
    public static final double EUR_TO_INR = 90.0;
    public static final double GBP_TO_INR = 105.0;

    // Static method for conversion
    public static double convert(double amount, String currencyType) {

        if (currencyType.equalsIgnoreCase("USD")) {
            return amount * USD_TO_INR;
        } 
        else if (currencyType.equalsIgnoreCase("EUR")) {
            return amount * EUR_TO_INR;
        } 
        else if (currencyType.equalsIgnoreCase("GBP")) {
            return amount * GBP_TO_INR;
        } 
        else {
            System.out.println("Invalid Currency Type!");
            return 0;
        }
    }
}

public class GlobalCurrencyConverter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Amount:- ");

        double amount;

        amount = sc.nextDouble();

        System.out.println("Enter Currency (USD/EUR/GBP): ");

        String currency;

        currency = sc.next();

        // Calling static method (no object created)
        double result = ConverterEngine.convert(amount, currency);

        // Display result
        if (result != 0) {
            System.out.println("Converted Amount in INR: " + result);
        }

        sc.close();
    }
}