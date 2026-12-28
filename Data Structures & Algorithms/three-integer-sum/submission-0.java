class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        
        List<List<Integer>> ans = new ArrayList<>();
        Arrays.sort(nums);
        /*for (int i : nums) {
            System.out.print(i + " ");
        }
        System.out.println();*/
        int n = nums.length;
        for (int i=0; i<nums.length; i++) {
            
            if (i > 0 && nums[i] == nums[i-1]) {
                continue;
            }
            List<List<Integer>> list = twoSumMultiples(-nums[i], nums, i, i+1, n-1);
            if (list.size() > 0) {
                for (List<Integer> l : list) {
                    ans.add(l);
                }
            }
        }
        return ans;
    }

    List<List<Integer>> twoSumMultiples(int target, int[] nums,int index,  int l, int r) {
        List<List<Integer>> ans = new ArrayList<>();
        while (l < r) {
            //System.out.println( " l = " + l + " r = " + r);
            int value = nums[l] + nums[r];
            if (value == target) {
                List<Integer> list = new ArrayList<>();
                list.add(nums[index]);
                list.add(nums[l]);
                list.add(nums[r]);
                ans.add(list);
                l++;
                r--;
                while ( l < r) {
                    if (nums[l] != nums[l-1]) {
                        break;
                    }
                    l++;
                }
                while ( r >= 0) {
                    if (nums[r] != nums[r+1]) {
                        break;
                    }
                    r--;
                }
                //System.out.println (" l = " + l + " r = " + r);
            } else if (value < target) {
                l++;
            } else {
                r--;
            }
        }
        return ans;
    }
}
