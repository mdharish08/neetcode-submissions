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

        List<Integer> val = new ArrayList<>();
        for(int i : mp1.keySet()){
            if(!mp2.containsKey(i)){
                val.add(i);
            }
        }
        ans.add(val);
        val = new ArrayList<>(); 
        for(int i : mp2.keySet()){
            if(!mp1.containsKey(i)){
                val.add(i);
            }
        }
        ans.add(val);
        return ans;
    }
}