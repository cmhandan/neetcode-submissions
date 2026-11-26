class Solution {
    public int[] topKFrequent(int[] nums, int k) {
       int n = nums.length;
       HashMap<Integer, Integer> map = new HashMap();
       for (int val : nums) {
        map.put(val , map.getOrDefault(val, 0) + 1);
       }

       // here need to do with heap data structure
       PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a,b) -> b[0] - a[0]);
       for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
        int key = entry.getKey() , value = entry.getValue();
        maxHeap.add(new int[]{value, key});
       }
       int[] result = new int[k];
       int i = 0;
       while (!maxHeap.isEmpty() && k-- > 0) {
        int[] removed = maxHeap.remove();
        result[i] = removed[1];
        i++;
       }

       return result;


    }
}
