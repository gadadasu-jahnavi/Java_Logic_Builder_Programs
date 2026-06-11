// import java.util.Scanner;

// public class pre_post_digit {
//     public static void main(String[] args) {
//         Scanner s=new Scanner(System.in);
//         System.out.println("enter num");
//         int num=s.nextInt();
//         int last_dig=num%10;
//         int first_dig=num;
//         while(num>=10) { 
//             first_dig=first_dig/10;  
//         }
//         System.out.println(first_dig+ " "+last_dig);
//         s.close();
//     }    
// }

import java.util.Scanner;

public class pre_post_digit {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        System.out.println("Enter number");

        int num = s.nextInt();

        int last_dig = num % 10;

        int first_dig = num;

        // Find first digit
        while (first_dig >= 10) {
            first_dig = first_dig / 10;
        }

        System.out.println(first_dig + " " + last_dig);

        s.close();
    }
}