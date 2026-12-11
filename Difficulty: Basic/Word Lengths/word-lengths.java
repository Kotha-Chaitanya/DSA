class Solution {
    ArrayList<Integer> wordLengths(String s) {
       ArrayList<Integer> list=new ArrayList<>();
       String w[]=s.split(" ");
       for(int i=0;i<w.length;i++)
       {
           String t=w[i];
           list.add(t.length());
       }
       return list;
        
    }
}