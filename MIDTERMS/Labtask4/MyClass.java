package MyPackage;
 
public class MyClass {
 
    public static double celciusToFahrenheit(double celsius) {
        return (celsius * 1.8) + 32;
    }
 
    public static String isEven(int number) {
        if (number % 2 == 0) {
            return "Even ";
        } else {
            return "Odd ";
        }
    }
 
    public static void inchesToCentimeters(double inches) {
        double cm = inches * 2.4;
        System.out.println(inches + " inches = " + cm + " cm");
    }
 
    public static void areaOfRectangle(double length, double width) {
        double area = length * width;
        System.out.println("Area of rectangle: " + area);
    }
 
    public static int addRangeOfNumbers(int start, int end) {
        if (start > end){
            return 0;
        }
        return start + addRangeOfNumbers(start + 1, end);
        }
    }
 
 
 
 