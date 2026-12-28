class Solution {

    public String encode(List<String> strs) {

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < strs.size(); i++) {
            sb.append(strs.get(i).length());
            sb.append("#");
            sb.append(strs.get(i));
        }
        return sb.toString();
    }

    public List<String> decode(String str) {

        List<String> ans = new ArrayList<>();

        int i = 0;
        while (i < str.length()) {
            //IMPORTANT --- line 22
            int j = i + str.substring(i).indexOf('#');
            //System.out.println("j = " + j + " i = " + i + " str = " + str);
            int len = Integer.parseInt(str.substring(i, j)); //exclude '#'
            String s = str.substring(j+1, j+len+1);
            
            i = j + len + 1;
            //System.out.println("j = " + j + " len = " + len + " s = " + s + " i = " + i + " str = " + str);
            ans.add(s);
        }
        return ans;
    }
}
