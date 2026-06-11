import java.util.Scanner;

class Great_small {
    public static void main(String[] args) {
       
        Scanner s=new Scanner(System.in);
        System.out.println("enter size of array");
        int n=s.nextInt();
        int[] arrElements=new int[n];
        
        for(int i=0;i<arrElements.length;i++) {
            arrElements[i]=s.nextInt();
        } 
        int great_ele=arrElements[0];
        int small_ele=arrElements[0];
        for(int i=1;i<arrElements.length;i++) {
            if(arrElements[i]>great_ele ) {
                great_ele=arrElements[i];
                
            }
            
            else if(arrElements[i]<small_ele) {
                small_ele=arrElements[i];
                
            }
            
        }
        System.out.println(small_ele+","+great_ele);
    }
}