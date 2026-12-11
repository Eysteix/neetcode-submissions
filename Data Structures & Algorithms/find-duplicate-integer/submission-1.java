class Solution {
    public int findDuplicate(int[] nums) {
        List<Integer> numsList = new ArrayList();
        for(int i: nums){
            numsList.add(i);
        };
        Collections.sort(numsList);

        for(int i = 0;i < numsList.size() - 1;i++){
            if(numsList.get(i).equals(numsList.get(i+1))){
                return numsList.get(i);
            };
        };
        return 0;
    }
}
