import java.util.*;
public class Sum_of_array_elements {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int size=s.nextInt();
        int[] arr=new int[size];
        for(int i=0;i<arr.length;i++) {
            arr[i]=s.nextInt();
        }
        int sum=0;
        for(int i=0;i<arr.length;i++) {
            sum+=arr[i];
        }
        System.out.println(sum);
        s.close();
    }
}
