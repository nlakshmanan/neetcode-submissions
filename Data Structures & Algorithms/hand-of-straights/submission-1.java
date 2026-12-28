class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {

        //Put each elements in the HashMap
        HashMap<Integer,Integer> map = new HashMap<>();
        int n = hand.length;

        if (n % groupSize != 0) {
            return false;
        }

        for (int i = 0; i<n; i++) {
            map.putIfAbsent(hand[i], 0);
            map.put(hand[i], map.get(hand[i]) + 1);
        }

        //Sort the cards
        Arrays.sort(hand);

        //Process greedily

        for (int i = 0; i<n; i++) {
            if (map.get(hand[i]) > 0) {
                int minValue = hand[i];
                int groupIdx = 0;
                //System.out.println(" Next Min Start Value " + minValue);
                while (groupIdx < groupSize) {
                    
                    if (map.containsKey(minValue) && map.get(minValue) > 0) {
                        //System.out.println(" Updating " "
                        map.put(minValue, map.get(minValue) - 1);
                        minValue++;
                        groupIdx++;
                    } else {
                        return false;
                    }
                }
            }
        }
         
        
        

        return true;
        
    }
}
