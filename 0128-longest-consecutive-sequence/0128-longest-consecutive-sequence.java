class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> result=new HashSet<>();
        for(int values:nums){
            result.add(values);
        }
        int longestLength=0;
        for(int value:result){
            if(!result.contains(value-1)){
                int currentLength=1;
                int nextValue=value+1;
                while(result.contains(nextValue)){
                    currentLength++;
                    nextValue++;
                }
                longestLength=Math.max(longestLength,currentLength);
            }
        }
        return longestLength;
        
    }
}