import java.util.*;
public class zig_zag {
    public static void main(String[] args) {
        int[] arr1={2,4,6};
        int[] arr2={3,5,7};
        int[] ar=new int[arr1.length+arr2.length];
        int x=0;
        for(int i=0;i<arr1.length;i++) {
            ar[x++]=arr1[i];
            ar[x++]=arr2[i];
        }
        System.out.println(Arrays.toString(ar));
        
    }
}
