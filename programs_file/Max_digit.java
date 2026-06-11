import java.util.*;
public class Max_digit {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        
        int num=s.nextInt();
        int max=0;
        while(num>0){
            int last_dig=num%10;
            if(last_dig>max) {
                max=last_dig;
            }
            num/=10;
        }
        System.out.println(max);
        
    }
}
