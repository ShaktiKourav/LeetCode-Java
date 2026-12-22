class Solution {
    public int minDeletion(String s, int k) {
     HashMap<Character, Integer> map = new HashMap<>();
       for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

     List<Integer> freq = new ArrayList<>(map.values());
     Collections.sort(freq);
     int deletions = 0;

       while (freq.size() > k) {
            deletions += freq.get(0);
            freq.remove(0);
        }

        return deletions;
    }
}


