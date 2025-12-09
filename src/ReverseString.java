import java.util.Scanner;

public class ReverseString {
    static void main() {
        // 1. Using + (Tring Concatanation ) Operatoer

      //  Scanner scanner=new Scanner(System.in);
        // System.out.println("Enter a Number");
       // String string =  scanner.toString();
        String string = "ABCD";
        String rev = "";
        int len = string.length(); // 4
        //string.charAt(0);

        for (int i = len-1 ; i >=0 ; i--) //3 2 1 0
        {
            rev = rev+string.charAt(i); // DCBA
        }
        System.out.println("Reverse String is: " +rev);
    }
}
