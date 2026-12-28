class Solution {
    public int subarrayRanges(int[] arr) {
        int n = arr.length;
        long sumMax = 0;
        long sumMin = 0;
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && (i == n || arr[stack.peek()] <= arr[i])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                int right = i;
                sumMax += (long) arr[mid] * (mid - left) * (right - mid);
            }
            stack.push(i);
        }

        stack.clear();

        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && (i == n || arr[stack.peek()] >= arr[i])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                int right = i;
                sumMin += (long) arr[mid] * (mid - left) * (right - mid);
            }
            stack.push(i);
        }

        return (int) (sumMax - sumMin);
    }
}