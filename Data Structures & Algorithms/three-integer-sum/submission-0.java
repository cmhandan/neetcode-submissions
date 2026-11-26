class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        int n = nums.length;

        Arrays.sort(nums);

        for (int i = 0; i < n; i++) {
            int left = i + 1, right = n-1;
            if (i > 0 && nums[i] == nums[i-1]) continue;
            while (left < right) {
                int sm = nums[i] + nums[left] + nums[right];
                if (sm == 0) {
                    List<Integer> lst = new ArrayList<>(Arrays.asList(nums[i], nums[left], nums[right]));
                    left++;
                    right--;
                    ans.add(lst);
                    while (left < right && nums[left] == nums[left-1]) left++;
                    while (left < right && nums[right] == nums[right+1]) right--;
                } else if (sm > 0) {
                    right--;
                } else {
                    left++;
                }
            }
        }
          return ans;
    }
}
