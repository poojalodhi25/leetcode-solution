class Solution {

    private Map<String, Boolean> memo = new HashMap<>();

    public boolean possiblyEquals(String s1, String s2) {
        return dfs(s1, 0, s2, 0, 0);
    }

    private boolean dfs(String s1, int i,
                        String s2, int j,
                        int diff) {

        String key = i + "," + j + "," + diff;

        if (memo.containsKey(key))
            return memo.get(key);

        if (i == s1.length() && j == s2.length())
            return diff == 0;

        // Parse numbers from s1
        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {

            int val = 0;

            for (int k = i; k < Math.min(i + 3, s1.length()) &&
                    Character.isDigit(s1.charAt(k)); k++) {

                val = val * 10 + (s1.charAt(k) - '0');

                if (dfs(s1, k + 1, s2, j, diff + val)) {
                    memo.put(key, true);
                    return true;
                }
            }
        }

        // Parse numbers from s2
        if (j < s2.length() && Character.isDigit(s2.charAt(j))) {

            int val = 0;

            for (int k = j; k < Math.min(j + 3, s2.length()) &&
                    Character.isDigit(s2.charAt(k)); k++) {

                val = val * 10 + (s2.charAt(k) - '0');

                if (dfs(s1, i, s2, k + 1, diff - val)) {
                    memo.put(key, true);
                    return true;
                }
            }
        }

        // Both are letters
        if (i < s1.length() && j < s2.length()
                && Character.isLetter(s1.charAt(i))
                && Character.isLetter(s2.charAt(j))) {

            if (diff == 0) {

                if (s1.charAt(i) == s2.charAt(j)) {
                    if (dfs(s1, i + 1, s2, j + 1, 0)) {
                        memo.put(key, true);
                        return true;
                    }
                }

            } else if (diff > 0) {

                if (dfs(s1, i, s2, j + 1, diff - 1)) {
                    memo.put(key, true);
                    return true;
                }

            } else {

                if (dfs(s1, i + 1, s2, j, diff + 1)) {
                    memo.put(key, true);
                    return true;
                }
            }
        }

        // s1 letter consumed by pending wildcard from s2
        if (diff < 0 &&
                i < s1.length() &&
                Character.isLetter(s1.charAt(i))) {

            if (dfs(s1, i + 1, s2, j, diff + 1)) {
                memo.put(key, true);
                return true;
            }
        }

        // s2 letter consumed by pending wildcard from s1
        if (diff > 0 &&
                j < s2.length() &&
                Character.isLetter(s2.charAt(j))) {

            if (dfs(s1, i, s2, j + 1, diff - 1)) {
                memo.put(key, true);
                return true;
            }
        }

        memo.put(key, false);
        return false;
    }
}