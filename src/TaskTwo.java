import java.util.Scanner;

public class TaskTwo {
    /*  Дана строка s, состоящая только из латинских строчных букв. Назовем строку хорошей, если в ней в качестве подстроки будут встречаться как строка tbank, так и строка study.

    Вам в качестве первой задачи на стажировку дали следующую задачу: какое минимальное количество символов нужно поменять в строке, чтобы получившаяся строка стала хорошей.

    Входные данные
    В единственной строке задана строка s (10≤∣s∣≤10^5). Гарантировано, что строка содержит только строчные буквы латинского алфавита.

    Выходные данные
    В единственной строке выведите ровно одно число — какое минимальное число символов нужно заменить в старой строке так, чтобы встречались как подстрока tbank, так и study.

    Примеры данных
    tbankstudy Ввод
    0 Вывод

    studtbankk Ввод
    5 Вывод
    */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String s = scanner.nextLine().trim();
        String tbank = "tbank";
        String study = "study";
        int n = s.length();
        int minChanges = Integer.MAX_VALUE;

        for (int i = 0; i <= n - tbank.length(); i++) {
            for (int j = 0; j <= n - study.length(); j++) {
                char[] required = new char[n];
                boolean possible = true;

                for (int k = 0; k < tbank.length(); k++) {
                    int pos = i + k;
                    char needed = tbank.charAt(k);
                    if (required[pos] == 0) {
                        required[pos] = needed;
                    } else if (required[pos] != needed) {
                        possible = false;
                        break;
                    }
                }
                if (!possible) continue;

                for (int k = 0; k < study.length(); k++) {
                    int pos = j + k;
                    char needed = study.charAt(k);
                    if (required[pos] == 0) {
                        required[pos] = needed;
                    } else if (required[pos] != needed) {
                        possible = false;
                        break;
                    }
                }
                if (!possible) continue;

                int changes = 0;
                for (int pos = 0; pos < n; pos++) {
                    if (required[pos] != 0 && s.charAt(pos) != required[pos]) {
                        changes++;
                    }
                }
                minChanges = Math.min(minChanges, changes);
            }
        }
        System.out.println(minChanges);
    }
}

