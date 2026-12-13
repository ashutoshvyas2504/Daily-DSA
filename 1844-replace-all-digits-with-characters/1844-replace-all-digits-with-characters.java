class Solution {
    public String replaceDigits(String s) {
        // BRUTEFORCE 
        String ans = "";

        for (int i = 0; i < s.length(); i++) {
            if (i % 2 == 0) {
                ans += s.charAt(i);
            } else {
                int digit = s.charAt(i) - '0';
                char ch = (char)(s.charAt(i - 1) + digit);
                ans += ch;
            }
        }

        return ans;
    }
}
        // OPTIMAL 
        // char[] arr = s.toCharArray();

        // for(int i = 1; i < arr.length; i+=2){

        //     int digit = arr[i] - '0';
        //     arr[i] = (char) (arr[i - 1] + digit);
        // }

        // return new String(arr);
      //     }
          // }