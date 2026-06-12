import java.util.Scanner;

// Abstract Class
abstract class CurrencyConverter {
    abstract double convert(double amount, String currency);
}

// Child Class
class ConverterEngine extends CurrencyConverter {

    double convert(double amount, String currency) {

        if (currency.equalsIgnoreCase("USD")) {
            return amount * 83;
        }
        else if (currency.equalsIgnoreCase("EUR")) {
            return amount * 90;
        }
        else if (currency.equalsIgnoreCase("GBP")) {
            return amount * 105;
        }
        else {
            return 0;
        }
    }
}

public class GlobalCurrencyConverter {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        System.out.print("Enter Currency (USD/EUR/GBP): ");
        String currency = sc.next();

        CurrencyConverter converter = new ConverterEngine();

        double result = converter.convert(amount, currency);

        if (result == 0) {
            System.out.println("Invalid Currency!");
        }
        else {
            System.out.println("Converted Amount in INR: " + result);
        }

        sc.close();
    }
}
