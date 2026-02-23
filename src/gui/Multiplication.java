package gui;

public class Multiplication extends Base_conversion implements Operations {

    @Override
    public String calculate(String no1, String no2, int base) {

        if (!isValidNumber(no1, base) || !isValidNumber(no2, base)) {
            throw new IllegalArgumentException("Invalid input for base " + base);
        }

        int dec1 = toDecimal(no1, base);
        int dec2 = toDecimal(no2, base);

        int result = dec1 * dec2;

        return fromDecimal(result, base);
    }

    @Override
    public String performOperation(String n1, String n2, int base) {
        return calculate(n1, n2, base);
    }

    @Override
    public String getOperation_name() {
        return "Multiplication";
    }
}
