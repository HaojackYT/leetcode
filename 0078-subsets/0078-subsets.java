// Recursive Backtracking
// Time Complexity: O(2^n)
// Each element has two choices (include or exclude), leading to 2^n possible subsets.
// Space Complexity: O(n)

class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> answer = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        subsetsHelper(0, nums, current, answer);
        return answer;
    }

    public void subsetsHelper(int index, int[] nums, List<Integer> current,
            List<List<Integer>> answer) {

        // Base case
        if (index == nums.length) {
            answer.add(new ArrayList<>(current));
            return;
        }

        // Choice
        current.add(nums[index]);
        // Backtracking
        subsetsHelper(index + 1, nums, current, answer);

        current.remove(current.size() - 1);
        subsetsHelper(index + 1, nums, current, answer);
    }
}