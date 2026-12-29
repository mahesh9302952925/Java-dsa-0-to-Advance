class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                int left = Math.max(0, i - v);
                int right = Math.min(n - 1, i + v);
                diff[left] += 1;
                diff[right + 1] -= 1;
            }
        }

        int covered = 0;
        int additional = 0;
        int i = 0;

        while (i < n) {
            covered += diff[i];
            if (covered > 0) {
                i++;
                continue;
            }

            additional++;
            int bulbPos = Math.min(n - 1, i + 1);
            int coverEnd = Math.min(n - 1, bulbPos + 1);

            int next = coverEnd + 1;
            for (int k = i + 1; k < next && k < n; k++) {
                covered += diff[k];
            }
            i = next;
        }

        return additional;
    }
}