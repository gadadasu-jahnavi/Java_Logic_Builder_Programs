import java.util.Scanner;

public class Large_num {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int size=s.nextInt();
        int[] arr=new int[size];
        for(int i=0;i<arr.length;i++) {
            arr[i]=s.nextInt();
        }
        int large=arr[0];
        for(int i=1;i<arr.length;i++) {
            if(arr[i]>large) {
                large=arr[i];
            }
        }
        System.out.println(large);
    }
}
