import java.util.*;

class Solution {
    HashSet<String> visited = new HashSet<>();

    public boolean possiblyEquals(String s1, String s2) {
        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff) {
        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        String key = i + "," + j + "," + diff;

        if (visited.contains(key)) {
            return false;
        }

        visited.add(key);

        int num = 0;

        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            for (int k = i; k < s1.length() && k < i + 3; k++) {
                if (!Character.isDigit(s1.charAt(k))) {
                    break;
                }

                num = num * 10 + (s1.charAt(k) - '0');

                if (dfs(s1, s2, k + 1, j, diff + num)) {
                    return true;
                }
            }
        }

        num = 0;

        if (j < s2.length() && Character.isDigit(s2.charAt(j))) {
            for (int k = j; k < s2.length() && k < j + 3; k++) {
                if (!Character.isDigit(s2.charAt(k))) {
                    break;
                }

                num = num * 10 + (s2.charAt(k) - '0');

                if (dfs(s1, s2, i, k + 1, diff - num)) {
                    return true;
                }
            }
        }

        if (diff > 0) {
            if (j < s2.length() && Character.isLetter(s2.charAt(j))) {
                if (dfs(s1, s2, i, j + 1, diff - 1)) {
                    return true;
                }
            }
        }

        else if (diff < 0) {
            if (i < s1.length() && Character.isLetter(s1.charAt(i))) {
                if (dfs(s1, s2, i + 1, j, diff + 1)) {
                    return true;
                }
            }
        }

        else {
            
            if (i < s1.length() && j < s2.length()
                && Character.isLetter(s1.charAt(i))
                && Character.isLetter(s2.charAt(j))
                && s1.charAt(i) == s2.charAt(j)) {

                if (dfs(s1, s2, i + 1, j + 1, 0)) {
                    return true;
                }
            }
        }

        return false;
    }
}