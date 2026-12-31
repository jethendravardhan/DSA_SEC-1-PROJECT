public import java.util.*;

/** CampusBite : Canteen Order Analytics (DSA-1, CO1 + CO2 + CO3) */
public class Campusbite1 {

    record Order(int id, String student, String item, int amount) {}

    // Dynamic array: doubles when full, amortised O(1) add
    static Order[] orders = new Order[2];
    static int size = 0;
    static final Scanner in = new Scanner(System.in);

    static void add(String student, String item, int amount) {
        if (size == orders.length) orders = Arrays.copyOf(orders, size * 2);
        orders[size] = new Order(101 + size, student, item, amount);
        size++;
    }

    static int[] amounts() {
        int[] a = new int[size];
        for (int i = 0; i < size; i++) a[i] = orders[i].amount();
        return a;
    }

    // ---------- CO1 : Complexity ----------
    static void co1() {
        int id = readInt("Order id to search: "), steps = 0;
        String result = "Not found";
        for (int i = 0; i < size; i++) {          // linear search: best O(1), worst O(n)
            steps++;
            if (orders[i].id() == id) { result = orders[i].toString(); break; }
        }
        System.out.println(result + " (comparisons = " + steps + ")");

        int brute = 0;                            // brute force: O(n^2) time, O(1) space
        for (int i = 0; i < size; i++)
            for (int j = i + 1; j < size; j++) brute++;
        Set<String> seen = new HashSet<>();       // optimised: O(n) time, O(n) space
        for (int i = 0; i < size; i++) seen.add(orders[i].student());
        System.out.println("Repeat customer: " + (seen.size() < size)
                + " | brute force pairs = " + brute + ", HashSet checks = " + size);
    }

    // ---------- CO2 : Recursion ----------
    static int revenue(int[] a, int i) {
        return i == a.length ? 0 : a[i] + revenue(a, i + 1);
    }

    static int maxBill(int[] a, int i) {
        return i == a.length - 1 ? a[i] : Math.max(a[i], maxBill(a, i + 1));
    }

    static boolean isPalindrome(String s, int l, int r) {
        return l >= r || (s.charAt(l) == s.charAt(r) && isPalindrome(s, l + 1, r - 1));
    }

    static long fib(int n, long[] memo) {         // memoisation: O(n) instead of O(2^n)
        if (n <= 1) return n;
        if (memo[n] == 0) memo[n] = fib(n - 1, memo) + fib(n - 2, memo);
        return memo[n];
    }

    static void combos(String[] items, int i, String chosen) {   // subsets
        if (i == items.length) { System.out.println("  [" + chosen.trim() + "]"); return; }
        combos(items, i + 1, chosen + items[i] + " ");           // include
        combos(items, i + 1, chosen);                            // exclude
    }

    static void permute(char[] a, int k) {                       // permutations
        if (k == a.length) { System.out.println("  " + new String(a)); return; }
        for (int i = k; i < a.length; i++) {
            swap(a, k, i);
            permute(a, k + 1);
            swap(a, k, i);                                       // backtrack
        }
    }

    static void swap(char[] a, int i, int j) {
        char t = a[i]; a[i] = a[j]; a[j] = t;
    }

    static void co2() {
        int[] a = amounts();
        System.out.println("Total revenue: Rs." + revenue(a, 0));
        System.out.println("Highest bill : Rs." + maxBill(a, 0));
        System.out.print("Coupon code: ");
        String code = in.nextLine().trim().toUpperCase();
        System.out.println("Palindrome   : " + isPalindrome(code, 0, code.length() - 1));
        System.out.println("Fibonacci token fib(40): " + fib(40, new long[41]));
        System.out.println("Combo offers:");
        combos(new String[] {"Dosa", "Tea", "Samosa"}, 0, "");
        System.out.println("Serving orders:");
        permute("ABC".toCharArray(), 0);
    }

    // ---------- CO3 : Arrays, strings, patterns ----------
    static void co3() {
        int[] a = amounts();

        Map<String, Integer> freq = new TreeMap<>();             // HashMap/TreeMap frequency
        for (int i = 0; i < size; i++) freq.merge(orders[i].item(), 1, Integer::sum);
        System.out.println("Item sales: " + freq);

        int target = readInt("Coupon target amount: ");          // two pointers
        int[] s = a.clone();
        Arrays.sort(s);
        int l = 0, r = s.length - 1;
        while (l < r && s[l] + s[r] != target) {
            if (s[l] + s[r] < target) l++; else r--;
        }
        System.out.println(l < r ? "Pair: " + s[l] + " + " + s[r] : "No pair");

        int k = Math.max(1, Math.min(size, readInt("Window size k: "))); // sliding window O(n)
        int sum = 0, best = 0;
        for (int i = 0; i < size; i++) {
            sum += a[i];
            if (i >= k) sum -= a[i - k];
            best = Math.max(best, sum);
        }
        System.out.println("Best " + k + " consecutive orders: Rs." + best);

        int[] p = new int[size + 1];                             // prefix sum
        for (int i = 0; i < size; i++) p[i + 1] = p[i] + a[i];
        int from = readInt("From order no: "), to = readInt("To order no: ");
        if (from >= 1 && to <= size && from <= to)
            System.out.println("Range revenue: Rs." + (p[to] - p[from - 1]));
        else
            System.out.println("Invalid range");

        System.out.print("Search item: ");                       // string search
        String key = in.nextLine().trim().toLowerCase();
        for (int i = 0; i < size; i++)
            if (orders[i].item().toLowerCase().contains(key))
                System.out.println("  #" + orders[i].id() + " " + orders[i].item());
    }

    // ---------- Menu ----------
    static int readInt(String msg) {
        while (true) {
            System.out.print(msg);
            try { return Integer.parseInt(in.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("Enter a number."); }
        }
    }

    public static void main(String[] args) {
        add("Ravi", "Dosa", 40);
        add("Sita", "Biryani", 120);
        add("Kiran", "Tea", 15);
        add("Anu", "Samosa", 25);
        add("Ravi", "Meals", 80);
        add("Teja", "Dosa", 40);

        while (true) {
            System.out.println("\n=== CampusBite : Canteen Order Analytics ===");
            System.out.println("1.View  2.Add order  3.CO1  4.CO2  5.CO3  0.Exit");
            switch (readInt("Choice: ")) {
                case 1 -> {
                    for (int i = 0; i < size; i++) System.out.println(orders[i]);
                }
                case 2 -> {
                    System.out.print("Student: ");
                    String name = in.nextLine().trim();
                    System.out.print("Item: ");
                    String item = in.nextLine().trim();
                    add(name, item, readInt("Amount: "));
                }
                case 3 -> co1();
                case 4 -> co2();
                case 5 -> co3();
                case 0 -> { return; }
                default -> System.out.println("Invalid choice");
            }
        }
    }
} {
    
}
