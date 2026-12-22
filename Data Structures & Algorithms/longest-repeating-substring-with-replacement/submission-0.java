class Solution {
    public int characterReplacement(String s, int k) {
        int left = 0;
        int answer = 0;
        int[] frequency = new int[26];
        int maxFrequency = 0; 

        for(int right = 0; right < s.length(); right++) {
            int added = s.charAt(right) - 'A';
            frequency[added]++;
            maxFrequency = Math.max(maxFrequency, frequency[added]);

            while ((right - left + 1) - maxFrequency > k) {
                int removed = s.charAt(left) - 'A';
                frequency[removed]--;
                left++;

                // Recalculate bc the removed character might have been the most frequent one
                maxFrequency = 0;
                for(int count : frequency) {
                    maxFrequency = Math.max(maxFrequency, count);
                }
            }
            answer = Math.max(answer, right - left + 1);
        }
        return answer;
    }
}
