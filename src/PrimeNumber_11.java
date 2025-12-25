public class PrimeNumber_11 {
    // Natural Number >1
    // Which has only two factors 1 & itself

    // 19 => 1 and 19 => Prime Number
    // 28 => 1,2,4,14,28 => Not a prime number

    static void main() {
        int num = 10;
        int count = 0;
        if(num>1)
        {
            for (int i = 1; i <=num; i++) {
                if(num%i == 0)
                    count++;
            }
            if (count==2)
            {
                System.out.println("Prime Number");
            }
            else
            {
                System.out.println("Not Prime Number");
            }
        }else
        {
            System.out.println("Not Prime Number");
        }

    }
}
