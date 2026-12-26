class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> list = new ArrayList<>();
        int[] bulb = new int[101];
        for (int n : bulbs) {
            if (bulb[n] == 1) {
                bulb[n] = 0;
            } else {
                bulb[n] = 1;
            }
        }

        for (int i = 0; i < bulb.length; i++) {
            if (bulb[i] == 1) {
                list.add(i);
            }
        }
        return list;
    }
}