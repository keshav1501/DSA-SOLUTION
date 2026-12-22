    
class Solution {
    public int minDeletion(String s, int k) {

        int[] freq = new int[26];

        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        int[] count = new int[26];
        int size = 0;

        for (int i = 0; i < 26; i++) {
            if (freq[i] > 0) {
                count[size] = freq[i];
                size++;
            }
        }

        if (size <= k) {
            return 0;
        }

        Arrays.sort(count, 0, size);

        int ans = 0;

        for (int i = 0; i < size - k; i++) {
            ans += count[i];
        }

        return ans;
    }
}

    
