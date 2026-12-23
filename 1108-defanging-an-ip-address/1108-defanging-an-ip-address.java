// class Solution {
//     public String defangIPaddr(String address) {
// using Forloop
// String ans = "";
// for (int i = 0; i < address.length(); i++) {
//   char ch= address.charAt(i);

//     if (ch == '.') {
//         ans = ans + "[.]";
//     } else {
//         ans = ans+ch;
//     }
// }
// return ans;
//     }
// }

// class Solution {
//     public String defangIPaddr(String address) {
//Using StringBuilder optimal approach
//         StringBuilder sb = new StringBuilder ();

//         for (int i = 0; i < address.length(); i++) {

//                  char ch = address.charAt(i);

//                  if(ch == '.'){
//                     sb.append("[.]");
//                  } else {
//                     sb.append(ch);
//                  }

//         }
//         return sb.toString();
//      }
// }

class Solution {
    // Using replace();
    public String defangIPaddr(String address) {
        return address.replace(".", "[.]");
    }

}
