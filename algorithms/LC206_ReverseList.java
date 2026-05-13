
---

## 五、算法代码

### algorithms/LC206_ReverseList.java

```java
package algorithms;

/**
 * LeetCode 206: 反转链表
 * 
 * 题目：给你单链表的头节点 head，请你反转链表，并返回反转后的链表。
 * 
 * 示例：
 * 输入：1 -> 2 -> 3 -> 4 -> 5
 * 输出：5 -> 4 -> 3 -> 2 -> 1
 */
public class LC206_ReverseList {
    
    // 链表节点定义
    public static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
    
    /**
     * 解法1：迭代法（三指针）
     * 时间复杂度：O(n)
     * 空间复杂度：O(1)
     */
    public ListNode reverseListIterative(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        
        while (curr != null) {
            ListNode nextTemp = curr.next;  // 保存下一个节点
            curr.next = prev;               // 反转指针
            prev = curr;                    // prev前进
            curr = nextTemp;                // curr前进
        }
        
        return prev;
    }
    
    /**
     * 解法2：递归法
     * 时间复杂度：O(n)
     * 空间复杂度：O(n) 递归栈
     */
    public ListNode reverseListRecursive(ListNode head) {
        // base case: 空链表或只有一个节点
        if (head == null || head.next == null) {
            return head;
        }
        
        ListNode newHead = reverseListRecursive(head.next);
        head.next.next = head;  // 反转指向
        head.next = null;       // 断开原指向
        
        return newHead;
    }
    
    /**
     * 测试代码
     */
    public static void main(String[] args) {
        LC206_ReverseList solution = new LC206_ReverseList();
        
        // 创建链表：1 -> 2 -> 3 -> 4 -> 5
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);
        
        // 打印原链表
        System.out.print("原链表: ");
        printList(head);
        
        // 反转链表
        ListNode reversed = solution.reverseListIterative(head);
        System.out.print("反转后: ");
        printList(reversed);
    }
    
    private static void printList(ListNode head) {
        ListNode curr = head;
        while (curr != null) {
            System.out.print(curr.val);
            if (curr.next != null) {
                System.out.print(" -> ");
            }
            curr = curr.next;
        }
        System.out.println();
    }
}