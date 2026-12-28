class Solution {

    public String encode(List<String> strs) {
        //length#

        StringBuilder ans = new StringBuilder();
        for (int i=0; i<strs.size(); i++) {
            String s = strs.get(i);
            String length = Integer.toString(s.length());
            ans.append(length);
            ans.append('#');
            ans.append(s);
        }
        System.out.println(ans.toString());
        return ans.toString();
    }

    public List<String> decode(String str) {

        List<String> ans = new ArrayList<>();
        for (int i=0; i<str.length(); i++) {
            //System.out.println(i + " i");
            int len = 0;
            while (i < str.length() && str.charAt(i) != '#') {
                len = (len * 10) + (int)(str.charAt(i) - '0' );
                i++;
            }
            //System.out.println(len);
            int j = i+1;
            int end = j + len;
            //System.out.println(end);
            StringBuilder word = new StringBuilder();
            while (j < end && j <str.length()) {
                word.append(str.charAt(j));
                j++;
            }
            //System.out.println(word.toString());
            ans.add(word.toString());
            i = j - 1;

        }

        return ans;

    }
}
