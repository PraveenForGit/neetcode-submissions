class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer, Integer> freq = new HashMap<>();
        for(int n : nums){
            freq.put(n, freq.getOrDefault(n, 0) + 1);
        }
        int maxEl = 0;
        int maxKey = 0;
        for(var entry : freq.entrySet()){
            if(entry.getValue() > maxEl){
                maxEl = entry.getValue();
                maxKey = entry.getKey();
            }
        }
        return maxKey;
    }
}