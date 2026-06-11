import java.util.*;

public class Max_repeated {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        int size = s.nextInt();

        int[] arr = new int[size];

        // Input array elements
        for (int i = 0; i < arr.length; i++) {
            arr[i] = s.nextInt();
        }

        int max_count=0;
        int repeated_ele=arr[0];

        for (int i = 0; i < arr.length; i++) {

            int count = 0;

            for (int j = 0; j < arr.length; j++) {

                if (arr[i] == arr[j]) {
                    count++;
                }
            }
            if(count>max_count) {
                max_count=count;
                repeated_ele=arr[i];
            }
        }
        System.out.println(repeated_ele);

    }
}
