class Solution {
public:
    vector<vector<string>> groupAnagrams(vector<string>& strs) {

        vector<vector<string>> ret;
        unordered_map<string, vector<string>> map;
        for (int i=0; i<strs.size(); i++) {
            string key = getAnagramKey(strs[i]);
            if (!map.contains(key)) {
                vector<string> temp;
                map[key] = temp;
            }
            map[key].push_back(strs[i]);
        }

        for (auto it=map.begin(); it != map.end(); it++) {
            ret.push_back(it->second);
        }

        return ret;
        
    }

    string getAnagramKey(string s) {
        int alpha[26];
        for (int i=0; i<26; i++) {
            alpha[i] = 0;
        }

        for (int i=0; i<s.length(); i++) {
            alpha[s[i] - 'a']++;
        }

        string ans = "";
        for (int i = 0; i < 26; i++) {
            if (alpha[i] != 0) {
                ans += (char)('a' + i); 
                string num = std::to_string(alpha[i]);
                ans += num;
            }
        }

        return ans;
    }
};
