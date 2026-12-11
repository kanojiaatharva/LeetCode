
class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        int n = s.length();
        int m = t.length();

        if (n > m) return false;
        
        int k = 0;

        for (int j = 0; j < m && k < n; j++) {
            if (s.charAt(k) == t.charAt(j)) {
                k++;
            }
        }

        if (k == n) return true;

        
        int[] prefix = new int[n + 1];
        int j = 0;

        for (int i = 0; i < n; i++) {

            while (j < m && s.charAt(i) != t.charAt(j)) {
                j++;
            }

            if (j < m) {
                prefix[i + 1] = j + 1;
                j++;
            } else {
                prefix[i + 1] = m + 1;
            }
        }

        
        int[] suffix = new int[n + 1];
        suffix[n] = m;

        j = m - 1;

        for (int i = n - 1; i >= 0; i--) {

            while (j >= 0 && s.charAt(i) != t.charAt(j)) {
                j--;
            }

            suffix[i] = j;

            if (j >= 0) {
                j--;
            }
        }
       
        for (int i = 0; i < n; i++) {

            if (prefix[i] < suffix[i + 1]) {
                return true;
            }
        }

        return false;
    }
}
