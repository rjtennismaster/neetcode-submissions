class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int[][] cars = new int[position.length][2];

        // car --> position, speed
        for (int c = 0; c < cars.length; c++) {
            cars[c][0] = position[c];
            cars[c][1] = speed[c];
        }

        // order cars close to target
        Arrays.sort(cars, (a, b) -> b[0] - a[0]);

        double[] stack = new double[cars.length];
        int top = 0;

        for (int[] car : cars) {
            double time = (double) (target - car[0]) / car[1];

            if (top == 0 || time > stack[top - 1]) {
                stack[top++] = time;
            }
        }

        return top;
    }
}
