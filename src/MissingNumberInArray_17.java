public class MissingNumberInArray_17 {
    static void main() {

        // Array should not have duplicates
        // array no need to be sorted order
        // value should be in proper range
        int a [] = {1,2,3,4,5,7,8,9,10};

        // 1+2+4+5 =12
        // 1+2+3+4+5= 15
        // sum2-sum1=15-12=3 missing number

        int sum1 =0;
        for(int i=0;i<a.length;i++)
        {
            sum1 = sum1+a[i];
        }
        System.out.println("sum of elements in array "+sum1);

        int sum2=0;

        for (int i=1;i<=10;i++)
        {
            sum2=sum2+i;
        }
        System.out.println("sum of range of elements "+sum2);
        System.out.println("Missing number is " +(sum2-sum1));
    }
}
