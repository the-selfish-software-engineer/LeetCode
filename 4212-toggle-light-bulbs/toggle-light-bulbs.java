class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] on = new boolean[101];
        for (int bulb : bulbs) {
            on[bulb] = !on[bulb];
        }

        List<Integer> result = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            if (on[i]) {
                result.add(i);
            }
        }
        return result;
    }
}


/*class Solution {

   public static List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        var bulbesState = new HashMap<Integer, Boolean>();
        boolean isOff = true;
        for(int i=0;i<bulbs.size();i++){
            Integer bulb = bulbs.get(i);

            if(bulbesState.containsKey(bulb)) bulbesState.remove(bulb);
            else bulbesState.put(bulb, !isOff);
        }
        return  new ArrayList<>(bulbesState.keySet());
    }
    /*
    public static List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        var bulbesState = new HashMap<Integer, Boolean>();
        boolean isOff = true;
        for(int i=0;i<bulbs.size();i++){
            Integer bulb = bulbs.get(i);
            boolean contains = bulbesState.containsKey(bulb);

            if(contains) {
                boolean actualState = bulbesState.get(bulb);
                if(!actualState) bulbesState.remove(bulb);

            } else bulbesState.put(bulb, !isOff);
        }
        return sort(new ArrayList<>(bulbesState.keySet()));
    }
    public static List<Integer> sort(List<Integer> bulbs){
        for(int right=1;right<bulbs.size();right++){
            int left = right-1;
            int previous = bulbs.get(left);
            int actual = bulbs.get(right);
            
            if(previous < actual) continue;

            bulbs.set(left, actual);
            bulbs.set(right, previous);

            right = Math.max(right-2, 0);
        }
        
        return bulbs;

    }
        
}*/