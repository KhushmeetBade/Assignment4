import java.text.DecimalFormat;
import java.util.Scanner;

public class TempConvProgram_refactored {

    private static final DecimalFormat OUTPUT_FORMAT = new DecimalFormat("0.00");
    private static final int CHOICE_C_TO_F = 1;
    private static final int CHOICE_F_TO_C = 2;
    private static final int CHOICE_C_TO_K = 3;
    private static final int CHOICE_EXIT = 4;

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            runMainLoop(scanner);
        }
    }

    private static void runMainLoop(Scanner scanner) {
        int choice;
        do {
            printMenu();
            choice = readMenuChoice(scanner);
            handleChoice(choice, scanner);
        } while (choice != CHOICE_EXIT);

        System.out.println("Goodbye.");
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("Temperature Conversion Menu");
        System.out.println("1 - Celsius to Fahrenheit");
        System.out.println("2 - Fahrenheit to Celsius");
        System.out.println("3 - Celsius to Kelvin");
        System.out.println("4 - Exit");
        System.out.print("Enter your choice (1-4): ");
    }

    private static int readMenuChoice(Scanner scanner) {
        while (true) {
            String line = scanner.nextLine().trim();
            try {
                int choice = Integer.parseInt(line);
                if (choice >= CHOICE_C_TO_F && choice <= CHOICE_EXIT) {
                    return choice;
                } else {
                    System.out.print("Invalid choice. Please enter a number between 1 and 4: ");
                }
            } catch (NumberFormatException ex) {
                System.out.print("Invalid input. Please enter an integer between 1 and 4: ");
            }
        }
    }

    private static void handleChoice(int choice, Scanner scanner) {
        switch (choice) {
            case CHOICE_C_TO_F:
                double celsius1 = readTemperature(scanner, "Enter temperature in Celsius: ");
                double fahrenheit = convertCelsiusToFahrenheit(celsius1);
                printResult(celsius1 + "°C = " + OUTPUT_FORMAT.format(fahrenheit) + "°F");
                break;

            case CHOICE_F_TO_C:
                double fahrenheit2 = readTemperature(scanner, "Enter temperature in Fahrenheit: ");
                double celsius2 = convertFahrenheitToCelsius(fahrenheit2);
                printResult(fahrenheit2 + "°F = " + OUTPUT_FORMAT.format(celsius2) + "°C");
                break;

            case CHOICE_C_TO_K:
                double celsius3 = readTemperature(scanner, "Enter temperature in Celsius: ");
                double kelvin = convertCelsiusToKelvin(celsius3);
                printResult(celsius3 + "°C = " + OUTPUT_FORMAT.format(kelvin) + " K");
                break;

            case CHOICE_EXIT:
                // Nothing: loop will exit
                break;

            default:
                System.out.println("Unknown option. Please try again.");
                break;
        }
    }

    private static double readTemperature(Scanner scanner, String prompt) {
        System.out.print(prompt);
        while (true) {
            String input = scanner.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.print("Invalid number. Please enter a valid temperature (e.g. 23.5 or -10): ");
            }
        }
    }

    private static void printResult(String message) {
        System.out.println(message);
    }

    public static double convertCelsiusToFahrenheit(double celsius) {
        return (celsius * 9.0 / 5.0) + 32.0;
    }

    public static double convertFahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32.0) * 5.0 / 9.0;
    }

    public static double convertCelsiusToKelvin(double celsius) {
        return celsius + 273.15;
    }
}
