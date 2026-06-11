import java.util.Scanner;
public class Count_zeroes {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int size=s.nextInt();
        int[] arr=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=s.nextInt();
        }
        int count=0;
        for(int i=0;i<arr.length;i++) {
            if(arr[i]==0) {
                count++;
            }
        }
        System.out.println("count of zeroes is "+count);
    }
}
