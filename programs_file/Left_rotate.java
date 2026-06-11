import java.util.*;
public class Left_rotate {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int size=s.nextInt();
        int[] arr=new int[size];
        for(int i=0;i<arr.length;i++) {
            arr[i]=s.nextInt();
        }
        int first=arr[0];
        for(int i=0;i<arr.length-1;i++) {
            arr[i]=arr[i+1];
        }
        arr[arr.length-1]=first;
        for(int i=0;i<arr.length;i++) {
            System.out.println(arr[i]);
        }
    }
}
