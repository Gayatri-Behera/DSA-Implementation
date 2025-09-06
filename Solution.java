import java.util.*;
public class Solution
{

        public static int minFlips(int[][] mat)
        {
            int m = mat.length;
            int n = mat[0].length;
            int start = 0;
            for (int i = 0; i < m*n; ++i){
                start+=mat[i/n][i%n]<<i;
            }

            int[] dist= new int[1<<(m*n)];
            Arrays.fill(dist, Integer.MAX_VALUE);
            dist[start]=0;

            ArrayDeque<Integer> q = new ArrayDeque<>();
            q.add(start);

            while (!q.isEmpty())
            {
                int curr = q.pollFirst();
                int d = dist[curr];
                if (curr == 0) {
                    return d;
                }
                else {
                    for (int i = 0; i < m * n; ++i) {
                        int x = i / n;
                        int y = i % n;
                        int next = curr;
                        next^=1<<i;
                        if (y > 0) {
                            next ^= 1 << (i - 1);
                        }
                        if (y < n - 1) {
                            next ^= 1 << (i + 1);
                        }
                        if (x > 0) {
                            next ^= 1 << (i - n);
                        }
                        if (x < m - 1) {
                            next ^= 1 << (i + n);
                        }
                        if (d + 1 < dist[next]) {
                            dist[next] = d + 1;
                            q.add(next);
                        }
                    }
                }
            }
            return -1;
        }
        public static void main(String[] args)
        {
        int[][] mat = {{1, 1, 1}, {1, 0, 1}, {0, 0, 0}};
        System.out.println(minFlips(mat));
        }
}
