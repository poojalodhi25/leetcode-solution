import java.util.*;

class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        // Store all allowed replacements
        HashMap<Character, HashSet<Character>> map = new HashMap<>();

        for (char[] m : mappings) {
            map.putIfAbsent(m[0], new HashSet<>());
            map.get(m[0]).add(m[1]);
        }

        int n = s.length();
        int m = sub.length();

        // Check every possible starting position
        for (int i = 0; i <= n - m; i++) {

            boolean match = true;

            // Compare every character
            for (int j = 0; j < m; j++) {

                char subChar = sub.charAt(j);
                char sChar = s.charAt(i + j);

                // Same character
                if (subChar == sChar)
                    continue;

                // Replacement allowed?
                if (!map.containsKey(subChar) ||
                        !map.get(subChar).contains(sChar)) {

                    match = false;
                    break;
                }
            }

            // Entire substring matched
            if (match)
                return true;
        }

        return false;
    }
}