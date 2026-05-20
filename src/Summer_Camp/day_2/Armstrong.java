import java.util.Scanner;

public class Armstrong {
    public static boolean solution(int num){
        int temp = num;
        int count = 0;
        
        // Count digits
        while(temp != 0){
            temp /= 10;
            count++;
        }
        
        temp = num;
        int result = 0; // Changed to int to match 'num'
        
        // Calculate Armstrong sum
        while (temp != 0){
            int digit = temp % 10;
            result = result + (int) Math.pow(digit, count); // Cast to int
            temp /= 10;
        }
        
        return result == num;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        
        if (solution(num)) {
            System.out.println(num + " is an Armstrong number.");
        } else {
            System.out.println(num + " is NOT an Armstrong number.");
        }
        
        sc.close(); // Good practice to close the scanner
    }
}