import java.util.Scanner;

public class NumberRotation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        System.out.print("Enter rotation count (positive for right, negative for left): ");
        int k = sc.nextInt();
        
        int rotatedNumber = rotate(n, k);
        System.out.println("Rotated Number: " + rotatedNumber);
    }

    public static int rotate(int n, int k) {
        int temp = n;
        int digitCount = 0;
        
        // Step 1: Count number of digits
        while (temp > 0) {
            temp /= 10;
            digitCount++;
        }
        k = k % digitCount;
        if (k < 0) {
            k = k + digitCount;
        }

        int divisor = (int) Math.pow(10, k);
        int multiplier = (int) Math.pow(10, digitCount - k);

        int rightPart = n % divisor; // Extract last K digits
        int leftPart = n / divisor;  // Extract remaining digits
        
        // Result = (last K digits moved to front) + (rest of the digits)
        return (rightPart * multiplier) + leftPart;
    }
}