import java.util.Scanner;

public class Swap {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int num1=s.nextInt();
        int num2=s.nextInt();
        num1=num1+num2;// num1 has total value of 2 numbers(3+2=5)
        num2=num1-num2;//total-second number (b-> 5-2=3)
        num1=num1-num2;//5-3=2 now 2 is in a
        System.out.println(num1+" "+num2);
        s.close();
    }

}
