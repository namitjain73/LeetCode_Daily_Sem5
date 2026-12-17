// Last updated: 12/17/2026, 4:32:06 PM
1/**
2 * Definition for singly-linked list.
3 * public class ListNode {
4 *     int val;
5 *     ListNode next;
6 *     ListNode(int x) { val = x; }
7 * }
8 */
9class Solution {
10    public void deleteNode(ListNode node) {
11        while(node != null && node.next != null){
12            node.val = node.next.val;
13            if(node.next.next == null) node.next = null;
14            else node = node.next;
15        }
16        node = null;
17    }
18}