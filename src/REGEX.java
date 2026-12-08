
public class REGEX {

    public static boolean validName(String input) {
        return input.matches("^[A-Za-z]+(?: [A-Za-z]+)*$");
    }

    public static boolean validNumber(String input) {
        return input.matches("^[0-9]+(\\.[0-9]+)?$");

    }

    public static boolean validPercent(String input) {
         return input.matches("^(100|[1-9][0-9]|[0-9])$");
    }
}
