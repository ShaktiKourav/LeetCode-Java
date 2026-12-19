
class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase().replaceAll("[^a-z0-9]", ""); //mall letter ya digit nahi hai, usko remove kar do.

        String rev = new StringBuilder(s).reverse().toString();

        return s.equals(rev);
    }
}
