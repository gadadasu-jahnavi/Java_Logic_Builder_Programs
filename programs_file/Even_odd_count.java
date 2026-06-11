import java.util.*;
class Even_odd_count {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int size=s.nextInt();
        int Even_count=0,odd_count=0;
        int[] arr=new int[size];
        for(int i=0;i<arr.length;i++) {
            arr[i]=s.nextInt();
        }
        for(int i=0;i<arr.length;i++) {
            if(arr[i]%2==0) {
                Even_count++;
            }
            else {
                odd_count++;
            }
                
        }
        System.out.println("even numbers are "+ Even_count+" Odd numbes are "+odd_count);
        s.close();
    }
}