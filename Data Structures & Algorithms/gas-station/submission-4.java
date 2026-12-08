
class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int n = gas.length;
        int req = 0, available = 0;

        for (int i = 0; i < n; i++) {
            available += gas[i];
            req += cost[i];
        }

        if (req > available) {
            return -1;
        }

        int start = 0;
        int tank = 0;

        for (int i = 0; i < n; i++) {
            tank += gas[i] - cost[i];

            if (tank < 0) {
                start = i + 1;
                tank = 0;
            }
        }

        return start;
    }
}
