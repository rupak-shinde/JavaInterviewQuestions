import java.util.Scanner;

public class ReverseNumber_02 {
    static void main() {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter a Number");
      // int rev = 0;
        int num = scanner.nextInt(); // 1234

//        // 1. Using Algorithum
        // int rev = 0;
//        while (num!=0){
//            rev=rev*10+num%10;
//            num=num/10;

        // Suing StringBuffer
//StringBuffer stringBuffer = new StringBuffer(String.valueOf(num));
//StringBuffer rev = stringBuffer.reverse();

        // Using String builder Class
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(num);
        StringBuilder rev =  stringBuilder.reverse();

        System.out.println("Reverse Number is: " +rev);
    }
}
