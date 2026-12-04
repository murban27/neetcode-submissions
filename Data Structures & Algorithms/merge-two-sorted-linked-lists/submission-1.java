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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2)
    {
    if(list1==null&&list2==null)
    {
        return list1;
    }
    ListNode result=new ListNode();
    result.next=new ListNode();
    mergeTwoLists(result.next,list1,list2);
    return result.next;
    }
    public void mergeTwoLists(ListNode result,ListNode list1,ListNode list2)
    {
        if(list1!=null||list2!=null) {
            if (list1 == null) {
                result.val = list2.val;
                result.next=list2.next;
            } else if (list2 == null) {

                result.val = list1.val;
                result.next=list1.next;
            }
            else if(list1.val>=list2.val)
            {
                result.val=list2.val;
                list2=list2.next;
                result.next=new ListNode();
                mergeTwoLists(result.next,list1,list2);
            }

            else
            {
                result.val=list1.val;
                list1=list1.next;
                result.next=new ListNode();
                mergeTwoLists(result.next,list1,list2);

            }



        }
}
}

