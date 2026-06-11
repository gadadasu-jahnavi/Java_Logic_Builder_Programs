import java.util.Scanner;

public class Tables {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int num=s.nextInt();
        for(int i=0;i<=20;i++) {
            System.out.println(num*i);

        }
        s.close();
    }
}
