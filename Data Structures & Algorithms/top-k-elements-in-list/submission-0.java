class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        
        Queue<Integer[]>  queue = new PriorityQueue<>((a,b) -> 
        {
            return Integer.compare(a[1],b[1]);
        });
        HashMap<Integer,Integer> map = new HashMap<>();

        for (int i=0; i<nums.length; i++) {
            map.putIfAbsent(nums[i],0);
            map.put(nums[i], map.get(nums[i]) + 1);
        }

        for (Map.Entry<Integer,Integer> e : map.entrySet()) {
            queue.add(new Integer[]{e.getKey(), e.getValue()});
            if (queue.size() > k) {
                queue.poll();
            }
        }

        int[] ans = new int[k];
        int i = 0;
        while (!queue.isEmpty()) {
            ans[i] = queue.poll()[0];
            i++;
        }
        return ans;
    }
}
