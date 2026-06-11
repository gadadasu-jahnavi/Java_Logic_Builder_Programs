import java.util.Scanner;

public class Perfect_num {
    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();
        int sum=0;
        
        for(int i=1;i<num;i++) {
            if(num%i==0) {
                sum+=i;
                
            }
        }
        if(sum==num) {
            System.out.println(num+"perfect number");
        }
        else {
            System.out.println(num+"not perfect");
        }
         sc.close();
    }
}
