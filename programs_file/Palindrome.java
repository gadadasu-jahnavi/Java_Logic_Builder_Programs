
import java.util.Scanner;
public class Palindrome {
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
        if(temp==rev) {
            System.out.println(temp+" is palindrome ");
        }
        else {
            System.out.println(temp+" is not palindrome ");
        }
        
        s.close();
    }
}

