class Solution {
    public List<Integer> luckyNumbers(int[][] arr) {
        int maxOfRowMins = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            int rowMin = Integer.MAX_VALUE;
            for (int j = 0; j < arr[i].length; j++) {
                rowMin = Math.min(rowMin, arr[i][j]);
            }
            maxOfRowMins = Math.max(maxOfRowMins, rowMin);
        }
        int minOfColMaxs = Integer.MAX_VALUE;
        for (int j = 0; j < arr[0].length; j++) {
            int colMax = Integer.MIN_VALUE;
            for (int i = 0; i < arr.length; i++) {
                colMax = Math.max(colMax, arr[i][j]);
            }
            minOfColMaxs = Math.min(minOfColMaxs, colMax);
        }
        if (maxOfRowMins == minOfColMaxs) {
            return List.of(maxOfRowMins);
        }  
        return new ArrayList<>();
    }
}
