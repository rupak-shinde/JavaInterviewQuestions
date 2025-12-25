public class CheckArraysEquals_16 {
    public static void main(String[] args) {       // FIXED main method
        int a1[] = {1, 2, 3, 4, 5};
        int a2[] = {1, 2, 3, 9, 5};
//        boolean status = Arrays.equals(a1,a2);
//        if(status==true){
//            System.out.println("Arrays are equaal");
//        }else
//        {
//            System.out.println("Arrays are not equaal");
//        }

        boolean status = true;
        if (a1.length == a2.length)
        {
            // compare
            for (int i = 0; i < a1.length; i++)
            {
                if (a1[i] != a2[i])
                {
                    status = false;
                    break;     // FIXED → stop after mismatch
                }
            }
        } else
        {
            status = false;
        }

        if (status == true) {
            System.out.println("Arrays are equal");
        } else {
            System.out.println("Arrays are not equal");
        }

    }
}
