/*
Дана бинарная строка s длины n, состоящая из символов 0 и 1. По ней строится квадратная таблица a размера n×n следующим образом:
a от i,j = s от (i−j) mod n+1. Так для s = 011 таблица a равна:

0	1	1
1	0	1
1	1	0

Требуется найти максимальную площадь подтаблицы a, состоящую только из символов 1.

Входные данные
Каждый тест состоит из нескольких наборов входных данных. В первой строке находится одно целое число t (1≤t≤2⋅10^4) — количество наборов входных данных. Далее следует описание наборов входных данных.

Первая и единственная строка каждого набора входных данных содержит единственную бинарную строку s (1≤∣s∣≤2⋅10^5), состоящую из символов 0 и 1.

Гарантируется, что сумма длин строк ∣s∣ по всем наборам входных данных не превосходит 2⋅10^5

Выходные данные
Для каждого набора входных данных выведите одно целое число — максимальную площадь подтаблицы a, состоящую только из 1.

Примечание
Таблица для третьего набора входных данных (максимальная подматрица выделена *):


0*	1*	1*
1	0	1
1	1	0

Для четвертого:

1*	1*	0*	1*	1*
1*	1*	1*	0	1
1*	1*	1*	1	0
0	1	1	1	1
1	0	1	1	1

Примеры данных:
Ввод        Вывод
5           0
0           1
1           2
011         6
11011       2
01101

*/
import java.util.Scanner;

public class TaskThree {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        scanner.nextLine();
        for (int test = 0; test < t; test++) {
            String s = scanner.nextLine().trim();
            System.out.println(maxArea(s));
        }
        scanner.close();
    }

    private static long maxArea(String s) {
        int n = s.length();
        int maxLen = 0;
        int cur = 0;
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '1') {
                cur++;
                maxLen = Math.max(maxLen, cur);
            } else {
                cur = 0;
            }
        }

        if (maxLen == n) {
            return (long) n * n;
        }
        int prefix = 0;
        for (int i = 0; i < n && s.charAt(i) == '1'; i++) prefix++;
        int suffix = 0;
        for (int i = n - 1; i >= 0 && s.charAt(i) == '1'; i--) suffix++;
        int cyclicLen = prefix + suffix;
        maxLen = Math.max(maxLen, cyclicLen);

        long half = (maxLen + 1) / 2;
        return half * ((maxLen + 2) / 2);
    }
}

