/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
//  */
// class Solution {
//     public int getDecimalValue(ListNode head) {
//         ListNode temp = head;
//         long binary = 0;
//         while(temp!=null){
//             binary=binary*10+temp.val;
//             temp=temp.next;
//         }
//         int decimal = 0;
//         int base = 1; 

//         while (binary > 0) {
//             long lastDigit = binary % 10;
//             decimal += lastDigit * base;
//             binary /= 10;
//             base *= 2;
//         }
//         return decimal;
        
//     }
// }

class Solution {
    public int getDecimalValue(ListNode head) {
        int ans = 0;
        ListNode temp = head;
        
        while (temp != null) {
            ans = ans * 2 + temp.val;
            temp = temp.next;
        }
        
        return ans;
    }
}
