class Solution {
    public boolean isAnagram(String s, String t) {
        //  approach-1
        //         if(!s.length==t.length){
        //             return false;
        //         }
        //         Char[] charArr1 = s.toCharArray();
        //         char[] charArr2 = t.toCharArray();
        //         Arrays.sort(charArr1);
        //         Arrays.sort(charArr2);
        //         return Arrays.equals(charArr1, charArr2);

        // approach-2
        if (s.length() != t.length()) {
            return false;
        }
        Map<Character, Integer> countS = new HashMap<>();
        Map<Character, Integer> countT = new HashMap<>();
        for (int i = 0; i < s.toCharArray().length; i++) {
            Character elementS = s.charAt(i);
            Character elementT = t.charAt(i);

            countS.put(elementS, countS.getOrDefault(elementS, 0) + 1);
            countT.put(elementT, countT.getOrDefault(elementT, 0) + 1);
        }
        return countS.equals(countT);
        
    }
}
