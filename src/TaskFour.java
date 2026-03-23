/*
Вам дан неориентированный граф. Требуется сообщить длину наименьшего простого цикла в нём, либо же сообщить, что в графе нет простого цикла.

Входные данные

В первой строке содержатся два числа n,m (2 ≤ n ≤ 2500, 1 ≤ m ≤ 5000) — количество вершин и рёбер в графе соответственно. Затем в следующих m m строках содержатся описания рёбер:Каждое ребро задаётся двумя числами a,b (1≤a,b≤n,a≠b) — в графе есть ребро между вершинами a и b.
Гарантируется, что в графе нет петель и кратных рёбер.

Выходные данные

В единственной строке выведите

−1, если в графе нет цикла, иначе выведите длину минимального простого цикла.

Примеры данных

Пример 1
Ввод    Вывод
3 3     3
1 2
2 3
1 3

Пример 2
Ввод    Вывод
6 7     3
1 6
6 4
4 2
2 5
5 6
2 3
3 5

*/
import java.util.*;

public class TaskFour {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        List<Integer>[] adj = new ArrayList[n + 1];
        for (int i = 1; i <= n; i++) {
            adj[i] = new ArrayList<>();
        }
        for (int i = 0; i < m; i++) {
            int a = scanner.nextInt();
            int b = scanner.nextInt();
            adj[a].add(b);
            adj[b].add(a);
        }
        int ans = Integer.MAX_VALUE;
        for (int start = 1; start <= n; start++) {
            int[] dist = new int[n + 1];
            int[] parent = new int[n + 1];
            Arrays.fill(dist, -1);
            dist[start] = 0;
            Queue<Integer> queue = new ArrayDeque<>();
            queue.add(start);
            while (!queue.isEmpty()) {
                int u = queue.poll();
                for (int v : adj[u]) {
                    if (dist[v] == -1) {
                        dist[v] = dist[u] + 1;
                        parent[v] = u;
                        queue.add(v);
                    } else if (v != parent[u]) {
                        // найден цикл
                        int cycleLen = dist[u] + dist[v] + 1;
                        if (cycleLen < ans) {
                            ans = cycleLen;
                        }
                    }
                }
            }
        }
        if (ans == Integer.MAX_VALUE) {
            System.out.println(-1);
        } else {
            System.out.println(ans);
        }
        scanner.close();
    }
}