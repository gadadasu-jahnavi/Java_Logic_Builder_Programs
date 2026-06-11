
import java.util.Scanner;
public class Small_ele {
    public static void main(String[] args) {
       
        Scanner s=new Scanner(System.in);
        System.out.println("enter size of array 1");
        int n1=s.nextInt();
        int[] arr1=new int[n1];
        
        for(int i=0;i<arr1.length;i++) {
            arr1[i]=s.nextInt();
        }

        for(int i=0;i<arr1.length;i++) {
            for(int j=i+1;j<arr1.length;j++) {
                if(arr1[i]>arr1[j]) {
                    int temp=arr1[i];
                    arr1[i]=arr1[j];
                    arr1[j]=temp;
                    
                }
            }
   
        }
        System.out.println(arr1[0]);
        s.close();
        
    }

}
