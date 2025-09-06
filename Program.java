import java.util.Scanner;

public class Program {

    static boolean isPrime(int n) {
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    static boolean isNumber(int num) {
        String str = String.valueOf(num);
        int len = str.length();
        if(len < 2){
            return false;
        }
        int temp = num;
        int[] arr = new int[num];
        arr[num-1] = num;
        for (int i = 1; i < num; ++i) {
            if (temp % i == 0) {
                arr[i] += i;
            }
        }

        long num1 = 1;
        boolean flag = true;
        for (int i = 0; i < arr.length; ++i) {
            if (isPrime(arr[i]) && (num1!=num || num1 > num)) {
                num1 *= arr[i];
            }
            if (num1 > num) {
                flag = false;
                break;
            }
        }

        return flag;
    }

    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter the number");
        int nm = obj.nextInt();
        if (isNumber(nm)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }
}
