// class Solution {
//     public boolean isPrefixString(String s, String[] words) {

//         String str = "";

//         for (int i = 0; i < words.length; i++) {

//             str = str + words[i];
//         // Why use .equals() instead of ==?
//             if (str.equals(s)) {
//                 return true;
//             }
//         }
//         return false;
//     }
// }

// //      ==	                               .equals()
// // Compares object references	     Compares string content
// // Checks object identity	         Checks whether characters are equal

class Solution {
    public boolean isPrefixString(String s, String[] words) {

        StringBuilder str = new StringBuilder();

        for (int i = 0; i < words.length; i++) {

            str.append(words[i]);

            if (str.toString().equals(s)) {
                return true;
            }
        }

        return false;
    }
}