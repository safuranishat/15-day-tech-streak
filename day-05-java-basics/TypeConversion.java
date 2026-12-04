
public class TypeConversion {
    public static void main(String[] args) {

        int intNum = 25;
        double convertedDouble = intNum;

        double decimalNum = 19.75;
        int convertedInteger = (int) decimalNum;

        System.out.println("Original Integer: " + intNum);
        System.out.println("Converted Double: " + convertedDouble);
        System.out.println("Original Decimal: " + decimalNum);
        System.out.println("Converted Integer: " + convertedInteger);
    }
}