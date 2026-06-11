import java.util.Scanner;

public class Copy_arr_ele {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int size=s.nextInt();
        int[] arr1=new int[size];
        int[] arr2=new int[size];
        for(int i=0;i<arr1.length;i++) {
            arr1[i]=s.nextInt();
        }
        for(int i=0;i<arr1.length;i++) {
            arr2[i]=arr1[i];
            System.out.print(arr2[i]+" ");
        }
        
    }
}
