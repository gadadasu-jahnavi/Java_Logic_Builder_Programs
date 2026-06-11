import java.util.Arrays;
import java.util.Scanner;

public class Merge_arrays {
    public static void main(String[] args) {
       
        Scanner s=new Scanner(System.in);
        System.out.println("enter size of array 1");
        int n1=s.nextInt();
        int[] arr1=new int[n1];
        
        for(int i=0;i<arr1.length;i++) {
            arr1[i]=s.nextInt();
        }
        System.out.println("enter size of array 2");
        int n2=s.nextInt();
        int[] arr2=new int[n2];
        
        for(int i=0;i<arr1.length;i++) {
            arr2[i]=s.nextInt();
        }
    
        int[] merged_arr=new int[arr1.length+arr2.length];
        for(int i=0;i<arr1.length;i++) {
            merged_arr[i]=arr1[i];

        }
        for(int i=0;i<arr2.length;i++) {
            
            merged_arr[arr1.length+i]=arr2[i];
        }
        System.out.println(Arrays.toString(merged_arr));
    }

}
