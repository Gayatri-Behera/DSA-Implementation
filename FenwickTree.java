public class FenwickTree {
    public static int[] add(int[] arr, int[] num, int a){
        num[0]=arr[0];
        int i = 1;
        while(num[num.length-1]==0){
                int sum = num[i - 1] + arr[i];
                num[i] = sum;
                ++i;
            }
        return num;
    }

    public static void query(int[] arr, int sum){
        for(int i = 0; i < arr.length; ++i){
            if(arr[i]==sum){
                System.out.println("index is: " + i);
            }
            break;
        }
    }
    public static void update(int[] arr1, int[] arr2, int index, int newValue){
        if(index > arr1.length || index < 0){
            System.out.println("Index out of bound");
        }
        arr1[index]=newValue;
        int i = index;
        while(i < arr2.length){
            int sum = arr2[i - 1] + arr1[i];
            arr2[i] = sum;
            ++i;
        }
    }
    public static void rangeQuery(int[] arr, int start, int end){
         int range = arr[end]-arr[start]+1;
         System.out.println("The range sum is: " + arr[end] + " " + range);
    }
    public static void main(String[] args){
        int[] arr= {1, 3, 6, 9, 4};
        int[] num = new int[5];
        int[] sum = add(arr, num, 1);
        update(arr, sum, 4, 2);
        for(int i : sum){
            System.out.println(i);
        }
        rangeQuery(num, 0, 3 );
    }
}
