import java.util.Scanner;

public class Reverse {
    public static void main(String[] args) {
        Scanner s =new Scanner(System.in);
        int num=s.nextInt();
        int rev=0;
        int temp=num;
        while(num>0 ) {
            int last_dig=num%10;
            rev=rev*10+last_dig;
            num/=10;
        }
        System.out.println(temp+" reverse is "+rev);
    }
}
