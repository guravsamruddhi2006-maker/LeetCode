
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {

        boolean[] state = new boolean[101];

        // Step 1: Toggle the bulbs
        for (int num : bulbs) {
            state[num] = !state[num];
        }

        // Step 2: Collect bulbs that are ON
        List<Integer> result = new ArrayList<>();

        for (int i = 1; i <= 100; i++) {
            if (state[i]) {
                result.add(i);
            }
        }

        return result;
    }
}