import java.util.Scanner;
public class Largest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        long n=sc.nextLong();
        int largest=0;
        while(n>0){
            int digit=(int)(n%10);
            if (digit>largest) {
                largest=digit;
            }
            n=n/10;
        }
        System.out.println("Largest digit:"+largest);
    }
}