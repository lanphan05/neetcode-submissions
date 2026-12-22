class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int size = s1.length();
        if(s2.length() < size) return false;

        int[] target = new int[26];
        int[] window = new int[26];

        for(int i = 0; i < s1.length(); i++) {
            target[s1.charAt(i) - 'a']++;
        }

        for(int right = 0; right < s2.length(); right++) {
            window[s2.charAt(right) - 'a']++;

            if(right >= size) {
                window[s2.charAt(right - size) - 'a']--;
            }

            if(right >= size - 1 && Arrays.equals(target, window)) {
                return true;
            }
        }
        return false;
    }
}
