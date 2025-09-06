import java.util.*;
import java.util.LinkedList;

public class Example {
    static int count = 0, val = 0;;
    public void candy(String[] arr, int[] rank){
        if(arr.length!=rank.length){
            System.out.println("The length of both the arrays must be similar");
        }
        int len = arr.length;
        int[] candies = new int[len];
        Arrays.fill(candies, 1);
        boolean hasSwapped = true;
        while(hasSwapped) {
            hasSwapped = false;
            for (int i = 0; i < len - 1; ++i) {    //{4, 3, 2, 1};  {4, 3, 2, 1}   //1, 2, 6, 5, 4, 3, 1
                if (rank[i] > rank[i + 1] && candies[i]==candies[i+1]) {
                    candies[i] += 1;
                    hasSwapped=true;
                } else if (rank[i] < rank[i + 1]) {
                    candies[i + 1] += 1;
                    hasSwapped=true;
                }
            }
        }
        int r = 0;
        for (int j : candies){
            r += j;
        }
        System.out.println(r);
    }

    public void findCandies(String[] arr, int[] rank){
        if(arr.length!=rank.length){
            System.out.println("The length of both the arrays must be similar");
        }
        int len = arr.length;
        int[] candies = new int[len];
        Arrays.fill(candies, 1);
        int mid = (len)/2;
        boolean result = true;
        while (result){
            result=false;
        for(int i = mid-1; i > 0; --i) {
            if (rank[i] > rank[i - 1] && candies[i] == candies[i - 1]) {
                candies[i] += 1;
                result=true;
            }
        }
        for(int i = mid; i < len-1; ++i){
            if(rank[i] > rank[i+1] && candies[i]==candies[i+1]){
                candies[i]+=1;
                result=true;
            }
        }
        }
        for(int i : candies){
            System.out.println(i);
        }
    }

    public boolean findRect(int[][] arr){
        boolean result = false;
        if(arr.length==0 || arr.length==1){
            System.out.println("The matrix has less element to be compared");
        }
        HashMap<Integer, ArrayList<Integer>> index = new HashMap<>();
        for(int i = 0; i < arr.length; ++i) {
            for (int j = 0; j < arr[i].length - 1; ++j) {
                for (int k = j + 1; k < arr[i].length; k++) {
                    if (arr[i][j] == 1 && arr[i][k] == 1) {
                        // Check if this pair has been seen in previous rows
                        if (index.containsKey(j) && index.get(j).contains(k)) {
                            count++;
                            result=true;
                            return result;
                        }
                        // Add the pair to the map
                        index.computeIfAbsent(j, x -> new ArrayList<>()).add(k);
                        index.computeIfAbsent(k, x -> new ArrayList<>()).add(j);
                    }
                }
            }
        }
        return result;
        }

        public void digitalDigit(){
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter a number");
            int num = sc.nextInt();
            while (num!=-1){
                sc = new Scanner(System.in);
                num = sc.nextInt();
            }
            switch (num){
                case 0:
                    System.out.println("-\n| |\n|_|");
                    break;
                case 1:
                    System.out.println("|\n|");
                    break;
                case 2:
                    System.out.println("-\n_|\n|_");
                    break;
                case 3:
                    System.out.println("-\n_|\n_|");
                    break;
                case 4:
                    System.out.println("|_|\n  |");
                    break;
                case 5:
                    System.out.println("|-\n-|\n_");
                    break;
                case 6:
                    System.out.println("|-\n-|\n|_");
                    break;
                case 7:
                    System.out.println("-|\n |");
                    break;
                case 8:
                    System.out.println(" _ \n|_|\n|_|");   //" _ \n|_|\n|_|");
                    break;
                case 9:
                    System.out.println("|-|\n -|\n_");

            }
        }

