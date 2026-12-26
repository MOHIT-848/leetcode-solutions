class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int bulb : bulbs) {
            freq.put(bulb, freq.getOrDefault(bulb, 0) + 1);
        }

        List<Integer> res = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            if (entry.getValue() % 2 == 1) {
                res.add(entry.getKey());
            }
        }

        Collections.sort(res);
        return res;
    }
}