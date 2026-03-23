import java.util.Scanner;

public class Main {
    /* Дана строка s, которая содержит только цифры от 0 до 9,
    в которой не все элементы равны 0. Нужно переставить в ней цифры таким образом,
    чтобы число, которое представляет данная строка, было минимально возможным,
    а также чтобы в этой строке не было ведущих нулей.

    Число содержит ведущие нули, если число не равно нулю, но при этом в начале числа стоит цифра 0. Так, например, числа 01, 0303 содержат ведущие нули, тогда как 0,30000 нет.

    Входные данные
    В единственной строке задана строка s (1≤∣s∣≤91≤∣s∣≤9). Гарантируется, что в этой строке есть элемент, отличный от 0.

    Выходные данные
    В единственной строке выведите ровно одну строку — строку, которая представляет собой минимально возможное число без ведущих нулей.

    Примеры данных

    Пример 1
    682902 Ввод
    202689 Вывод

    Пример 2
    01 Ввод
    10 Вывод

    */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String s = scanner.nextLine().trim();
        System.out.println(taskOne(s));
    }

    public static String taskOne(String s) {
        char[] chars = s.toCharArray();
        java.util.Arrays.sort(chars);
        StringBuilder sb = new StringBuilder();
        for (char c : chars) {
            sb.append(c);
        }
        String sorted = sb.toString();
        int firstNonZeroIndex = 0;
        while (sorted.charAt(firstNonZeroIndex) == '0') {
            firstNonZeroIndex++;
        }
        return sorted.charAt(firstNonZeroIndex)
                + sorted.substring(0, firstNonZeroIndex)
                + sorted.substring(firstNonZeroIndex + 1);
    }

}