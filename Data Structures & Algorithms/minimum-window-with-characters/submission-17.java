class Solution {
    public String minWindow(String s, String t) {
        if(t.length() > s.length()) {
            return "";
        } 
        Map<Character, Integer> need = new HashMap<>();
        for(char c : t.toCharArray()) {
            need.put(c, need.getOrDefault(c, 0) + 1);
        }
        int left = 0;
        int bestLength = Integer.MAX_VALUE;
        int bestStart = 0;
        int missing = t.length();
        for(int right = 0; right < s.length(); right++) {
            char added = s.charAt(right);
            if(need.getOrDefault(added, 0) > 0) {
                missing--;
            }
            need.put(added, need.getOrDefault(added, 0) - 1);
            while(missing == 0) {
                int length = right - left + 1;
                if(length < bestLength) {
                    bestLength = length;
                    bestStart = left;
                }
                char removed = s.charAt(left);
                need.put(removed, need.get(removed) + 1);
                if(need.get(removed) > 0) {
                    missing++;
                }
                left++;
            }
        }
        return bestLength == Integer.MAX_VALUE
        ? ""
        :s.substring(bestStart, bestStart + bestLength);
    }
}