    public int minNoLight(int[] lightArr, int lightPow) {
        int n = lightArr.length;   //{1, 1, 0, 1, 0}  5
        int count = 0;
        int i = 0;  //4

        while (i < n) {
            int current = -1;
            int lft = Math.max(0, i - lightPow + 1);   //0  2
            int rgt = Math.min(n - 1, i + lightPow - 1);  //4  4

            for (int l = rgt; l >= lft; l--) {
                if (lightArr[l] == 1) {
                    count++;      //2
                    i = l + lightPow; //4
                    current = 1;      //1
                    break;
                }
            }

            if (current == -1) {
                return -1;
            }
        }
        return count;
    }

    public boolean evenOrder(int[] arr){
            // Create a frequency map to count occurrences of each number
            Map<Integer, Integer> freqMap = new HashMap<>();
            for (int num : arr) {
                freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
            }

            // If there's an odd number of zeros, return false
            if (freqMap.getOrDefault(0, 0) % 2 != 0) {
                return false;
            }

            // Sort the keys by their absolute values
            List<Integer> keys = new ArrayList<>(freqMap.keySet());
            keys.sort(Comparator.comparingInt(Math::abs));

            // Try to pair each number with its double
            for (int key : keys) {
                if (freqMap.get(key) > freqMap.getOrDefault(key * 2, 0)) {
                    return false;
                }
                freqMap.put(key * 2, freqMap.getOrDefault(key * 2, 0) - freqMap.get(key));
            }

            return true;
        }
        
        public void doubleArray(int[] arr){
            if(arr.length==0 || arr.length==1 || arr.length%2!=0){
                System.out.println("The array is not doubled array");
            }
            boolean result = true;
            ArrayList<Integer> result1 = new ArrayList<>();
            Map<Integer, Integer> data = new HashMap<>();
            for(int num : arr){
            data.put(num, data.getOrDefault(num, 0)+1);
            }
            if(data.getOrDefault(0, 0)%2!=0){
                result=false;
            }

            List<Integer> result2 = new ArrayList<Integer>(data.keySet());
            result2.sort(Comparator.comparingInt(Math::abs));

            for (int i = 0; i < result2.size()/2; ++i){   //1, 3, 4, 2, 6, 8   1, 2,3,4,6,8  [4, 2, 0, 1]  0124
                    if (result && result2.contains(2*result2.get(i)) && data.getOrDefault(2*result2.get(i), 0).equals(data.get(result2.get(i)))) {
                        result1.add(result2.get(i));
                    }
                    else {
                        result=false;
                        break;
                    }
                }
            if(result){
                    System.out.println(result1);
            }
            else {
                System.out.println("The result are not produced");
            }
        }

        public void rangeSum(int[] arr, int left, int right){  //{1, 2, 3, 4, 5, 6, 7}
        int l = 0, r = 0;
        HashMap<Integer, ArrayList<Integer>> newArr = new HashMap<>();
        for(int i =0; i < arr.length; ++i){
            int sum = 0;
            for(int j =i; j < arr.length; ++j){
               l = i;
               r = j;
               sum+=arr[j];
               if(sum >= left && sum <=right){
                   newArr.putIfAbsent(i, new ArrayList<>());
                   newArr.get(i).add(j);
                   System.out.println("[" + l + " , " + r + "]");
               }
            }
        }
        System.out.println(newArr.size());
        }

    public static void main(String[] args) {
        String[] children = {"A", "B", "C", "D", "E", "F", "G"};
        //int[] rank = {4, 3, 2, 1};
        int[] rank = {4, -2, 2, -4};
        int[] num = {11, 12, 13, 14, 15, 16, 17};
        int[] light = {1, 1, 0, 1, 1};
        int r = 3;
        int[][] max = {{1, 0, 0, 1, 0},
                       {1, 0, 1, 0, 1},
                       {0, 0, 0, 1, 0},
                       {1, 0, 1, 1, 1}};
        Example g = new Example();
        /*g.candy(children, rank);
        g.findCandies(children, rank);
        boolean result = g.findRect(max);
        System.out.println(result);
        System.out.println(count);
        g.digitalDigit();
        System.out.println("The number of lights is: " + g.minNoLight(light, r));*/
        //System.out.println(g.evenOrder(rank));
        //g.doubleArray(num);
        g.rangeSum(num, 9, 10);
    }
}
