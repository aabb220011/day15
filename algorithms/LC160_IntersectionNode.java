package algorithms;

import java.util.HashSet;
import java.util.Set;

/**
 * LeetCode 160: 相交链表
 * 
 * 题目：给你两个单链表的头节点 headA 和 headB，找出并返回两个单链表相交的起始节点。
 * 
 * 示例：
 * 输入：listA = [4,1,8,4,5], listB = [5,6,1,8,4,5]
 * 输出：相交节点 8
 */
public class LC160_IntersectionNode {
    
    public static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
    
    /**
     * 解法1：双指针交换路径
     * 
     * 原理：指针pA遍历A+B，指针pB遍历B+A
     *       如果有交点，会在交点相遇
     *       如果没有交点，会在null相遇
     * 
     * 时间复杂度：O(m+n)
     * 空间复杂度：O(1)
     */
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        if (headA == null || headB == null) {
            return null;
        }
        
        ListNode pA = headA;
        ListNode pB = headB;
        
        // 走完自己走对方，相遇点即为交点
        while (pA != pB) {
            pA = (pA == null) ? headB : pA.next;
            pB = (pB == null) ? headA : pB.next;
        }
        
        return pA;
    }
    
    /**
     * 解法2：长度差法
     * 
     * 步骤：
     * 1. 计算两个链表的长度
     * 2. 让较长的链表先走长度差步
     * 3. 然后同时走，第一个相同的节点就是交点
     */
    public ListNode getIntersectionNodeByLength(ListNode headA, ListNode headB) {
        int lenA = getLength(headA);
        int lenB = getLength(headB);
        
        ListNode pA = headA;
        ListNode pB = headB;
        
        // 让较长的链表先走差值步
        if (lenA > lenB) {
            for (int i = 0; i < lenA - lenB; i++) {
                pA = pA.next;
            }
        } else {
            for (int i = 0; i < lenB - lenA; i++) {
                pB = pB.next;
            }
        }
        
        // 同步前进，寻找交点
        while (pA != null && pB != null) {
            if (pA == pB) {
                return pA;
            }
            pA = pA.next;
            pB = pB.next;
        }
        
        return null;
    }
    
    /**
     * 解法3：哈希表
     * 时间复杂度：O(m+n)
     * 空间复杂度：O(m)
     */
    public ListNode getIntersectionNodeHashSet(ListNode headA, ListNode headB) {
        Set<ListNode> visited = new HashSet<>();
        
        // 将链表A的所有节点加入Set
        ListNode p = headA;
        while (p != null) {
            visited.add(p);
            p = p.next;
        }
        
        // 遍历链表B，检查是否在Set中
        p = headB;
        while (p != null) {
            if (visited.contains(p)) {
                return p;
            }
            p = p.next;
        }
        
        return null;
    }
    
    private int getLength(ListNode head) {
        int length = 0;
        ListNode curr = head;
        while (curr != null) {
            length++;
            curr = curr.next;
        }
        return length;
    }
    
    /**
     * 测试代码
     */
    public static void main(String[] args) {
        LC160_IntersectionNode solution = new LC160_IntersectionNode();
        
        // 创建相交链表
        // 公共部分: 8 -> 4 -> 5
        ListNode common = new ListNode(8);
        common.next = new ListNode(4);
        common.next.next = new ListNode(5);
        
        // 链表A: 4 -> 1 -> 公共部分
        ListNode headA = new ListNode(4);
        headA.next = new ListNode(1);
        headA.next.next = common;
        
        // 链表B: 5 -> 6 -> 1 -> 公共部分
        ListNode headB = new ListNode(5);
        headB.next = new ListNode(6);
        headB.next.next = new ListNode(1);
        headB.next.next.next = common;
        
        ListNode intersection = solution.getIntersectionNode(headA, headB);
        System.out.println("相交节点值: " + (intersection != null ? intersection.val : "null"));  // 8
        
        // 测试无相交的情况
        ListNode headC = new ListNode(1, new ListNode(2, new ListNode(3)));
        ListNode headD = new ListNode(4, new ListNode(5, new ListNode(6)));
        intersection = solution.getIntersectionNode(headC, headD);
        System.out.println("相交节点值: " + (intersection != null ? intersection.val : "null"));  // null
    }
}