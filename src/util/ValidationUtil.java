package util;

public class ValidationUtil {
    private ValidationUtil() {}

    public static boolean isValidAccountNumber(String accountNumber) {
        return accountNumber != null && accountNumber.matches("\\d{6,}");
    }

    public static boolean isValidName(String name) {
        return name != null && !name.trim().isEmpty();
    }

    public static boolean isValidAmount(double amount) {
        return amount > 0;
    }
}
