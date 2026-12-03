class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> numCount = new HashMap<>();
        for(int i = 0; i < nums.length; i++)
        {
            numCount.put(nums[i], numCount.getOrDefault(nums[i], 0)+1);
        }

        List<int[]> mapToList = new ArrayList<>();
        for(Map.Entry<Integer, Integer> pair : numCount.entrySet())
        {
            mapToList.add(new int[] {pair.getValue(), pair.getKey()});
        }

        mapToList.sort((a, b) -> b[0] - a[0]);

        int[] res = new int[k];
        for(int i = 0; i < k; i++)
        {
            res[i] = mapToList.get(i)[1];
        }
        return res;
    }
}
