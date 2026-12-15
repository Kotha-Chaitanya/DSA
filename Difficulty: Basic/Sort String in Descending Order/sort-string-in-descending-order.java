import java.util.*;

class Solution {
    public String reverseSort(String s) {
        // code here
        char[] arr = s.toCharArray();

        Arrays.sort(arr);
        String str=new String(arr);
        StringBuilder sb = new StringBuilder(str);

        sb.reverse();

        return sb.toString();
    }
}