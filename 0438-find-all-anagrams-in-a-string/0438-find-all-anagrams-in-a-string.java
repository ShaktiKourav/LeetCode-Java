class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        
        int left = 0;
        int n = s.length();
        int m = p.length();
        List<Integer> result = new ArrayList<>();

        int[] pFreq = new int[26];
        int[] sFreq = new int[26];
         if (m > n) {
            return result;
        }

        for (int i = 0; i < m; i++) {
            pFreq[p.charAt(i) - 'a']++;
            sFreq[s.charAt(i) - 'a']++;
        }
        if (Arrays.equals(pFreq, sFreq)) {
            result.add(0);
        }
        for(int right = m;right<n;right++){
            sFreq[s.charAt(right) - 'a']++;// add new one
            sFreq[s.charAt(right - m) - 'a']--;// remove old one

            if (Arrays.equals(pFreq, sFreq)) {
            result.add(right - m + 1);
            }
        }
        return result;
    }
}