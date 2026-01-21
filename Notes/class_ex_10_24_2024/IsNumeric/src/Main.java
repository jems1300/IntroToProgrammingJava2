public class Main {
    public static void main(String[] args) {
        System.out.println(isNumeric("10."));

    }

    public static boolean isNumeric(String value) {
        return value.matches("[-+]?\\d+[.]\\d*");
        //This checks if it is indeed a numeric value, but it is limited since it'll say false for double
        //The question mark indicates that the negative might be there, might not.
    }
}

//Let's use a different method instead
//        try {
//            Double.parseDouble(value);
//            return true;
//        }
//        catch (NumberFormatException e) {
//            return false;
//        }
//    }
//}