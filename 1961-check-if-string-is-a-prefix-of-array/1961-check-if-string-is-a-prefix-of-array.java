class Solution {
    public boolean isPrefixString(String s, String[] words) {

        String str = "";

        for (int i = 0; i < words.length; i++) {

            str = str + words[i];
        // Why use .equals() instead of ==?
            if (str.equals(s)) {
                return true;
            }
        }
        return false;
    }
}

//      ==	                               .equals()
// Compares object references	     Compares string content
// Checks object identity	         Checks whether characters are equal