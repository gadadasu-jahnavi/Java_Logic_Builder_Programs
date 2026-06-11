import java.util.Scanner;

public class move_zeroes {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int index=0;
        int[] arr=new int[size];
        for(int i=0;i<arr.length;i++) {
            arr[i]=sc.nextInt();
        }
        int [] tem=new int[size];
        for(int i=0;i<arr.length;i++) {
            if(arr[i]!=0) {
                tem[index]=arr[i];
                index++;
            }
        }
        for(int i=0;i<tem.length;i++) {
            System.out.print(tem[i]+" ");
        }
    }
}
