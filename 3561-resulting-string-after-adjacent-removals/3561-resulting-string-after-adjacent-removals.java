class Solution {
    public String resultingString(String s) {
        
        StringBuilder stack = new StringBuilder();

        for (char c : s.toCharArray()) {
            int n = stack.length();

            if (n > 0 && isConsecutive(stack.charAt(n - 1), c)) {
                stack.deleteCharAt(n - 1);
            } else {
                stack.append(c);
            }
        }

        return stack.toString();
    }

    private boolean isConsecutive(char a, char b) {
        return Math.abs(a - b) == 1 ||
               (a == 'a' && b == 'z') ||
               (a == 'z' && b == 'a');
    }
}