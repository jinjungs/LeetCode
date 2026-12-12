class Solution {
    public int deleteAndEarn(int[] nums) {
        Map<Integer, Integer> score = new HashMap<>();
        for (int num : nums) {
            score.put(num, score.getOrDefault(num, 0) + num);
        }

        List<Integer> li = new ArrayList<>(score.keySet());
        Collections.sort(li);

        Map<Integer, Integer> dp = new HashMap<>();
        int res = 0;

        for (int i = 0; i < li.size(); i++) {
            int num = li.get(i);
            int curr = score.get(num);
            
            int max = curr;
            
            if (i > 1) {
                max = curr + score.get(li.get(i-2));    
            }   

            int take;
            if (i > 0 && li.get(i-1) == (num - 1)) {
                take = curr + (i > 1 ? dp.get(li.get(i-2)) : 0);
            } else {
                take = curr + (i > 0 ? dp.get(li.get(i-1)) : 0);
            }

            int skip = i > 0 ? dp.get(li.get(i - 1)) : 0;
            int best = Math.max(take, skip);
            
            dp.put(num, best);
            res = Math.max(res, best);
        }

        return res;
    }
}
