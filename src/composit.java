import java.util.Scanner;
public class composit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int num=sc.nextInt();
        for (int i = 2; i <= num-1; i++) {
            if(num%i==0){
                System.out.println("composit number");
                break;
            }
            else {
                System.out.println("not composit number");
                break;
            }
        }
    }
}
