class Solution {
    public int maximumPopulation(int[][] logs) {
        int year=0;
        HashMap<Integer, Integer> h=new HashMap<>();
        for(int i=0;i<logs.length;i++)
        {
            for(int j=logs[i][0];j<logs[i][1];j++)
            {
                if(h.containsKey(j)) h.put(j,h.get(j)+1);
                else h.put(j,1);
            }
        }

        int max=0;
        int maxyear=0;
        for(Map.Entry entry: h.entrySet())
        {
            if(max<(int)entry.getValue() || ((int)entry.getValue() == max && (int)entry.getKey() < maxyear)){
                max=(int)entry.getValue();
                maxyear=(int)entry.getKey();
            }
        }

        return maxyear;
    }
}