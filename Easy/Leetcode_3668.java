package Easy;

import java.util.HashMap;

class Solution {
    public int[] recoverOrder(int[] order, int[] friends) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int[] arr = new int[friends.length];

        for (int i = 0; i < friends.length; i++) {
            map.put(friends[i], i);
        }

        int j = 0;

        for (int i = 0; i < order.length; i++) {
            if (map.containsKey(order[i])) {
                arr[j] = order[i];
                j++;
            }
        }

        return arr;

    }
}