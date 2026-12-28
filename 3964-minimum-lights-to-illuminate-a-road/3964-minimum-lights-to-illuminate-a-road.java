class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] d = new int[n + 1];
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                d[Math.max(0, i - v)]++;
                d[Math.min(n - 1, i + v) + 1]--;
            }
        }
        int c = 0, ans = 0;
        for (int i = 0; i < n; i++) {
            c += d[i];
            d[i] = c;  // d[i] is how many bulbs light position i
        }
        for (int i = 0; i < n; ) {
            if (d[i] == 0) {
                ans++;
                i += 3;  // new bulb at i+1 lights i..i+2
            } else {
                i++;
            }
        }
        return ans;
    }
}