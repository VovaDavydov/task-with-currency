import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double euroRate = 0.93;
        double poundRate = 0.80;
        double yenRate = 150.0;
        double rubleRate = 93.0;

        System.out.println("=== ПРОСТОЙ КОНВЕРТЕР ВАЛЮТ ===");
        System.out.println("1 - Доллары (USD)");
        System.out.println("2 - Евро (EUR)");
        System.out.println("3 - Фунты (GBP)");
        System.out.println("4 - Йены (JPY)");
        System.out.println("5 - Рубли (RUB)");

        System.out.print("Выберите исходную валюту (1-5): ");
        int fromChoice = scanner.nextInt();

        System.out.print("Выберите валюту для конвертации (1-5): ");
        int toChoice = scanner.nextInt();

        System.out.print("Введите сумму: ");
        double amount = scanner.nextDouble();

        double dollars;
        switch (fromChoice) {
            case 1:
                dollars = amount;
                break;
            case 2:
                dollars = amount / euroRate;
                break;
            case 3: dollars = amount / poundRate;
                break;
            case 4: dollars = amount / yenRate;
                break;
            case 5: dollars = amount / rubleRate;
                break;
            default:
                System.out.println("Неверный выбор валюты!");
                return;
        }
        double result;
        String currencyName = "";

        switch (toChoice) {
            case 1:
                result = dollars;
                currencyName = "USD";
                break;
            case 2:
                result = dollars * euroRate;
                currencyName = "EUR";
                break;
            case 3:
                result = dollars * poundRate;
                currencyName = "GBP";
                break;
            case 4:
                result = dollars * yenRate;
                currencyName = "JPY";
                break;
            case 5:
                result = dollars * rubleRate;
                currencyName = "RUB";
                break;
            default:
                System.out.println("Неверный выбор валюты!");
                return;
        }
        System.out.printf("Результат: %.2f %s%n", result, currencyName);
        scanner.close();
    }
}