class Solution {
    public int characterReplacement(String s, int k) {
        int left = 0;
        int[] frequency = new int[26];
        int maxFrequency = 0;
        int best = 0;
        for(int right = 0; right < s.length(); right++) {
            int added = s.charAt(right) - 'A';
            frequency[added]++;
            maxFrequency = Math.max(maxFrequency, frequency[added]);
            while((right - left + 1) - maxFrequency > k) {
                int removed = s.charAt(left) - 'A';
                frequency[removed]--;
                left++;
            }
            for(int count : frequency) {
                maxFrequency = Math.max(count, maxFrequency);
            }
            best = Math.max(right - left + 1, best);
        }
        return best; 
    }
}
