package Methods;

public class PrimeNumber {
    public static void main(String[] args) {
        int n =29;
        int count =0;
        for(int i=1;i<=n;i++){
            if(n % i ==0) {
                count++;
            }
        }if (count == 2) {
            System.out.println(n + "prime number");
        }else {
            System.out.println(n + "not a prime number");
        }
    }
}
