import java.util.HashSet;

public class DuplicateElementsinArray_19 {
    static void main() {
        String arr[] = {"Java", "C", "c++", "Python", ""};

        // Approch1
//        boolean flag = false;
//        for(int i = 0; i<arr.length;i++)
//        {
//            for (int j = i+1; j <arr.length ; j++)
//            {
//            if(arr[i]==arr[j])
//            {
//                System.out.println("Found Duplicate Element" +arr[i]);
//                flag = true;
//            }
//            }
//        }
//        if(flag==false)
//        {
//            System.out.println("Duplicate Element Not Found");
//        }
        // approch 2
        HashSet<String> langs = new HashSet();

//        System.out.println( langs.add("Java"));
//        System.out.println( langs.add("Python"));
//        System.out.println( langs.add("Java"));


        boolean flag = false;

        for (String i:arr) {
            boolean flags = false;
            if (langs.add(i) == false) {
                System.out.println("Found Duplicate Elements: " + i);
                flag = true;
            }
        }
        if (flag == false)
        {
            System.out.println("Not Found duplicate");
        }

    }
}
