public class FactorialNumber_13 {
// 5! = 1*2*3*4*5 = 120
    static void main() {
        int num =  5;
        long factorial = 1;

//        for (int i = 1; i <=num; i++)
//        {
//            factorial=factorial*i;
//            // 1*2*3*4*5 = 120
//            // 1*1=1+ 2*1=2+ 2*3=6+ 6*4= 24+ 24*5= 120
//        }
        for (int i = num; i >=1 ; i--)
        {
            factorial=factorial*i;

        }
        System.out.println("Factorial of Number is: " +factorial);
    }
}
