package Methods;

public class ArmstrongNumber {

    public static int count(int n) {
        int count = 0;

        while (n > 0) {
            count++;
            n = n / 10;
        }

        return count;
    }

    public static boolean isArmstrong(int n) {
        int original = n;
        int sum = 0;
        int d = count(n);

        while (n > 0) {
            int rem = n % 10;
            sum = sum + (int) Math.pow(rem, d);
            n = n / 10;
        }

        return sum == original;
    }

    public static void main(String[] args) {

        int num = 153;

        if (isArmstrong(num)) {
            System.out.println(num + " is an Armstrong Number");
        } else {
            System.out.println(num + " is not an Armstrong Number");
        }
    }
}
