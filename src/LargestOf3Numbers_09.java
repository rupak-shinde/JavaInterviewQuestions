import java.util.Scanner;

public class LargestOf3Numbers_09 {
    static void main() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter First Number: ");
        int a = scanner.nextInt();

        System.out.println("Enter Second Number: ");
        int b = scanner.nextInt();

        System.out.println("Enter Third Number: ");
        int c = scanner.nextInt();

        //  Approch 1 - Logic

//        if(a>b && a>c)
//        {
//            System.out.println(a+ " is largest number ");
//        } else  if(b>a && b>c)
//        {
//            System.out.println(b+ " is largest number ");
//        }
//        else
//        {
//            System.out.println(c+ " is largest number ");
//        }
//        // Ternary operators in java


//       int largest1 =  a>b?a:b;  // Largest of a & b
//       int largest2=c>largest1?c:largest1; // Largest of c & largest1

        int largest = c>(a>b?a:b)?c:(a>b?a:b);

        System.out.println(largest+" is Largest Number");
    }
}
