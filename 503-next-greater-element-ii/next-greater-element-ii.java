
class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        Stack<Integer> st = new Stack<>();

        Arrays.fill(ans, -1);

        for (int i = 0; i < 2 * n; i++) {
            int curr = nums[i % n];

            while (!st.isEmpty() && nums[st.peek()] < curr) {
                ans[st.pop()] = curr;
            }

            if (i < n) {
                st.push(i);
            }
        }

        return ans;
    }
}
