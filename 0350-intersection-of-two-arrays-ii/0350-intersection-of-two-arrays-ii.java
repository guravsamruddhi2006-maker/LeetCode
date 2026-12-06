

class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {

        HashMap<Integer, Integer> map1 = new HashMap<>();

        // Step 1: Store frequency of nums1 elements
        for (int num : nums1) {
            map1.put(num, map1.getOrDefault(num, 0) + 1);
        }

        int i = 0;
        int[] arr = new int[Math.min(nums1.length, nums2.length)];

        // Step 2: Traverse nums2
        for (int num : nums2) {

            if (map1.containsKey(num) && map1.get(num) > 0) {

                arr[i++] = num;

                // Decrease frequency
                map1.put(num, map1.get(num) - 1);
            }
        }

        // Step 3: Return only filled elements
        return Arrays.copyOf(arr, i);
    }
}
