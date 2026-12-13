// Geeks class with functions insert and freq
// insert : to insert element into ArrayList
// freq : function to count frequency of element
class Geeks {

    public static void insert(ArrayList<Character> clist, char c) {
        clist.add(c);
    }

    public static void freq(ArrayList<Character> clist, char c) {
        if(clist.contains(c)) {
            System.out.println(Collections.frequency(clist, c));
        }
        else {
            System.out.println(-1);
        }
    }
}