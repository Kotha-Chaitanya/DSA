import java.util.*;

class Solution {
    public static String concatenatedString(String s1, String s2) {
        HashSet<Character> set1 = new HashSet<>();
        HashSet<Character> set2 = new HashSet<>();

        String s = "";

        for(int i = 0; i < s1.length(); i++)
        {
            set1.add(s1.charAt(i));
        }

        for(int i = 0; i < s2.length(); i++)
        {
            set2.add(s2.charAt(i));
        }

        for(int i = 0; i < s1.length(); i++)
        {
            char ch = s1.charAt(i);

            if(!set2.contains(ch))
            {
                s = s + ch;
            }
        }

        for(int i = 0; i < s2.length(); i++)
        {
            char ch = s2.charAt(i);

            if(!set1.contains(ch))
            {
                s = s + ch;
            }
        }

        if(s.length() == 0)
        {
            return "-1";
        }

        return s;
    }
}