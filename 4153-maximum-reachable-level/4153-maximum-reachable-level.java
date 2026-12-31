class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        
        if (x < 70) {
            int levels = Math.min(70 - x, t / fastRate);
            x += levels;
            t -= levels * fastRate;
        }

        if (x >= 70) {
            int levels = t / slowRate;
            x += levels;
        }

        return Math.min(x, 100);
    }
}