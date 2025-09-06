import java.util.*;
import java.util.LinkedList;

public class Goblin {
    public static void rotate(ArrayList<Integer> arr, int num) {
        if (num > arr.size()) {
            System.out.println("Enter rotation less than array length");
        } else {
            for (int i = 0; i < num; ++i) {
                int temp = arr.get(0);     //1
                for (int j = 0; j < arr.size() - 1; ++j) {   //
                    arr.set(j, arr.get(j + 1));
                }
                arr.set(arr.size() - 1, temp);
            }
        }
    }

    public static StringBuilder convertIntegerToR(int a) {  //4
        int[] nums = {1, 4, 5, 9, 10, 40, 50, 90, 100, 400, 500, 900, 1000}; //len = 13  2240-1240-240-100-140-40
        String[] letter = {"I", "IV", "V", "IX", "X", "XL", "L", "LC", "C", "CD", "D", "DM", "M"};  //MMCCXL
        StringBuilder str = new StringBuilder();
        for(int i = nums.length-1; i > 0; --i){
            while (a >= nums[i]){
                a = a - nums[i];
                str.append(letter[i]);
            }
            if(a==0){
                break;
            }
        }
        return str;
    }

    public static int RToInteger(String str){
        HashMap<Character, Integer> c = new HashMap<>();
        c.put('I', 1);
        c.put('V', 5);
        c.put('X', 10);
        c.put('L', 50);
        c.put('C', 100);
        c.put('D', 500);
        c.put('M', 1000);
        int result = 0;
        char[] k = str.toCharArray();
        int last = k[k.length-1];
        if(k.length > 1) {
            for (int i = 0; i < k.length - 1; ++i) {   //MMCCXL
                int a1 = c.get(k[i]);
                int a2 = c.get(k[i + 1]);
                if (a1 > a2) {
                    result += a1;
                } else if (a1 < a2) {
                    result += a2 - a1;
                    last = 0;
                } else {
                    result += a1;
                }
            }
            result+=last;
        }
        else {
            result=c.get(k[0]);
        }
        return result;
    }

    public int binaryToZero(int[][] arr){   //{{1,1,1}, {1,0,1}, {0,0,0}};   010, 000, 000
        Queue<Integer> queue = new LinkedList<>();
        Set<Integer> visited = new HashSet<>();
        int step = 0;
        for(int i = 0; i < arr.length; ++i){
            for(int j = 0; j < arr[i].length; ++j){
                if(arr[i][j]==1){
                    visited.add(i);
                    visited.add(j);
                    if(j!=0 && j<arr[i].length-1 && i!=0 && i<arr.length-1){
                        arr[i][j]=0;
                        arr[i-1][j]=0;
                        arr[i+1][j]=0;
                        arr[i][j-1]=0;
                        ++step;
                    }
                    else if(j==0 && i!=0 && i<arr.length-1) {
                        arr[i][j]=0;
                        arr[i][j+1]=0;
                        arr[i-1][j]=0;
                        arr[i+1][j]=0;
                        ++step;
                    }
                    else if(i==0 && j!=0 && j<arr[i].length-1){
                        arr[i][j]=0;
                        arr[i+1][j]=0;
                        arr[i][j-1]=0;
                        arr[i][j+1]=0;
                        ++step;
                    }
                    else if(i==0 && j==0){
                        arr[i][j]=0;
                        arr[i+1][j]=0;
                        arr[i][j+1]=0;
                        ++step;
                    }
                    else if(i==arr.length-1 && j==arr[i].length-1){
                        arr[i][j]=0;
                        arr[i-1][j]=0;
                        arr[i][j-1]=0;
                        ++step;
                    }
                }
            }
        }
        return step;
    }

        public static void main(String[] args){
    /*int[] arr1 = {1, 2, 3, 4, 5, 6, 7};
    ArrayList<Integer> arr2 = new ArrayList<>();
    for(int i = 0; i < arr1.length; ++i){
        arr2.add(arr1[i]);
    }
    rotate(arr2, 2);
    for(int num: arr2){
        System.out.println(num);
    }

    //------------>

    StringBuilder str1 = convertIntegerToR(2240);
    System.out.println(str1);
    int result = RToInteger("LIV");
    System.out.println(result);*/

    //--------->        //------------>
    int[][] mt = {{1,1,1}, {1,0,1}, {0,0,0}};
    }
}
