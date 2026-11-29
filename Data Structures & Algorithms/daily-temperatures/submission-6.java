class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int n = temperatures.length;
        int[] result = new int[n];
        int[] stack = new int[n];
        int top = 0;
        
        for (int i = 0; i < temperatures.length; i++) {
            while (top > 0 && temperatures[i] > temperatures[stack[top - 1]]) {
                int oldIndex = stack[--top];
                result[oldIndex] = i - oldIndex;
            }
            
            stack[top++] = i;
        }

        return result;
    }
}
