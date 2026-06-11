import java.util.Scanner;

public class Linear_search {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter range");
        int range=sc.nextInt();
        System.out.println("enter key");
        int key=sc.nextInt();
        int[] arr=new int[range];
        for(int i=0;i<arr.length;i++) {
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<arr.length;i++) {
            if(arr[i]==key) {
                System.out.println(key+"is found");
            }
        }
        sc.close();
    }
}
