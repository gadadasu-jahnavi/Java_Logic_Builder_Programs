import java.util.*;
public class Second_large {
    public static void main(String[] args) {
       
        Scanner s=new Scanner(System.in);
        System.out.println("enter size of array");
        int n=s.nextInt();
        int[] arrElements=new int[n];
        
        for(int i=0;i<arrElements.length;i++) {
            arrElements[i]=s.nextInt();
        } 
        int great_ele=Integer.MIN_VALUE;
        int second_large=Integer.MIN_VALUE;
        for(int i=1;i<arrElements.length;i++) {
            if(arrElements[i]>great_ele ) {
                great_ele=arrElements[i];
                second_large=great_ele;   
            }
            else if(arrElements[i]>second_large && second_large!=great_ele) {
                second_large=arrElements[i];
            }
        }
        System.out.println(second_large);
    }
}