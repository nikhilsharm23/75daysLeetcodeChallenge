
class Solution {
    public ListNode swapNodes(ListNode head, int k) {

        ListNode first = head;

        for(int i = 1; i < k; i++){
            first = first.next;
        }

        int n = 0;
        ListNode temp = head;

        while(temp != null){
            n++;
            temp = temp.next;
        }

        ListNode second = head;

        for(int i = 1; i < n-k+1; i++){
            second = second.next;
        }

        int tempVal = first.val;
        first.val = second.val;
        second.val = tempVal;

        return head;
    }
}
