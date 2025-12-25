import java.util.Scanner;

public class PalindromeString_05 {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Your String: ");
        String string = scanner.next();
        String org_str= string;

        String rev = "";
        int len = string.length(); // 4
        //string.charAt(0);

        for (int i = len-1 ; i >=0 ; i--) //3 2 1 0
        {
            rev = rev+string.charAt(i); // DCBA
        }
        if(org_str.equals(rev))
        {
            System.out.println(org_str+ " Palindrome String");
        }
        else
        {
            System.out.println(org_str+ " Not Palindrome String");
        }
    }
}
