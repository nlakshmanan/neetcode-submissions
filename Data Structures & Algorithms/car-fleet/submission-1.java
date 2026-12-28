class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        final int n = position.length;
        int[][] cars = new int[n][];
        

        for(int i=0; i<n; i++) {
            cars[i] = new int[2];
            cars[i][0] = position[i];
            cars[i][1] = speed[i];
        }

        Arrays.sort(cars,(a,b) -> {return Integer.compare(a[0],b[0]);});

        Stack<Double> stack = new Stack<>();
        for (int i=n-1; i>=0; i--) {
            Double timeToFinishLine =  ((double)target - (double)cars[i][0]) / (double)cars[i][1];
            stack.push(timeToFinishLine);
            if (stack.size() >= 2 && stack.peek() <= stack.get(stack.size() - 2)) { //car back has lower time to finish than car front, so it will catch up with the fleet. 
                stack.pop();
            } 
            
        }
        return stack.size();
    }
}
