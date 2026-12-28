
class Solution {
    public int minLights(int[] lights) {

        int n = lights.length;
        int[] diff = new int[n + 1];

        // Mark existing bulb coverage
        for (int i = 0; i < n; i++) {

            if (lights[i] > 0) {

                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        int count = 0;
        int active = 0;

        // Check each position
        for (int i = 0; i < n; i++) {

            active += diff[i];

            if (active == 0) {

                count++;

                // Place new bulb at i + 1
                active++;

                int end = Math.min(n, i + 3);
                diff[end]--;
            }
        }

        return count;
    }
}
