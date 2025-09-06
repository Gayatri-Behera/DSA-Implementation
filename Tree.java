import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class Tree {
    static int[] ansArr;
    static HashMap<Integer, ArrayList<Integer>> edges = new HashMap<>();
    static HashMap<Integer, ArrayList<Integer>> parents = new HashMap<>();
    public static int[] coprimes(int[] nodeArr, int[][] edgeArr){
        ansArr =  new int[nodeArr.length];
        Arrays.fill(ansArr, -1);
        for(int i = 0; i < ansArr.length; ++i){
            int parent = parents.get(i).getFirst();
            if(ansArr[i]==-1 && parent!=-1){
                boolean result = (gcd(nodeArr[i], nodeArr[parent])==1);
                if(result){
                    ansArr[i]=parent;
                }
                else {
                    int proxyParent= parents.get(parent).getFirst();
                    while (result != true) {
                            if (proxyParent != -1) {
                                result = (gcd(nodeArr[i], nodeArr[proxyParent]) == 1);
                                System.out.println(result);
                                if (result) {
                                    ansArr[i] = proxyParent;
                                } else {
                                    proxyParent = parents.get(proxyParent).getFirst();
                                }
                            } else {
                                ansArr[i] = -1;
                                result=true;
                            }
                        }
                }
            }
        }
        return ansArr;
    }

    public static void storeEdges(int[][] arr){
        for(int i = 0; i < arr.length; ++i){
            int u = arr[i][0];
            int v = arr[i][1];
            edges.putIfAbsent(u, new ArrayList<>());
            edges.putIfAbsent(v, new ArrayList<>());
            edges.get(u).add(v);
            edges.get(v).add(u);
        }
    }

    public static void storeParents(HashMap<Integer, ArrayList<Integer>> e){
               parents.get(0).add(-1);
               for(int i = 0; i < edges.size(); ++i){
                   ArrayList<Integer> p = edges.get(i);
                   for(int j = 0; j < p.size(); ++j){
                       int children = p.get(j);
                       if(parents.get(children).isEmpty()) {
                           parents.get(children).add(i);
                       }
                   }
               }
    }

    public static int gcd(int a , int b){
        if(b == 0){
            return a;
        }
        else {
            return gcd(b, a%b);
        }
    }

    public static void main(String[] args){
    int[] nodeArr = {15, 16, 10, 12, 13, 16, 15};
    int[][] edgeArr =  {{0, 1}, {0, 2}, {1, 3}, {1, 4}, {2, 5}, {2, 6}};
    for(int i = 0; i < nodeArr.length; ++i){
        parents.putIfAbsent(i, new ArrayList<>());
    }
    storeEdges(edgeArr);
    storeParents(edges);
    int[] ansArr = coprimes(nodeArr, edgeArr);
    System.out.println(Arrays.toString(ansArr));

    }
}
