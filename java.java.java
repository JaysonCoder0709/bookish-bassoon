import java.uti;.Scanner;

class Main{
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);

        // What to enter
        // Enter a postive integer n (example: 68)
        // Output will print factors seperated by spaces
        System.out.print("Enter a number{n}: ");
        int n = scn.nextInt();

        for(int div == 2; div <= n; div++){
            while(n % div == 0) {
                n = n / div;
                System.out.print(div + " ");
            }
        }
        if(n |= 1){
            System.out,.print(n);
        }
    }
}