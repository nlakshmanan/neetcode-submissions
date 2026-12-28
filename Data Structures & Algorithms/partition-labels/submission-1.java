class Solution {
    public List<Integer> partitionLabels(String s) {
    
        //sliding window

        int [] lastPosition = new int[26];
        int n = s.length();
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            lastPosition[s.charAt(i) - 'a'] = i;
        }

        int l = 0, r = 0;

        while ( r < n) {
            char c = s.charAt(r);
            int maxPos = lastPosition[c - 'a'];
            
            for (int i = r + 1; i<=maxPos; i++) {
                System.out.println(" maxPos = " + maxPos);
                maxPos = Integer.max(maxPos,lastPosition[s.charAt(i) - 'a']);
                r = maxPos;
            }
            ans.add(r - l + 1);
            l = r + 1;
            r = l;
        }

        
        return ans;
    }
}
