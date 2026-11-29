class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        int n = asteroids.length;
        int[] stack = new int[n];
        int top = 0;

        for (int a : asteroids) {
            boolean alive = true;
            
            while (top > 0 && alive && a < 0 && stack[top - 1] > 0) {
                int posA = stack[top - 1];
                int negA = Math.abs(a);

                if (posA > negA) {
                    alive = false;
                } else if (posA == negA) {
                    alive = false;
                    top--;
                } else {
                    top--;
                }
            }

            if (alive) {
                stack[top++] = a;
            }
        }

        return Arrays.copyOf(stack, top);
    }
}