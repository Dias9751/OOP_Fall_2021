import java.lang.reflect.Method;
import java.util.ArrayList;

class Printer
{
   //Write your code here
   public static < E > void printArray( E[] list)
   {
       for (int i = 0; i < list.length; i++)
       System.out.println(list[i]);
    }
}


public class Solution_of_Generics {
    public static void main( String args[] ) {
        Printer myPrinter = new Printer();
        Integer[] intArray = { 1, 2, 3 };
        String[] stringArray = {"Hello", "World"};
        myPrinter.printArray(intArray);
        myPrinter.printArray(stringArray);
        int count = 0;

        for (Method method : Printer.class.getDeclaredMethods()) {
            String name = method.getName();

            if(name.equals("printArray"))
                count++;
        }

        if(count > 1)System.out.println("Method overloading is not allowed!");
      
    }
}