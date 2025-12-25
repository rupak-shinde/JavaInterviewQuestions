import java.util.Scanner;

public class PalindromeNumber_04 {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a Number: ");

        int num = scanner.nextInt();
        int orig_num = num ;

        int rev = 0;
        while (num!=0) {
            rev = rev * 10 + num % 10;
            num = num / 10;
        }
        if(orig_num==rev)
        {
            System.out.println(orig_num+ " Palindrome Number");
        }
        else
        {
            System.out.println(orig_num+ " Not Palindrome Number");
        }
    }
}
