class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Step 1: Difference array se sabhi pehle se illuminated intervals mark karein
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int start = Math.max(0, i - lights[i]);
                int end = Math.min(n - 1, i + lights[i]);
                diff[start]++;
                diff[end + 1]--;
            }
        }

        // Step 2: Prefix sum se check karein aur greedily naye bulbs lagayein
        int coverage = 0;
        int addedBulbs = 0;
        int coverUntil = -1;

        for (int i = 0; i < n; i++) {
            coverage += diff[i];

            if (coverage == 0 && i > coverUntil) {
                addedBulbs++;
                // Naya bulb (i + 1) par lagane se [i, i + 1, i + 2] cover honge
                coverUntil = i + 2;
            }
        }

        return addedBulbs;
    }
}