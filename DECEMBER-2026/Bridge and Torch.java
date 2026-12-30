class Solution {
    public int minTime(int[] times) {
        Arrays.sort(times);
        int total = 0;
        int i = times.length - 1;

        while (i >= 3) {
            int option1 = times[0] + 2 * times[1] + times[i];
            int option2 = 2 * times[0] + times[i - 1] + times[i];
            total += Math.min(option1, option2);
            i -= 2;
        }

        if (i == 2) {
            total += times[0] + times[1] + times[2];
        } else if (i == 1) {
            total += times[1];
        } else if (i == 0) {
            total += times[0];
        }

        return total;
    }
}