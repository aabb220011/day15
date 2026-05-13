package algorithms;

import java.util.HashSet;
import java.util.Set;

/**
 * LeetCode 141: 环形链表
 * 
 * 题目：给你一个链表的头节点 head，判断链表中是否有环。
 * 
 * 示例：
 * 输入：head = [3,2,0,-4], pos = 1（尾部连接到索引1）
 * 输出：true
 */
public class LC141_LinkedListCycle {
    
    public static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
    
    /**
     * 解法1：快慢指针（Floyd判圈算法）
     * 时间复杂度：O(n)
     * 空间复杂度：O(1)
     */
    public boolean hasCycleFloyd(ListNode head) {
        if (head == null || head.next == null) {
            return false;
        }
        
        ListNode slow = head;
        ListNode fast = head.next;
        
        while (slow != fast) {
            if (fast == null || fast.next == null) {
                return false;
            }
            slow = slow.next;
            fast = fast.next.next;
        }
        
        return true;
    }
    
    /**
     * 解法2：哈希表（Set记录已访问节点）
     * 时间复杂度：O(n)
     * 空间复杂度：O(n)
     */
    public boolean hasCycleHashSet(ListNode head) {
        Set<ListNode> visited = new HashSet<>();
        ListNode curr = head;
        
        while (curr != null) {
            if (visited.contains(curr)) {
                return true;
            }
            visited.add(curr);
            curr = curr.next;
        }
        
        return false;
    }
    
    /**
     * 解法3：快慢指针（更简洁写法）
     */
    public boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * 测试代码
     */
    public static void main(String[] args) {
        LC141_LinkedListCycle solution = new LC141_LinkedListCycle();
        
        // 创建有环链表：3 -> 2 -> 0 -> -4，然后 -4 指向 2
        ListNode node1 = new ListNode(3);
        ListNode node2 = new ListNode(2);
        ListNode node3 = new ListNode(0);
        ListNode node4 = new ListNode(-4);
        
        node1.next = node2;
        node2.next = node3;
        node3.next = node4;
        node4.next = node2;  // 形成环
        
        System.out.println("是否有环: " + solution.hasCycle(node1));  // true
        System.out.println("是否有环(HashSet): " + solution.hasCycleHashSet(node1));  // true
        
        // 创建无环链表
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        
        System.out.println("是否有环: " + solution.hasCycle(head));  // false
    }
}