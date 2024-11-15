public class Main {
    public static <T extends Number> long toInteger(T value) {
        long integerPart = value.intValue();
        double fractionalPart = value.doubleValue() - integerPart;

        StringBuilder result = new StringBuilder();
        result.append(integerPart);

        result.append(".");
        while (fractionalPart > 0) {
            fractionalPart *= 10;
            int digit = (int) fractionalPart;
            result.append(digit);
            fractionalPart -= digit;

            if (result.length() > 5) {
                break;
            }
        }

        return Long.parseLong(result.toString().replace(".", ""));
    }

    public static void main(String[] args) {
        double doubleValue = 123.456789;
        float floatValue = 123.456f;

        System.out.println("doubleValue: " + toInteger(doubleValue));
        System.out.println("floatValue: " + toInteger(floatValue));
    }
}