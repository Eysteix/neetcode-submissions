
class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;
        double[][] cars = new double[n][2];

        // Pair each car's starting position with its time to reach the target
        for (int i = 0; i < n; i++) {
            cars[i][0] = position[i];
            cars[i][1] = (double) (target - position[i]) / speed[i];
        }

        // Sort cars by starting position in descending order (closest to target first)
        Arrays.sort(cars, (a, b) -> Double.compare(b[0], a[0]));

        int fleets = 0;
        double slowestArrivalTime = 0.0;

        for (double[] car : cars) {
            double arrivalTime = car[1];

            // If this car takes strictly longer than the fleet ahead of it,
            // it can never catch up and forms a new fleet.
            if (arrivalTime > slowestArrivalTime) {
                fleets++;
                slowestArrivalTime = arrivalTime;
            }
        }

        return fleets;
    }
}