class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int n = nums.length;
        for (int val : nums) {
            map.put(val, map.getOrDefault(val, 0) + 1);
        }
        List<List<Integer>> bucket = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            bucket.add(new ArrayList());
        }
        
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int key = entry.getKey();
            int frq = entry.getValue();
            List<Integer> holdSoFar = bucket.get(frq);
            holdSoFar.add(key);
        }
        List<Integer> list = new ArrayList();
        for (int i = n; i >= 0 && k > 0; i--) {
            for (int val : bucket.get(i)) {
                if (k <= 0) break;
                list.add(val);
                k--;
            }
        }
        int[] result = new int[list.size()];
        int i = 0;
        for (int val : list) {
            result[i] = val;
            i++;
        }
        return result;

    }
}
