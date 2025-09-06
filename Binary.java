import java.util.ArrayList;
import java.util.Scanner;

public class Binary {
        static void isNumber(int n) {
            ArrayList<Integer> arr = new ArrayList<Integer>();
            int i =0;
            int paw=0;
            while(paw <= n){
                paw = (int)Math.pow(2,i);
                arr.add(paw);
                ++i;
            }
            int[] resArr = new int[arr.size()];
            for(i = arr.size()-1; i > 0; --i) {
                if (0 < arr.get(i) && arr.get(i) <= n) {
                    int next = n - arr.get(i);
                    n = next;
                    for (int j = 0; j < arr.size(); ++j) {
                        if (arr.contains(arr.get(i))) {
                            resArr[i] = 1;
                        } else {
                            resArr[i] = 0;
                        }
                    }
                }
            }
            for (i = 0; i < resArr.length; ++i) {
                System.out.println(resArr[i]);
            }
        }

        public static void main(String[] args) {
            Scanner obj = new Scanner(System.in);
            System.out.println("Enter the number:");
            int nm = obj.nextInt();
        /*if (isNumber(nm)) {
            System.out.println("YES");
        } else {
            System.out.println("No");
        }*/
            isNumber(nm);
        }
    }

