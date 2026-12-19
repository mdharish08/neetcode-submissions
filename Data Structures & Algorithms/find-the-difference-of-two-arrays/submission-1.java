class Solution {
    public List<List<Integer>> findDifference(int[] nums1, int[] nums2) {
        List<List<Integer>> ans = new ArrayList<>();
        Map<Integer,Boolean> mp1 = new HashMap<>(), mp2 = new HashMap<>();

        for(int i : nums1){
            mp1.put(i, true);
        }
        for(int i : nums2){
            mp2.put(i, true);
        }
        ans.add(getData(mp1,mp2));
        ans.add(getData(mp2,mp1));
        return ans;
    }

    private List<Integer> getData(Map<Integer,Boolean> cur ,Map<Integer,Boolean> another){
         List<Integer> val = new ArrayList<>();
        for(int i : cur.keySet()){
            if(!another.containsKey(i)){
                val.add(i);
            }
        }
        return val;
    }
}