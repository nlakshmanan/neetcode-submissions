class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> map = new HashMap<>();
        for(int i = 0; i<strs.length; i++) {
            String code = getCode(strs[i]);
            map.putIfAbsent(code,new ArrayList<>());
            map.get(code).add(strs[i]);
        }
        List<List<String>> ans = new ArrayList<>();
        for (Map.Entry<String,List<String>> e : map.entrySet()) {
            ans.add(e.getValue());
        }
        return ans;
    }

    public String getCode(String s) {
        int[] count = new int[26];

        for (int i = 0; i< s.length(); i++) {
            count[s.charAt(i) - 'a']++;
        }

        StringBuilder sb = new StringBuilder();
        for (int i =0; i<26; i++) {
            if (count[i] != 0) {
                char c = (char)('a' + i );
                sb.append(c + '#');
                sb.append(count[i]);
            }
        }
        return sb.toString();
    }
}
