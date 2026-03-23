/*Следующее:

Девочка Аня пожелала на Новый год себе шахматную доску размера n×n. И благодаря новогоднему чуду ее желание сбылось, да и дополнительно она получила k фигур шахматных слонов.

Аня не первый год занимается математикой, поэтому ее заинтересовал вопрос: А сколько можно расставить на этой доске ровно k слонов так, чтобы не было двух слонов, которые бьют друг друга по правилам шахмат. Но в информатике она слаба, поэтому она просит вас посчитать это значение. Но так как ответ может быть слишком большим, она просит его посчитать по модулю
10^9+7.

Входные данные
В единственной строке заданы два числа

n,k (1≤n≤500,1≤k≤n^2) — размер доски и количество слонов соответственно.

Выходные данные
Выведите ровно одно число — количество расставить слонов на доску согласно условию по модулю
10^9+7.

Примеры данных
Пример 1

Ввод    Вывод
5 3     1124

Пример 2

Ввод    Вывод
2 2     4

Пример 3

Ввод    Вывод
4 3     232

*/



import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class TaskSeven {

    private static final long MOD = 1_000_000_007L;

    private static int squares(int i) {
        if ((i & 1) == 1) {
            return (i / 4) * 2 + 1;
        } else {
            return ((i - 1) / 4) * 2 + 2;
        }
    }

    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner();

        int n = fs.nextInt();
        int k = fs.nextInt();

        int maxBishops = (n == 1) ? 1 : (2 * n - 2);
        if (k > maxBishops) {
            System.out.println(0);
            return;
        }

        long[][] dp = new long[2 * n][k + 1];

        for (int i = 0; i < 2 * n; i++) {
            dp[i][0] = 1;
        }

        for (int i = 1; i < 2 * n; i++) {
            int cells = squares(i);

            for (int j = 1; j <= k; j++) {
                long withoutCurrent = (i >= 2) ? dp[i - 2][j] : 0;

                long withCurrentPrev = (i >= 2)
                        ? dp[i - 2][j - 1]
                        : (j == 1 ? 1 : 0);

                int available = cells - (j - 1);
                if (available < 0) {
                    available = 0;
                }

                long withCurrent = (withCurrentPrev * available) % MOD;
                dp[i][j] = (withoutCurrent + withCurrent) % MOD;
            }
        }

        long answer = 0;

        for (int x = 0; x <= k; x++) {
            answer = (answer + dp[2 * n - 1][x] * dp[2 * n - 2][k - x]) % MOD;
        }

        System.out.println(answer);
    }

    static class FastScanner {
        private final BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        private StringTokenizer st;

        int nextInt() throws IOException {
            while (st == null || !st.hasMoreElements()) {
                st = new StringTokenizer(br.readLine());
            }
            return Integer.parseInt(st.nextToken());
        }
    }
}
