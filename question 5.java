public class Calculator { 
   public static void main(String[] args){ 
 
       // (3*4+5*7)² 
       int answer1 = square(add(multiply(3,4), 
multiply(5,7))); 
 
       // (4+7)² + (8+3)² 
 
       int answer2 = 
add(square(add(4,7)),square(add(8,3))); 
 
       System.out.println("Answer of (3*4+5*7)² is " + 
answer1); 
       System.out.println("Answer of (4+7)² + (8+3)² is " 
+ answer2); 
   } 
 
   static int add(int a, int b){ 
       return a+b; 
   } 
   static int multiply(int a, int b){ 
       return a*b; 
   } 
   static int square(int a){ 
       return a*a; 
   } 
} 
