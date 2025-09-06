import java.util.Scanner;

public class Min_Max {
    static void isString(String str) {
        char[] a = str.toCharArray();
        int[] num = new int[str.length()];
        for(int i=0; i < str.length(); ++i) {
            int count = 0;
            for (int j = 0; j < str.length(); ++j) {
                if (a[i] == a[j]) {
                    ++count;
                    num[i] = count;
                }
            }
        }
        int mx=0, mn=0; char ch1='a'; char ch2='a';
        for(int k = 0; k < num.length-1; ++k){
            if(num[k]>num[k+1]){
                mx = num[k];
                ch1=a[k];
            }
            if(num[k]<num[k+1]) {
                mn = num[k];
                ch2=a[k];
            }
        }
        System.out.println("Max: "+ mx + ch1 + "Min: " + mn + ch2);
    }


    public static void main(String[] args) {
        String str;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string:");
        str=sc.nextLine();
        isString(str);
    }
}
