class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        int[] count = new int[101];

        for (int i = 0; i < bulbs.size(); i++) {
            int num = bulbs.get(i);
            count[num]++;
        }

        List<Integer> ans = new ArrayList<>();

        for (int i = 1; i <= 100; i++) {
            if (count[i] % 2 == 1) {
                ans.add(i);
            }
        }

        return ans;
    }
}