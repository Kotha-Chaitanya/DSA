class Solution {
    public List<Integer> scores(List<Integer> a, List<Integer> b) {
        // code here
        ArrayList<Integer>al=new ArrayList<>();
        int i=0;
        int c1=0;
        int c2=0;
        while(i<a.size())
        {
            if(a.get(i)<b.get(i))
            {
                c2++;
            }
            if(a.get(i)>b.get(i))
            {
                c1++;
            }
            i++;
        }
        al.add(c1);
        al.add(c2);
        return al;
    }
}