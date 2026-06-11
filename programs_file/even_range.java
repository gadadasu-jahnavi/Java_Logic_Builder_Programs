import java.util.*;
public class even_range {
    static void range_num(int range) {
        for(int i=0;i<=range;i++) {
            if(i%2==0) {
                System.out.print(i+" ");
            }
        }
    }
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int size=s.nextInt();
        System.out.print("Even nums are ");
        range_num(size);

    }
}
