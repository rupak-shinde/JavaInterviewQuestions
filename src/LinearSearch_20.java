public class LinearSearch_20 {
    static void main() {
        int a[] = {10,20,40,50,30};
        int search = 100;
        boolean flag = false;

        for (int i = 0; i < a.length; i++) {
           // System.out.println(a[i]);
            if(search==a[i])
            {
                System.out.println("Element found at:"+i);
                flag=true;
                break;
            }
        }
        if(flag==false) {
            System.out.println("Element not found");
        }
    }
}
