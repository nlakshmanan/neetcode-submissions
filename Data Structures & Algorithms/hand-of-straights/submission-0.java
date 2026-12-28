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
        //hand = [3,5,6,7], groupSize = 4
        int count = 0;
        while (count < n) {
            int minValue = getNextMinValue(map);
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
            count += groupSize;
        }
        
        

        return true;
        
    }

    public int getNextMinValue(HashMap<Integer,Integer> map) {
        int minValue = Integer.MAX_VALUE;

        for (Map.Entry<Integer,Integer> e : map.entrySet()) {
            
            if (e.getValue() > 0 && minValue > e.getKey()) {
                //System.out.println (" key = " + e.getKey() + " value = " + e.getValue());
                minValue = e.getKey();
            }
        }

        return minValue;
        
    }
}
