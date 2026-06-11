import java.util.Scanner;

public class Right_rotate {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int size=s.nextInt();
        int[] arr=new int[size];
        for(int i=0;i<arr.length;i++) {
            arr[i]=s.nextInt();
        }
        int last=arr[arr.length-1];
        for(int i=arr.length-1;i>0;i--) {
            arr[i]=arr[i-1];
        }
        arr[0]=last;
        for(int i=0;i<arr.length;i++) {
            System.out.println(arr[i]);
        }
    }
}
