class Solution {
    public long maxProduct(int[] nums) {

        int a = 0, b = 0; 

        for (int x : nums) {

            int v = Math.abs(x);
            if (v >= a) {
                b = a;
                a = v;
            }
            else if (v > b) b = v;

        }

        return 100_000L * a * b;
    }
}