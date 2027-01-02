import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        while (t-- > 0) {
            int X = scanner.nextInt();
            int Y = scanner.nextInt();
            
            int totalAmount = 0;
                
            if (Y <= X) {
                totalAmount = Y;
            } else {
                int extraChocolates = Y - X;
                totalAmount = X + (extraChocolates * 2);
            }
                
            System.out.println(totalAmount);
        
        }
    }
}
