import java.util.*;
public class Strong {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.println("enter");
        int num=s.nextInt();
        int sum=0;
        int temp=num;
        while(num>0) {
            int rem=num%10;
            int fact=1;
            for(int i=1;i<=rem;i++) {
                fact*=i;
            }
            sum+=fact;
            num/=10;
        }
        if(sum==temp) {
            System.out.print("strong num");
        }
        s.close();

    }
}
