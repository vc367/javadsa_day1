public class Swap {
   public static void main(Atring[] args){
    System.out.println("before swaping( with 3 variables): a = " + a + ", b = " + b);
    int temp = a; 
    a = b;
    b = temp;
    System.out.println("After swapping(with 3 variables): a = " + a + ", b = " + b);
    a = 12;
    b = 20;
    System.out.println("before swaping(with 3 variables): a = " + a + ", b = " + b);
    a=a+b;
    b=a-b;
    a=a-b;
    System.out.println("After swapping(without 3variables): a = " + a + ", b = " + b);
   }
}
