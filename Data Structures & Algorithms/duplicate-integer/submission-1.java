class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashSet s = new HashSet();
        for (Integer i : nums) {
            if (!s.add(i)) {
                return true;
            }
        }
        return false;
    }
}