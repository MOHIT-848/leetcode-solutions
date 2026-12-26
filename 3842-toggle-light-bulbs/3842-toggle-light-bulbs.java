class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> on = new TreeSet<>();
        for (int bulb : bulbs) {
            if (!on.add(bulb)) {
                on.remove(bulb);
            }
        }
        return new ArrayList<>(on);
    }
}