
// import java.util.*;
// class Unique_ele {
//     public static void main(String[] args) {
        
//         Scanner s=new Scanner(System.in);
//         int size=s.nextInt();
//         int[] arr=new int[size];
//         for(int i=0;i<arr.length;i++) {
//             arr[i]=s.nextInt();
//         }
//         for(int j=0;j<arr.length;j++) {
//             int count=0;
//             for(int l=0;l<arr.length;l++) {
//                 if(arr[j]==arr[l]) {
//                     count++;
//                 }
//             }
//             if(count == 1) {
//                 System.out.println(arr[j]);
//             }
//         }  
//     s.close();
//     }
// }

// import java.util.*;
// public class UniqueElements {
//     public static void main(String[] args) {
//         Scanner s= new Scanner(System.in);
//         int size=s.nextInt();
//         int[] arr = new int[size];
//         for(int i=0;i<arr.length;i++) {
//             arr[i]=s.nextInt();
//         }
//         for (int i = 0; i < arr.length; i++) {

//             int count = 0;

//             for (int j = 0; j < arr.length; j++) {

//                 if (arr[i] == arr[j]) {
//                     count++;
//                 }
//             }

//             // Print element if it appears only once
//             if (count == 1) {
//                 System.out.print(arr[i] + " ");
//             }
//         }
//         s.close();
//     }
// }
import java.util.*;

public class UniqueElements {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        int size = s.nextInt();

        int[] arr = new int[size];

        // Input array elements
        for (int i = 0; i < arr.length; i++) {
            arr[i] = s.nextInt();
        }

        System.out.println("Unique elements are:");

        for (int i = 0; i < arr.length; i++) {

            int count = 0;

            for (int j = 0; j < arr.length; j++) {

                if (arr[i] == arr[j]) {
                    count++;
                }
            }

            // Element appears only once
            if (count == 1) {
                System.out.print(arr[i] + " ");
            }
        }

        s.close();
    }
}

