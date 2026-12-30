import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            
            int largest=0;
            int second=0;
            
            for(int i=0;i<n;i++){
                if(a[i]>largest){
                    second=largest;
                    largest=a[i];
                }else if(a[i]>second && a[i]!=largest){
                    second=a[i];
                }
            }
            System.out.println(largest+second);
            t--;
            
        }
    }
}
