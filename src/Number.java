import java.util.Scanner;

public class Number {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter your name");
        int n=sc.nextInt();
        for (int i=1;i<=n;i++) {
            if(i%2==0){
                System.out.println(i+"even number");
            }
            else {
                System.out.println(i+"odd number");
            }
        }
    }
}
