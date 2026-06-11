import java.util.Arrays;

public class Start_end {

    static int[] Start_end_arr(int[] arr) {
        int n = arr.length;
        int temp;

        for(int i = 1; i < n; i++) {
            temp = arr[n - 1];

            for(int j = n - 1; j > i; j--) {
                arr[j] = arr[j - 1];
            }

            arr[i] = temp;
        }

        return arr;
    }

    public static void main(String[] args) {

        int[] arr = {1,2,3,4,5,6,7,8,9,10};

        System.out.println(Arrays.toString(Start_end_arr(arr)));
    }
}
