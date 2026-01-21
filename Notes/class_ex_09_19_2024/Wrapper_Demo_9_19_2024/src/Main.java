public class Main {
    public static void main(String[] args) {
        int num = 10; //<-- This is primitive data type
        Integer number = Integer.valueOf(num); //<-- This is going to wrap the object and create a reference

        Integer number2 = 50; //<-- example of Autoboxing
        int num2 = number2.intValue(); //<-- Converts it into a int datatype, but creates unnecessary unboxing

        Integer number3 = new Integer("100"); //<-- Strings can also be used to store numeric values

        //Constructing objects using of the Value method
        Integer x1 = new Integer(32);
        Integer x2 = new Integer("32");
        Integer x3 = Integer.valueOf(32);
        Integer x4 = Integer.valueOf("32");
        //I have 4 references, but I only have 3 objects.

        if (x1 == x2)
            System.out.println("x1 and x2 are shared");
        if (x1 == x3)
            System.out.println("x1 and x3 are shared");
        if (x1 == x4)
            System.out.println("x1 and x4 are shared");
        if (x2 == x3)
            System.out.println("x2 and x3 are shared");
        if (x2 == x4)
            System.out.println("x2 and x4 are shared");
        if (x3 == x4)
            System.out.println("x3 and x4 are shared");

        System.out.println(Integer.MAX_VALUE);
        System.out.println(Integer.MIN_VALUE);
        System.out.println(Double.MAX_VALUE);
        System.out.println(Double.MIN_VALUE);

        System.out.println(Double.valueOf(12.4).intValue()); //<-- See what the issue is

        System.out.println(Double.valueOf(12.4).compareTo(Double.valueOf(12.3)));
        System.out.println(Double.valueOf(12.3).compareTo(Double.valueOf(12.4)));
        System.out.println(Double.valueOf(12.3).compareTo(Double.valueOf(12.3)));

        System.out.println(Integer.parseInt("11") + 4);
        //It will convert the string value into a numeric value, which means you can manipulate it
        System.out.println(Integer.parseInt("11", 2));

        //%X format specifier may be used to convert from decimal to hexadecimal
        System.out.printf("%X", 26);

        //Concerning just wrapper classes in general above
        /* Take existing classes and develop new classes (Taking existing codebase, and then using that to make
        specialized code built on top of that)
         */

       //Automatic Conversion between Primitive Types and Wrapper Classes
       //Converting from primitive value to an object is called boxing
       //Vice versa is unboxing (object -> primitive value)
    }
}