import java.util.Scanner;

public class prime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number");
        int n = sc.nextInt();
        boolean flag = true;
        for (int i = 2; i <= n; i++) {
            if (n % i == 0) {
                flag = false;
                break;
            }
        }
        if (n==1) {
            System.out.println("not composit number and not a prime number");
        }
        else if (flag==false) {
            System.out.println("composit number");
        }
        else {
            System.out.println("prime number");
        }
    }
}
