/* Structure of Height
class Height {
    int feet;
    int inches;

    // Constructor to initialize the Height object
    Height(int feet, int inches) {
        this.feet = feet;
        this.inches = inches;
    }
}
*/
class Solution {
    public int findMax(ArrayList<Height> arr) {
        int max = Integer.MIN_VALUE;

        for(int i = 0; i < arr.size(); i++) {
            Height h = arr.get(i);

            int con = h.feet * 12 + h.inches;

            max = Math.max(con, max);
        }

        return max;
    }
}