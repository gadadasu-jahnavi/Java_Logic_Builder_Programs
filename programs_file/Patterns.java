
//square star
// *** 
// ***
// *** 


// public class Patterns {
//     public static void main(String[] args) {
//         for(int i=1;i<=3;i++) {
//             for(int j=1;j<=3;j++) {
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
// }



//Display 
//123
//123
//123
// public class Patterns {
//     public static void main(String[] args) {
//         for(int i=1;i<=3;i++) {
//             for(int j=1;j<=3;j++) {
//                 System.out.print(j);
//             }
//             System.out.println();
//         }
//     }
// }

//Display 
//111
//222
//333
// public class Patterns {
//     public static void main(String[] args) {
//         for(int i=1;i<=3;i++) {
//             for(int j=1;j<=3;j++) {
//                 System.out.print(i);
//             }
//             System.out.println();
//         }
//     }
// }


//Display 
//123
//456
//789
// public class Patterns {
//     public static void main(String[] args) {
//         int k=1;
//         for(int i=1;i<=3;i++) {
//             for(int j=1;j<=3;j++) {
//                 System.out.print(k);
//                 k++;
//             }
//             System.out.println();
//         }
//     }
// }


//Display 
//321
//321
//321
// public class Patterns {
//     public static void main(String[] args) {
        
//         for(int i=1;i<=3;i++) {
//             for(int j=3;j>=1;j--) {
//                 System.out.print(j);
                
//             }
//             System.out.println();
//         }
//     }
// }


//Display 
//987
//654
//321
// public class Patterns {
//     public static void main(String[] args) {
//         int k=9;
//         for(int i=1;i<=3;i++) {
//             for(int j=3;j>=1;j--) {
//                 System.out.print(k);
//                 k--;
//             }
            
//             System.out.println();
//         }
//     }
// }


//Display 
//1
//12
//123
//1234
// public class Patterns {
//     public static void main(String[] args) {
        
//         for(int i=1;i<=4;i++) {
//             for(int j=1;j<=i;j++) {
//                 System.out.print(j);
                
//             }
            
//             System.out.println();
//         }
//     }
// }




//Display 
//1
//22
//333
//4444
// public class Patterns {
//     public static void main(String[] args) {
        
//         for(int i=1;i<=4;i++) {
//             for(int j=1;j<=i;j++) {
//                 System.out.print(i);
                
//             }
            
//             System.out.println();
//         }
//     }
// }

//Display 
//1
//23
//456
//78910
// public class Patterns {
//     public static void main(String[] args) {
//         int k=1;
//         for(int i=1;i<=4;i++) {
//             for(int j=1;j<=i;j++) {
//                 System.out.print(k+" ");
//                 k++;
//             }
            
//             System.out.println();
//         }
//     }
// }


//Display 
//9
//8 7
//6 5 4
//3 2 1  0
// public class Patterns {
//     public static void main(String[] args) {
//         int k=9;
//         for(int i=1;i<=4;i++) {
//             for(int j=1;j<=i;j++) {
//                 System.out.print(k+" ");
//                 k--;
//             }
            
//             System.out.println();
//         }
//     }
// }



//Display 
// *
//2 2
//* * *
//4 4 4 4
// public class Patterns {
//     public static void main(String[] args) {
        
//         for(int i=1;i<=4;i++) {
//             for(int j=1;j<=i;j++) {
//                 if(i%2==0) {
//                     System.out.print(i+" ");
//                 }
//                 else {
//                     System.out.print("*"+" ");
//                 }
//             }
//             System.out.println();
//         }
//     }
// }



//Display 
//A
//A B
//A B C 
//A B C D
// public class Patterns {
//     public static void main(String[] args) {
        
//         for(char i='A';i<='D';i++) {
//             for(char j='A';j<=i;j++) {
//                 System.out.print(j);
//             }
//             System.out.println();
//         }
//     }
// }


//Display 
//2
//4 6
//8 10 12
//14 16 18 20
// public class Patterns {
//     public static void main(String[] args) {
//         int k=2;
//         for(int i=1;i<=4;i++) {
//             for(int j=1;j<=i;j++) {
//                 System.out.print(k+" ");
//                 k+=2;
//             }
//             System.out.println();
//         }
//     }
// }


//Display 
//A
//B B
//C C C 
//D D D D 
// public class Patterns {
//     public static void main(String[] args) {
        
//         for(char i='A';i<='D';i++) {
//             for(char j='A';j<=i;j++) {
//                 System.out.print(i);
//             }
//             System.out.println();
//         }
//     }
// }


// //  ****
// //  ***
// //  **
// //  *
// // public class Patterns {
// //     public static void main(String[] args) {
// //         for(int i=3;i>=0;i--) {
// //             for(int j=1;j<=i;j++) {
// //                 System.out.print("*");
// //             }
// //             System.out.println();
// //         }
// //     }
// // }



// //  1 2 3 4
// //  5 6 7 
// //  8 9 
// //  10
// // public class Patterns {
// //     public static void main(String[] args) {
// //         int k=1;
// //         for(int i=4;i>=0;i--) {
// //             for(int j=1;j<=i;j++) {
// //                 System.out.print(k+" ");
// //                 k++;
// //             }
// //             System.out.println();
// //         }
// //     }
// // }


// public class Patterns {
//     public static void main(String[] args) {
        
//         for(int i=1;i<=4;i++) {
//             for(int j=1;j<=4-i;j++) {
//                 System.out.print(" ");
                
//             }
//             for(int j=1;j<=(2*i)-1;j++) {
//                 System.out.print("*");
//             }
//             System.out.println();
            
//         }
//         for(int i=3;i>=1;i--) {
//             for(int j=1;j<=4-i;j++) {
//                 System.out.print(" ");
                
//             }
//             for(int j=1;j<=(2*i)-1;j++) {
//                 System.out.print("*");
//             }
//             System.out.println();
//         }
//     }
// }


public class Patterns {
    public static void main(String[] args) {
        int k=4;
        
        for(int i=1;i<=4;i++) {
            for(int j=1;j<=i;j++) {
                System.out.print(k);
                
            }
            System.out.println();
            k--;
        }
    }
}