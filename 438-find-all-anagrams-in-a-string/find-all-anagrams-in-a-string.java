class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer>list=new ArrayList<>();
        for(int i=0;i<=s.length()-p.length();i++)
        {
            String k=s.substring(i,i+p.length());
            char a[]=k.toCharArray();
            char b[]=p.toCharArray();
            Arrays.sort(a);
            Arrays.sort(b);
            if(Arrays.equals(a,b))
            {
                list.add(i);
            }
        }
        return list;
    }
}