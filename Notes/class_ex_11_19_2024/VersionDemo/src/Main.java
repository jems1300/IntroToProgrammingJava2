public class Main {
    public static void main(String[] args) {
        printMessage(5);
        System.out.println(calcFact(5));
        System.out.println(calcFib(30));
        System.out.println(isPalindrome("radar", "radar".length() / 2 - 1));
    }

    public static void printMessage(int count) {
        if (count > 0) {
            System.out.println("Hello World");
            printMessage(count - 1);
        }
    }

    public static int calcFact(int n) {
        if (n == 0) {
            return 1;
        }
        else {
            return n * calcFact(n-1);
        }
    }

    public static int calcFib(int n) {
        if (n == 0 || n == 1) {
            return n;
        }
        else {
            return calcFib(n - 1) + calcFib(n - 2);
        }
    }

    public static boolean isPalindrome(String word, int n) {
        if (n < 0) {
            return true;
        }

        char startChar = word.charAt(n);
        char endChar = word.charAt(word.length() - n - 1);

        if (startChar != endChar) {
            return false;
        }
        else {
            return isPalindrome(word, n-1);
        }
    }
}


//Hello Using Recursion