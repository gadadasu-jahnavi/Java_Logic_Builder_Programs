import java.util.*;
public class Pos_neg {
    static void positive_neg(int num) {
        if(num>0) {
            System.out.println(num+" is positive");
        }
        else if(num<0) {
            System.out.println(num+" is negtive");
        }
        else {
            System.out.println(num+" is zero");
        }
    }
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        positive_neg(n);
        s.close();
    }
}
