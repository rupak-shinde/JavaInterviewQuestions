public class ReverseString_03 {
    static void main() {
        // 1. Using + (Tring Concatanation ) Operatoer

      //  Scanner scanner=new Scanner(System.in);
        // System.out.println("Enter a Number");
       // String string =  scanner.toString();
        String string = "ABCD";
        String rev = "";
//        int len = string.length(); // 4
//        //string.charAt(0);
//
//        for (int i = len-1 ; i >=0 ; i--) //3 2 1 0
//        {
//            rev = rev+string.charAt(i); // DCBA
//        }
//        System.out.println("Reverse String is: " +rev);
        //2. Using Character Array
        char a[] = string.toCharArray();
        int len = a.length;
        for(int i= len-1;i>=0;i--)
        {
            rev = rev+a[i];
        }


    }
}
