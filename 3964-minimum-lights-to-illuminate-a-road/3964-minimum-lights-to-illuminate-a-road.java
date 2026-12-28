class Solution {
    public int minLights(int[] lights) {

        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {

            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left]++;
                diff[right + 1]--;

            }
        }

        int bulbs = 0;
        int count = 0;
        int active = 0;

        for (int i = 0; i < n; i++) {

            active += diff[i];
            if (active == 0) {
                count++;
            } else {
                bulbs += (count + 2) / 3;
                count = 0;
            }
            
        }

        bulbs += (count + 2) / 3;
        return bulbs;
    }
}