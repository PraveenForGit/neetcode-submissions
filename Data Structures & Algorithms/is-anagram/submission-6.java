class Solution {
    public boolean isAnagram(String s, String t) {
       Map<Character, Integer> freq = new HashMap<>();
       if (s.length() != t.length()) return false;
       for(char c : s.toCharArray()){
          freq.put(c, freq.getOrDefault(c, 0) + 1);
       }
       for(char c : t.toCharArray()){
         int count = freq.getOrDefault(c, 0);
         if(count == 0) {
            return false;
         } else if (count == 1){
            freq.remove(c);
         } else {
            freq.put(c, freq.getOrDefault(c, 0) - 1);
         }
       }
       return freq.isEmpty();
    }
}
