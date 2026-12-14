class Solution {

    public String getFrequencyString(String str) {
    int[] freq = new int[26];

    for (char ch : str.toCharArray()) {
        freq[ch - 'a']++;
    }

    return Arrays.toString(freq);
}

    public List<List<String>> groupAnagrams(String[] strs) {
        if(strs == null || strs.length == 0)
            return new ArrayList<>();

        Map<String, List<String>>freqStrMap = new HashMap<>();

        for(String str : strs){
            String freqStr = getFrequencyString(str);

            if(freqStrMap.containsKey(freqStr)){
                freqStrMap.get(freqStr).add(str);
            }else{
                List<String> strList = new ArrayList<>();
                strList.add(str);
                freqStrMap.put(freqStr,strList);
            }
        }

        return new ArrayList<>(freqStrMap.values());
    }

    
}