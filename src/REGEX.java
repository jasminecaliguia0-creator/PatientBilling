
public class REGEX {

    public static boolean validName(String input) {
        //accepts names in English letters with one or more words separated by a single space.
        return input.matches("^[A-Za-z]+(?: [A-Za-z]+)*$");
    }

    public static boolean validNumber(String input) {
        //accepts whole numbers or decimals that only containns digits on both sides of the dot.
        return input.matches("^[0-9]+\\.[0-9]{2}$");// Updated - accepts 2 digit after decimal point

    }

    public static boolean validPercent(String input) {
        //acceptsa whole number from 0 to 100.
         return input.matches("^(100|[1-9][0-9]|[0-9])$");
    }
}
