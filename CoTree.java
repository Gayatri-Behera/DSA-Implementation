import java.util.*;

public class CoTree {
    static final int MAX_VALUE = 50;
    static boolean[] isPrime = new boolean[MAX_VALUE+1];
    static List<Integer> prime = new ArrayList<>();
    static HashMap<Integer, ArrayList<Integer>> coprimes = new HashMap<>();
    static List<Integer>[] adjList;
    static int[] nums;
    static int[] ansArr;
    static HashMap<Integer, Stack<Integer>> nodes = new HashMap<>();

    public static void main (String[] args){
        nums = new int[]{2, 3, 4, 5, 6};
        int n = nums.length;
        adjList = new ArrayList[n];
        for (int i = 0; i < n; i++) adjList[i] = new ArrayList<>();
        adjList[0].add(1); adjList[1].add(0);
        adjList[0].add(2); adjList[2].add(0);
        adjList[1].add(3); adjList[3].add(1);
        adjList[1].add(4); adjList[4].add(1);
        ansArr = new int[n];
        Arrays.fill(ansArr, -1);
        sieveprimes();
        buildPrimes();
        dfs(0, -1);

        System.out.println(Arrays.toString(ansArr));
    }

    static void sieveprimes(){
        Arrays.fill(isPrime, true);
        isPrime[0]=isPrime[1]=false;
        for(int i = 2; i <= MAX_VALUE; ++i){
            if(isPrime[i]){
                prime.add(i);
            }
            for(int j = i * i; j <= MAX_VALUE; j+=i){
                isPrime[j]=false;
            }
        }
    }

    static void buildPrimes(){
        for(int i = 1; i < MAX_VALUE; ++i){
            coprimes.putIfAbsent(i, new ArrayList<>());
            for(int j = 1; j <= MAX_VALUE; ++j){
              if(gcd(i, j)==1){
               coprimes.get(i).add(j);
              }
            }
        }
    }

    public static int gcd(int a, int b){
        int remainder = a%b;
        a = b;
        b = remainder;
        return a;
    }

    static void dfs(int node, int parent) {
        for (int prime : prime) {
            if (nums[node] % prime == 0) {
                Stack<Integer> stack = nodes.computeIfAbsent(prime, k -> new Stack<>());
                stack.push(node);
            }
        }

        for (int neighbor : adjList[node]) {
            if (neighbor != parent) {
                dfs(neighbor, node);
            }
        }

        for (int prime : prime) {
            if (nums[node] % prime == 0) {
                Stack<Integer> stack = nodes.get(prime);
                if (!stack.isEmpty()) {
                    ansArr[node] = stack.peek();
                }
                stack.pop();
            }
        }
    }
}
