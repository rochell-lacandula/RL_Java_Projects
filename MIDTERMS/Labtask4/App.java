import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        int choice = -1;
        String inputMessage = null;
        while (choice != 0) {
            System.out.println("--------------------------------");
            System.out.println("     M E N U   O P T I O N S    ");
            System.out.println("--------------------------------");
            System.out.println("[1] Temperature Converter");
            System.out.println("[2] Even Number Checker");
            System.out.println("[3] Inches to Centimeters Converter");
            System.out.println("[4] Area of Rectangle Calculator");
            System.out.println("[5] Add Range of Numbers");
            System.out.println("[0] Exit");
            System.out.println("--------------------------------");
            if (inputMessage != null) {
                System.out.println(inputMessage);
                inputMessage = null;
            }

            System.out.print("Enter your choice (0-5): ");
            try {
                choice = sc.nextInt();
                if (choice < 0 || choice > 5) {
                    inputMessage = "Invalid choice.";
                    choice = -1;
                    continue;
                }
            } catch (java.util.InputMismatchException e) {
                inputMessage = "Invalid choice.";
                sc.next();
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter temperature in Celsius: ");
                    double celsius = sc.nextDouble();
                    double fahrenheit = MyPackage.MyClass.celciusToFahrenheit(celsius);
                    System.out.println(celsius + " Celsius = " + fahrenheit + " Fahrenheit");
                    break;
                case 2:
                    System.out.print("Enter a number: ");
                    int number = sc.nextInt();
                    String result = MyPackage.MyClass.isEven(number);
                    System.out.println(number + " is " + result);
                    break;
                case 3:
                    System.out.print("Enter length in inches: ");
                    double inches = sc.nextDouble();
                    MyPackage.MyClass.inchesToCentimeters(inches);
                    break;
                case 4:
                    System.out.print("Enter length of rectangle: ");
                    double length = sc.nextDouble();
                    System.out.print("Enter width of rectangle: ");
                    double width = sc.nextDouble();
                    MyPackage.MyClass.areaOfRectangle(length, width);
                    break;
                case 5:
                    System.out.print("Enter start number: ");
                    int start = sc.nextInt();
                    System.out.print("Enter end number: ");
                    int end = sc.nextInt();
                    int sum = MyPackage.MyClass.addRangeOfNumbers(start, end);
                    System.out.println("Sum of numbers from " + start + " to " + end + " is: " + sum);
                    break;
                case 0:
                    System.out.println("Exiting the program.");
                    break;
            }
        }

        sc.close();
    }
}