

/*Вам дана строка s, состоящая из латинских строчных букв. И вам нужно обрабатывать следующие операции над ней:

Даны два числа l,r. Вы берете подстроку
slsl+1…,sr, и удваиваете ее и возвращаете получившуюся подстроку вместо изначальной в строке s. После этого размер строки s увеличится на длину этой подстроки. Так, если строка изначально была abaca, и вы выбрали
l=2,r=4, то после данной операции строка s будет равна abbaacca.

Вам нужно сообщить, какой символ в строке на позиции i.

Входные данные
В первой строке заданы два числа n,q ( 1≤n,q≤10^5) — исходный размер строки и количество запросов, которые нужно обработать.

Во второй строке задана строка
s1s2…sn.Гарантируется, что строка s содержит только латинские строчные буквы.

Далее в следующих q строках описаны запросы, которые необходимо обработать: 1lr(1≤l≤r≤∣s∣) — вы должны удвоить подстроку
slsl+1…sr.

2i(1≤i≤∣s∣) — требуется вывести символ, который находится на позиции i в строке s.

Гарантируется, что ∣s∣≤10^18 после любого из запросов.

Выходные данные
Для каждого запроса второго типа нужно вывести символ, который находится в строке s на позиции i.
*/


import java.io.*;
import java.util.*;

public class TaskSix {
    static final Random RNG = new Random(712367821L);

    static class Node {
        final Node left;
        final Node right;
        final int priority;
        final long size;
        final char value;

        Node(char value) {
            this.value = value;
            this.priority = RNG.nextInt();
            this.left = null;
            this.right = null;
            this.size = 1;
        }

        Node(char value, int priority, Node left, Node right) {
            this.value = value;
            this.priority = priority;
            this.left = left;
            this.right = right;
            this.size = 1L + size(left) + size(right);
        }
    }

    static class Pair {
        Node first;
        Node second;

        Pair(Node first, Node second) {
            this.first = first;
            this.second = second;
        }
    }

    static long size(Node node) {
        return node == null ? 0L : node.size;
    }

    static Node cloneNode(Node node, Node newLeft, Node newRight) {
        if (node == null) return null;
        return new Node(node.value, node.priority, newLeft, newRight);
    }

    static Pair split(Node root, long k) {
        if (root == null) {
            return new Pair(null, null);
        }

        long leftSize = size(root.left);
        if (k <= leftSize) {
            Pair p = split(root.left, k);
            Node newRightTree = cloneNode(root, p.second, root.right);
            return new Pair(p.first, newRightTree);
        } else {
            Pair p = split(root.right, k - leftSize - 1);
            Node newLeftTree = cloneNode(root, root.left, p.first);
            return new Pair(newLeftTree, p.second);
        }
    }

    static Node merge(Node a, Node b) {
        if (a == null) return b;
        if (b == null) return a;

        if (a.priority > b.priority) {
            Node newRight = merge(a.right, b);
            return cloneNode(a, a.left, newRight);
        } else {
            Node newLeft = merge(a, b.left);
            return cloneNode(b, newLeft, b.right);
        }
    }

    static char getAt(Node root, long index) {
        while (true) {
            long leftSize = size(root.left);
            if (index <= leftSize) {
                root = root.left;
            } else if (index == leftSize + 1) {
                return root.value;
            } else {
                index -= leftSize + 1;
                root = root.right;
            }
        }
    }

    static Node build(String s) {
        Node root = null;
        for (int i = 0; i < s.length(); i++) {
            root = merge(root, new Node(s.charAt(i)));
        }
        return root;
    }

    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner(System.in);
        StringBuilder out = new StringBuilder();

        int n = fs.nextInt();
        int q = fs.nextInt();
        String s = fs.next();

        Node root = build(s);

        for (int it = 0; it < q; it++) {
            int type = fs.nextInt();

            if (type == 1) {
                long l = fs.nextLong();
                long r = fs.nextLong();
                long len = r - l + 1;

                Pair p1 = split(root, l - 1);
                Pair p2 = split(p1.second, len);

                Node left = p1.first;
                Node mid = p2.first;
                Node right = p2.second;

                root = merge(merge(merge(left, mid), mid), right);
            } else {
                long index = fs.nextLong();
                out.append(getAt(root, index)).append('\n');
            }
        }

        System.out.print(out);
    }

    static class FastScanner {
        private final InputStream in;
        private final byte[] buffer = new byte[1 << 16];
        private int ptr = 0;
        private int len = 0;

        FastScanner(InputStream is) {
            in = is;
        }

        private int read() throws IOException {
            if (ptr >= len) {
                len = in.read(buffer);
                ptr = 0;
                if (len <= 0) return -1;
            }
            return buffer[ptr++];
        }

        String next() throws IOException {
            StringBuilder sb = new StringBuilder();
            int c;
            do {
                c = read();
            } while (c <= ' ' && c != -1);

            while (c > ' ') {
                sb.append((char) c);
                c = read();
            }
            return sb.toString();
        }

        int nextInt() throws IOException {
            return (int) nextLong();
        }

        long nextLong() throws IOException {
            int c;
            do {
                c = read();
            } while (c <= ' ' && c != -1);

            long sign = 1;
            if (c == '-') {
                sign = -1;
                c = read();
            }

            long val = 0;
            while (c > ' ') {
                val = val * 10 + (c - '0');
                c = read();
            }
            return val * sign;
        }
    }
}
