import java.util.Scanner;

public class Spy {
    public static void main(String[] args) {
        Scanner s =new Scanner(System.in);
        int num=s.nextInt();
        int pdt=0;
        int sum=0;
        while(num>0 ) {
            int last_dig=num%10;
            sum+=last_dig;
            pdt*=last_dig;
            num/=10;

        }
        System.out.println(sum+" "+pdt);
    }
}
