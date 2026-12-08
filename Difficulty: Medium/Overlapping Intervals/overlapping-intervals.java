
class Solution {
    public ArrayList<ArrayList<Integer>> mergeOverlap(int[][] inter) {
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        Arrays.sort(inter, (a, b) -> (a[0] - b[0]));
        for (int i = 0; i < inter.length; i++) {
            int start = inter[i][0];
            int end = inter[i][1];
            if (ans.size() == 0 ||
                ans.get(ans.size() - 1).get(1) < start) {
                ArrayList<Integer> al = new ArrayList<>();
                al.add(start);
                al.add(end);
                ans.add(al);
            }
            else {
                int max = Math.max(
                    ans.get(ans.size() - 1).get(1), end );
                 ans.get(ans.size() - 1).set(1, max);
            }
        }
        return ans;
    }
}
