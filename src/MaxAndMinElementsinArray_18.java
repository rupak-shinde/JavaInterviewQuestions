public class MaxAndMinElementsinArray_18 {
    static void main() {
        int a[] = {50,30,40,20,60};
 //       int max=a[0];
//        for (int i = 1; i <a.length ; i++)
//        {
//            if(a[i]>max) // 30 > 50
//            {
//                max = a[i];
//            }
//            C

            int min = a[0];
            for (int i=1; i<a.length; i++)
            {
                if ( a[i]<min) // 100
                {
                    min=a[i];
                }
            }
        System.out.println("Minimum number in array is: " +min);
        }
    }

