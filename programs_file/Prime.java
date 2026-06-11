import java.util.Scanner;

public class Prime {
    
    static boolean prime_num (int num) {
        boolean prime_yes=true;
        if(num<=1) {
            return false;
        }
        else {
            for(int i=2;i<num/2;i++) {
                if(num%i==0) {
                    return false;
                }
                return true;
            }
        }
        return prime_yes;
    }

    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        System.out.println(n+" " +Prime.prime_num(n));
        s.close();
    }
}
