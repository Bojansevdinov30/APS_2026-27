package LeetCode.Hashing;

import java.util.HashMap;

public class LinkedListCycle {


    class ListNode {
        int val;
        ListNode next;

        ListNode(int x) {
            val = x;
            next = null;
        }
    }

    public boolean hasCycle(ListNode head) {
        HashMap<ListNode, Integer> map = new HashMap<>();
        ListNode temp = head;
        map.put(temp, temp.val);
        while(temp.next != null){
            temp = temp.next;
            if(map.get(temp) != null){
                return true;
            }
            map.put(temp, temp.val);
        }
        return false;
    }

}
