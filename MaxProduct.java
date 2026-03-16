package bi_weekly_4;

import java.util.ArrayList;

public class MaxProduct {

    public int solve(ArrayList<String> words) {
        int n = words.size();
        int max = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (!shareCommon(words.get(i), words.get(j))) {
                    max = Math.max(max, words.get(i).length() * words.get(j).length());
                }
            }
        }
        return max;
    }

    private boolean shareCommon(String w1, String w2) {
        boolean[] seen = new boolean[26];
        for (char c : w1.toCharArray()) seen[c - 'a'] = true;
        for (char c : w2.toCharArray()) if (seen[c - 'a']) return true;
        return false;
    }

    public static void main(String[] args) {
        MaxProduct solver = new MaxProduct();

        ArrayList<String> words1 = new ArrayList<>();
        words1.add("abcw");
        words1.add("baz");
        words1.add("foo");
        words1.add("bar");
        words1.add("xtfn");
        words1.add("abcdef");

        System.out.println(solver.solve(words1));
    }
}