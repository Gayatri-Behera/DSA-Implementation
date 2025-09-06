import java.util.*;

public class MinimumFlips {
    public static int minFlips(int start, int end){
        int result = start ^ end;
        int num = result;
        int count = 0;
        while(num!=0){
            result=num&1;
            count+=result;
            num>>=1;
        }
        return count;
    }

    public static int len(int a){
        int count = 0;
        while(a!=0){
            a=a/10;
            ++count;
        }
        return count;
    }

    public static int minOfFlips(String s){   //00101111
        int flipsPattern1 = 0; // Pattern "010101..."
        int flipsPattern2 = 0; // Pattern "101010..."

        // Traverse the string and compare with both patterns
        for (int i = 0; i < s.length(); i++) {
            char currentChar = s.charAt(i);

            // Compare with "010101..." pattern
            if ((i % 2 == 0 && currentChar != '0') || (i % 2 == 1 && currentChar != '1')) {
                flipsPattern1++;
            }

            // Compare with "101010..." pattern
            if ((i % 2 == 0 && currentChar != '1') || (i % 2 == 1 && currentChar != '0')) {
                flipsPattern2++;
            }
        }

        // Return the minimum number of flips needed
        return Math.min(flipsPattern1, flipsPattern2);
    }
    public static boolean isInterleave(String s1, String s2, String s3)
    {
        if (s3.length() != s1.length() + s2.length())
        {
            return false;
        }
        boolean dp[][] = new boolean[s1.length() + 1][s2.length() + 1];
        for (int i = 0; i <= s1.length(); i++)
        {
            for (int j = 0; j <= s2.length(); j++)
            {
                if (i == 0 && j == 0)
                {
                    dp[i][j] = true;
                }
                else if (i == 0)
                {
                    dp[i][j] = dp[i][j - 1] && s2.charAt(j - 1) == s3.charAt(i + j - 1);
                }
                else if (j == 0)
                {
                    dp[i][j] = dp[i - 1][j] && s1.charAt(i - 1) == s3.charAt(i + j - 1);
                }
                else
                {
                    dp[i][j] = (dp[i - 1][j] && s1.charAt(i - 1) == s3.charAt(i + j - 1)) || (dp[i][j - 1] && s2.charAt(j - 1) == s3.charAt(i + j - 1));
                }
            }
        }
        return dp[s1.length()][s2.length()];
    }

    public static int[] createXOR(int[] arr){    //{4, 7, 9, 3, 2, 5, 6};
        int[] result = new int[arr.length];
        for(int i = 0; i < arr.length; ++i){
            int k = 0;
            for(int j = 0; j < arr.length; ++j){
                if(j==i){
                    continue;
                }
                k = k^arr[j];
            }
            result[i]=k;
        }
        return result;
    }

    public static int maxCoins(int[] nums) {
        int n = nums.length;
        int[] extendedNums = new int[n + 2];
        extendedNums[0] = extendedNums[n + 1] = 1;
        System.arraycopy(nums, 0, extendedNums, 1, n);

        int[][] dp = new int[n + 2][n + 2];

        for (int len = 2; len < n + 2; len++) {
            for (int left = 0; left < n + 2 - len; left++) {
                int right = left + len;
                for (int i = left + 1; i < right; i++) {
                    int coins = extendedNums[left] * extendedNums[i] * extendedNums[right];
                    dp[left][right] = Math.max(dp[left][right], dp[left][i] + coins + dp[i][right]);
                }
            }
        }

        // Print the DP matrix
        System.out.println("DP Matrix:");
        for (int i = 0; i < n + 2; i++) {
            for (int j = 0; j < n + 2; j++) {
                System.out.printf("%5d", dp[i][j]);
            }
            System.out.println();
        }

        return dp[0][n + 1];
    }

