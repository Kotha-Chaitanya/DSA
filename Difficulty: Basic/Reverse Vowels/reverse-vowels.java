class Solution {
    public String modify(String s) {
        StringBuilder sb = new StringBuilder(s);

        int i = 0;
        int j = s.length() - 1;

        while(i < j)
        {
            if(sb.charAt(i) != 'a' && sb.charAt(i) != 'e' &&
               sb.charAt(i) != 'i' && sb.charAt(i) != 'o' &&
               sb.charAt(i) != 'u')
            {
                i++;
                continue;
            }

            if(sb.charAt(j) != 'a' && sb.charAt(j) != 'e' &&
               sb.charAt(j) != 'i' && sb.charAt(j) != 'o' &&
               sb.charAt(j) != 'u')
            {
                j--;
                continue;
            }

            char temp = sb.charAt(i);
            sb.setCharAt(i, sb.charAt(j));
            sb.setCharAt(j, temp);

            i++;
            j--;
        }

        return sb.toString();
    }
}