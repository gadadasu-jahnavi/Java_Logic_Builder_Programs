import java.util.*;
public class pair_sum {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.println("enter size");
        int size=s.nextInt();
        System.out.println("enter target");
        int target=s.nextInt();
        int[] arr=new int[size];
        for(int i=0;i<size;i++) {
            arr[i]=s.nextInt();
        }
        for(int i=0;i<size;i++) {
            for(int j=0;j<size;j++) {
                if(arr[i]+arr[j]==target) {
                    System.out.println(arr[i]+ " "+arr[j]);

                }
            }
        }
    }
}
