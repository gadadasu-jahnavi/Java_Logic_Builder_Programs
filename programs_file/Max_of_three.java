import java.util.*;
public class Max_of_three {
    static int Max_of_three_no(int a,int b,int c ) {
        int max=(a>b)?((a>c)?a:c):((b>c)?b:c);
        return max;
    }
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int n1=s.nextInt();
        int n2=s.nextInt();
        int n3=s.nextInt();
        System.out.println(Max_of_three_no(n1, n2, n3));
        s.close();
    }
}
