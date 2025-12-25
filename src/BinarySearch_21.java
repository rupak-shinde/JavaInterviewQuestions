import java.util.Arrays;

public class BinarySearch_21 {
    static void main() {
        int a[]={1,2,3,4,5,6,7,8,9,10}; // shoud be in stared order

        // Approch 1: Logic
      /*  int key = 100;
        int l = 0;
        int h= a.length-1;
       boolean flag = false;

        while (l<=h)
        {
        int m=(l+h)/2;

        if(a[m]==key)
        {
            System.out.println("Element Found...");
            flag=true;
            break;
        }
        if (a[m]<key)
        {
            l=m+1;

        }if(a[m]>key)
        {
            h=m-1;
        }
        }
if (flag==false)
{
    System.out.println("Element not found");
}*/
        // Approch 2: Built-in functions

        System.out.println(Arrays.binarySearch(a,8));

    }
}
