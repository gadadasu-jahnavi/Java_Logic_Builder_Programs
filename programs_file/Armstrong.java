import java.util.Scanner;

public class Armstrong {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int num=s.nextInt();
        int sum=0;
        while(num>0) {
            int rem=num%10;
            sum+=rem*rem*rem;
            num/=10;
        }
        System.out.println(sum);
    }
}