    public static int findMinRooms(int[][] arr) {       //{ { 1, 18 }, { 18, 23 }, { 15, 29 }, {4, 15}, {2, 11}, {5, 13} };
        int start = 0;
        int end = 0;
        int count = 1;
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int i = 0; i < arr.length; ++i) {
            start = arr[i][0];
            end = arr[i][1];
            while (!pq.isEmpty()) {
                int time = pq.poll();
                if (start < time) {
                    ++count;
                }
            }
            pq.add(end);
        }
        return count;
    }

    public static int minTime(int[] arr1, int[] arr2) {
        Arrays.sort(arr1);     //{11, 13, 15, 18, 23, 29}  arr2
        Arrays.sort(arr2);     //{1, 2, 4, 5, 15, 18}  arr1
        int count = 1;
        int i = 0;
        int j = 0;
        while (i < arr2.length && j < arr1.length) {
            if (arr1[j] <= arr2[i]) {
                ++count;
                ++j;
            } else {
                ++i;
                --count;
            }
        }
        return count;
    }

    public static int findPeakIndex(int[] nums){   //{4, 11, 5, 3, 7, 2}   2, 3, 4, 5, 7, 11
        if (nums == null || nums.length < 2) {
            throw new IllegalArgumentException("Array must contain at least two elements.");
        }

        Arrays.sort(nums);  // Step 1: Sort the array
        int minDiff = Integer.MAX_VALUE;

        // Step 2: Compare adjacent elements
        for (int i = 1; i < nums.length; i++) {
            int diff = nums[i] - nums[i - 1];
            minDiff = Math.min(minDiff, diff);
        }

        return minDiff;
    }

    public static int findNumber(int[] arr){
        if(arr.length<1){
            throw new IllegalArgumentException("Array must contain atleast two elements");
        }
        else {
            if(arr[0]<arr[1]){               //{3, 5, 7, 9, 11, 15, 17, 19}
                int diff = arr[1]-arr[0];
                for (int i = 0; i < arr.length-1; ++i){
                    if(arr[i]+diff!=arr[i+1]){
                        return arr[i]+diff;
                    }
                }
            }
            else if(arr[0]>arr[1]){            //{25, 18, 4, -3, -10, -17, -24}
                int diff = arr[0]-arr[1];
                for (int i = 0; i < arr.length-1; ++i){
                    if(arr[i]-diff!=arr[i+1]){
                        return arr[i]-diff;
                    }
                }
            }
            else {
                System.out.println();
            }
        }
        return 0;
    }

    public static boolean isInverse(int[] arr){      //[3, 4, 2, 0, 1, 5, 6}  {1, 3, 5, 7, 9}
    int[] newArr = new int[arr.length];
    for(int i = 0; i < arr.length; ++i){       //{3, 4, 2, 0, 1, 5, 6 } {-, 0, -, 1, -, 2, -, 3, -, 4 }
        if(arr[i] < arr.length) {
            newArr[arr[i]] = i;
        }
        else {
            return false;
        }
    }
    return true;
    }

    public static int[][] InverseArr(int[][] arr){
        int mid = arr[0].length/2;

            for(int i = 0; i < arr.length; ++i){
                for(int j = 0; j < mid; ++j) {
                    int temp = arr[i][j];
                    arr[i][j]=arr[i][(arr[i].length-1)-j];
                    arr[i][(arr[i].length-1)-j]=temp;
                }
            }
        return arr;
    }

    public static ArrayList<Integer> sum(ArrayList<Integer> arr1, ArrayList<Integer> arr2){
        if(arr1.isEmpty() && arr2.isEmpty()){
            return null;
        }
        if(arr1.isEmpty()){
            return arr2;
        }
        if(arr2.isEmpty()){
            return arr1;
        }
        ArrayList<Integer> arr = new ArrayList<>();    //{5, 3, 8, 4, 3, 6, 4};   {13290276}
        Stack<Integer> stack1 = new Stack<>();
        Stack<Integer> stack2 = new Stack<>();
        Stack<Integer> stack = new Stack<>();
        Stack<Integer> r = new Stack<>();
        int temp, result;
        for(int i = 0; i < arr1.size(); ++i){
            stack1.push(arr1.get(i));
        }
        for(int i = 0; i < arr2.size(); ++i){
            stack2.push(arr2.get(i));
        }
        while (!stack2.isEmpty()) {
            int sum = 0;
            if (r.isEmpty()) {
                sum = stack1.pop() + stack2.pop();
            }
            else {
                sum = stack1.pop() + stack2.pop() + r.pop();
            }
            if (len(sum) > 1) {
                while (len(sum) != 1) {
                    temp = sum % 10;
                    stack.push(temp);
                    sum = sum / 10;
                }
                r.push(sum);
            } else {
                stack.push(sum);
            }
        }
            while (!stack1.isEmpty()) {
                int sum;
                if (r.isEmpty()) {
                    sum = stack1.pop();
                }
                else {
                    sum = stack1.pop() + r.pop();
                }
                stack.push(sum);
            }
            while (!stack2.isEmpty()) {
                int sum;
                if (r.isEmpty()) {
                    sum = stack2.pop();
                }
                else {
                    sum = stack2.pop() + r.pop();
                }
                stack.push(sum);
            }
            while(!r.isEmpty() && (stack1.isEmpty() && stack2.isEmpty())){
                int sum = r.pop();
                stack.push(sum);
            }
            while(!stack.isEmpty()){
                arr.add(stack.pop());
            }
            return arr;
    }

    public static int findMax(int[] arr){
        for(int i = 0; i < arr.length; ++i){
            int count = 0;
            int mid = arr.length/2;
            for(int j = i; j < arr.length; ++j){
                if(arr[i]==arr[j]){
                    ++count;
                }
                if(count > mid){
                    return arr[j];
                }
            }
        }
        return 0;
        }

        public static int[] zeroShift(int[] arr) {   // {6, 7,0, 0, 0,  0, 2, 0, 56, 0, 4}  {6, 7, 0, 2, 1, 78, 0, 56, 0, 4}
        for(int j = 0; j < arr.length; ++j) {   //2
            int i = j;
            while (arr[i] == 0 && i < arr.length-1) {
                ++i;
            }
            if(arr[j]==0){
                arr[j]=arr[i];
                arr[i]=0;
            }
        }
            return arr;
        }

        public static int[] zeroShift(int[] arr, int start){
        int[] arr1 = new int[arr.length];
        int nonZero = 0;
        for(int i = 0; i < arr.length; ++i){
            if(arr[i]!=0){
                arr1[nonZero]=arr[i];
                ++nonZero;
            }
        }
        return arr1;
        }

        public static int countInversion(int[] arr){   //{7, 4, 9, 1, 3, 5, 0, 6, 2, 8}  //(9, 7)(8, 1)(7, 7)(6, 1)(5, 5)(4, 3)(3, 1)(2, 6)(1, 2)(0, 6)
        int index = 0;                  //                       {0, 1, 2, 3, 4, 5, 6, 7, 8, 9}
        int last = arr.length-1;
        int swap = 0;
        while(last!=0) {
            int max = Integer.MIN_VALUE;
            for (int i = 0; i <= last; ++i) {
                if (arr[i] > max) {
                    max = arr[i];  //8  9
                    index = i;    //9   2
                }
            }
                for (int i = index; i < last; ++i) {
                    arr[i] = arr[i + 1];
                    ++swap;
                }
                arr[last] = max;
                --last;
        }
        return swap;
        }

        public static int[] rightSmall(int[] arr){   //{7, 4, 9, 1, 3, 5, 0, 6, 2, 8}
        int[] count = new int[arr.length];
        for(int i = 0; i < arr.length; ++i){
            int sum = 0;
            for(int j = i+1; j < arr.length; ++j){
                  if(arr[j]<arr[i]){
                      ++sum;
                  }
              }
            count[i]=sum;
          }
        return count;
        }

        public static int[][] createSpiral(int n){
        int[][] matrix = new int[n+1][n+1];
        int z = n*n;  //90
        int first = 1;  //2
        int last = n;   //9
        int mid = 0;
        while (z>=1){
                for(int j = first; j <=n; ++j){
                    if(matrix[first][j]==0) {
                        matrix[first][j] = mid+1;
                        mid = matrix[first][j];
                        --z;
                    }
                }

                for(int k = first+1; k <= last; ++k){   //[i][k]
                    if(matrix[k][last]==0) {
                        matrix[k][last] = mid + 1;
                        mid = matrix[k][last];
                        --z;
                    }
                }

                for(int t = last-1; t >= 1; --t){
                    if(matrix[last][t]==0) {
                        matrix[last][t] = mid + 1;
                        mid = matrix[last][t];
                        --z;
                    }
                }

                for(int r=last-1; r>1; --r){
                    if(matrix[r][first]==0) {
                        matrix[r][first] = mid + 1;
                        mid = matrix[r][first];
                        --z;
                    }
                }

                first=first+1;
                last=last-1;
            }
        return matrix;
        }
        
        public static int find(ArrayList<Integer> arr, int n){
        int index = arr.size()-n;
        if(n < 1){
            throw new IndexOutOfBoundsException();
        }
        return arr.get(index);
        }

        public static int[] subArr(int[] arr, int target){
            int[] index = new int[2];
            int sum = arr[0];
            int start = 0;
            int end = 1;
            while(start < arr.length && end < arr.length){
                if(sum==target){
                    break;
                }
                else if(sum > target){
                    sum-=arr[start];
                    ++start;
                }
                else {
                    sum+=arr[end];
                    ++end;
                }
            }
            if(sum==target){
                index[0]=start+1;
                index[1]=end;
            }
            else{
                index[0]=-1;
                index[1]=-1;
            }
            return index;
        }


    public static void main(String[] args) {
        /*int k = minFlips(14, 16);
        System.out.println(k);
        int result = minOfFlips("00110");
        System.out.println(result);
        String Str1 = "aabcc", Str2 = "sbbca" , Str3 = "aasbbcbcac";
        System.out.println(isInterleave(Str1, Str2, Str3));*/
        /*int[] arr = {4, 7, 9, 3, 2, 5, 6};
        int[] newArr = createXOR(arr);
        for(int i = 0; i < newArr.length; ++i){
            System.out.print(newArr[i] + ", ");
        }
    int[] nums = {3, 1, 5, 8};
    int result = maxCoins(nums);
    System.out.println("Maximum coins: " + result);*/
    /*int[] arr1 = {1, 18, 15, 4, 2, 5};
    int[] arr2 = {18, 23, 29, 15, 11, 13};
    //int result = findMinRooms(arr);
    int result1 = minTime(arr1, arr2);
    System.out.println(result1);*/
    //int[] arr =  {1, 3, 5, 7, 9};
    /*int[][] arr = {{5, 3, 2},
                   {10, 1, 5},
                   {9, 7, 8}};
    //System.out.println(findPeakIndex(arr));
    //System.out.println(findNumber(arr));
    //System.out.println(isInverse(arr));
    int[][] newArr = InverseArr(arr);
    for(int i = 0; i < newArr.length; ++i){
        for (int j = 0; j < newArr[i].length; ++j){
            System.out.print(newArr[i][j] + " ");
        }
        System.out.println();
    }*/
    /*int[] arr1 = {7, 9, 0, 5, 9, 1, 2};
    ArrayList<Integer> a1 = new ArrayList<>();
    for(int i = 0; i < arr1.length; ++i){
        a1.add(arr1[i]);
    }
    int[] arr2 = {5, 3, 8, 4, 3, 6, 4};
    ArrayList<Integer> a2 = new ArrayList<>();
    for(int j = 0; j < arr2.length; ++j){
        a2.add(arr2[j]);
    }
    ArrayList<Integer> arr = sum(a1, a2);
    for(int i = 0; i < arr.size(); ++i){
        System.out.println(arr.get(i));
    }*/
    //int[] arr = {5, 1, 1, 1, 1, 1, 4, 9, 1, 0, 1, -2};
    //System.out.println(findMax(arr));
    /*int[] arr =  {6, 7, 0, 2, 1, 78, 0, 56, 0, 4};
    int[] result = zeroShift(arr, 0);
    for(int i = 0; i < result.length; ++i){
        System.out.println(result[i]);
    }
    }*/
   /* int[] arr = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};
    int[] arr1 = rightSmall(arr);
    //System.out.println(countInversion(arr));
    for(int k = 0; k < arr.length; ++k){
        System.out.println(arr1[k]);
    }*/
    /*int[][] mat = createSpiral(5);
    for(int i = 1; i < mat.length; ++i){
        for(int j = 1; j < mat[i].length; ++j){
            System.out.print(mat[i][j] + " ");
        }
        System.out.println();
    }*/
    /*ArrayList<Integer> arr1 = new ArrayList<>();
    arr1.add(8);
    arr1.add(6);
    System.out.println(find(arr1, 1));*/
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[] index = subArr(arr, 15);
        for(int i = 0; i < index.length; ++i){
            System.out.println(index[i]);
        }
}
}
