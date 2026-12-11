/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        
        List<Integer> sum=new ArrayList<>();
        for(ListNode k:lists){
            while(k!=null){
               sum.add(k.val);
               k=k.next;
            }
        }
        if(sum.size()==0)
        return null;
        Collections.sort(sum);
        ListNode head=new ListNode(sum.get(0));
        ListNode cur=head;
        for(int i=1;i<sum.size();i++){
         cur.next=new ListNode(sum.get(i));
         cur=cur.next;
        }
        return head;
        // if(lists == NULL || lists.length == 0)return null;
        // while(lists.length > 1){
        //     List<ListNode> temp = new ArrayList<>();
        //     for(int i=0; i<lists.length; i+=2){
        //         ListNode l1 = lists[i];
        //         ListNode l2 = i+1 < lists.length ? lists[i+1] : null;
        //         temp.add(mergeLists(l1,;l2));
        //     }
        //     lists = temp.toArray(new ListNode[0]);
        // }        
    }
}