class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        List<Integer> ans = new ArrayList<>();

        for (int i = 0; i <= 100; i++) {
            int count = 0;

            for (int j = 0; j < bulbs.size(); j++) {
                if (bulbs.get(j) == i) {
                    count++;
                }
            }

            if (count % 2 != 0) {
                ans.add(i);
            }
        }
         return ans;
    }
}