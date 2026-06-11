import java.util.Scanner;

public class sum_elements {
    public static void main(String[] args) {
        int sum=0;
        Scanner s=new Scanner(System.in);
        System.out.println("enter size of array");
        int n=s.nextInt();
        int[] arrElements=new int[n];
        for(int i=0;i<arrElements.length;i++) {
            arrElements[i]=s.nextInt();
        }
        for(int j: arrElements) {
            sum+=j;
            
        }
        System.out.println(sum);
    }
}
