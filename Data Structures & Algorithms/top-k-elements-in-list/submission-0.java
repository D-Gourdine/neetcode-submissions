class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int number : nums){
            freq.put(number,freq.getOrDefault(number,0)+1);
        }
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));

        for (Map.Entry<Integer, Integer> entry : freq.entrySet()){
            maxHeap.add(new int[]{entry.getValue(), entry.getKey()});
        }

        int[] ans = new int[k];
        for (int i = 0; i < k; i++){
            int[] pair = maxHeap.poll();
            ans[i] = pair[1];
        }


        return ans;

    }
}
