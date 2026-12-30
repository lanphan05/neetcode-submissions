class Solution {
    public int characterReplacement(String s, int k) {
        int left = 0;
        int[] frequency = new int[26];
        int maxFrequency = 0;
        int best = 0;
        for(int right = 0; right < s.length(); right++) {
            int added = s.charAt(right) - 'A';
            frequency[added]++;
            maxFrequency = Math.max(frequency[added], maxFrequency);
            while((right - left + 1) - maxFrequency > k) {
                int removed = s.charAt(left) - 'A';
                frequency[removed]--;
                left++;
            }
            for(int count : frequency) {
                maxFrequency = Math.max(maxFrequency, count);
            }
            best = Math.max(best, right - left + 1);
        }
        return best; 
    }
}
