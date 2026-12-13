class Solution {
    public String maxNumber(int arr[]) {
        Arrays.sort(arr);

        int i = 0;
        int j = arr.length - 1;

        while(i <= j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }

        StringBuilder n = new StringBuilder();

        for(int k = 0; k < arr.length; k++) {
            n.append(arr[k]);
        }

        return n.toString();
    }
}