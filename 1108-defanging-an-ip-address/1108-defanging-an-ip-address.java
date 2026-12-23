// class Solution {
//     public String defangIPaddr(String address) {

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
    public String defangIPaddr(String address) {
        return address.replace(".", "[.]");
    }

}
