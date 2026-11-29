class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> result = new ArrayList<>();
        HashMap<Integer, Integer> freq = new HashMap<>();

        for(int n : nums){
            freq.put(n, freq.getOrDefault(n, 0) + 1);
        }
        for(var entry : freq.entrySet()){
            if(entry.getValue() > nums.length / 3){
                result.add(entry.getKey());
            }
        }
        return result;
    }
}