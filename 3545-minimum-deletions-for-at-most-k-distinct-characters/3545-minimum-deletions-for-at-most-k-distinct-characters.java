class Solution {
    public int minDeletion(String s, int k) {
        Map<Character, Integer> map = new HashMap<>();
        List<Integer> list = new ArrayList<>();
        int min = 0;
        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        for (char c : map.keySet()) {
            list.add(map.get(c));
        }

        Collections.sort(list);
        if (list.size() <= k) {
            return 0;
        }

        System.out.println(list);

        for (int i = 0; i < list.size(); i++) {
            if (list.size() - i == k) {
                break;
            }
            min += list.get(i);
        }

        return min;
    }
}