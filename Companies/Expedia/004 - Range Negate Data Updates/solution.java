class Solution {

    public int[] getFinalData(int[] data, int[][] updates) {
        int n = data.length;

        int[] diff = new int[n + 1];

        for (int[] update : updates) {
            int left = update[0] - 1;
            int right = update[1];

            diff[left] = diff[left] + 1;
            diff[right] = diff[right] - 1;
        }

        int[] result = new int[n];
        int count = 0;

        for (int i = 0; i < n; i++) {
            count = count + diff[i];

            if (count % 2 == 0) {
                result[i] = data[i];
            } else {
                result[i] = -data[i];
            }
        }

        return result;
    }
}
