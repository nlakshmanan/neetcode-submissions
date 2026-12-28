class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        
        int n = gas.length;
        int netGas = 0; //gas required to go from i to i+1
        int gasInTank= 0;
        int startingStation = 0;
        int totalGasConsumed = 0;
        int totalGasForTrip = 0;
        for (int i = 0; i< n; i++) {
            netGas = gas[i] - cost[i];
            totalGasForTrip += netGas;
            totalGasConsumed += netGas;

            if (totalGasConsumed < 0) {
                startingStation = i+1;
                totalGasConsumed = 0;
            }
        }

        return totalGasForTrip < 0 ? -1 : startingStation;
    }
}
