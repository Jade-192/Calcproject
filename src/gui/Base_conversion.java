package gui;

public class Base_conversion {
    protected boolean isValidNumber(String input, int base) {
        if (input == null || input.isEmpty()) return false;
        String pattern;
        switch(base) {
            case 2: pattern = "[01]+"; break;
            case 8: pattern = "[0-7]+"; break;
            case 10: pattern = "[0-9]+"; break;
            case 16: pattern = "[0-9A-Fa-f]+"; break;
            default: return false;
        }
        return input.matches(pattern);
    }

    protected int toDecimal(String no, int base) {
        return Integer.parseInt(no, base);
    }

    protected String fromDecimal(int decimal, int base) {
        return switch (base) {
            case 2 -> Integer.toBinaryString(decimal);
            case 8 -> Integer.toOctalString(decimal);
            case 10 -> Integer.toString(decimal);
            case 16 -> Integer.toHexString(decimal).toUpperCase();
            default -> "";
        };
    }

    public String performOperation(String n1, String n2, int base) {
        return null;
    }
}