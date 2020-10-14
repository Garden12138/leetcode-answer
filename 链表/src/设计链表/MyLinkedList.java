package 设计链表;

/**
 * 设计链表的实现。您可以选择使用单链表或双链表。单链表中的节点应该具有两个属性：val 和 next。val 是当前节点的值，next 是指向下一个节点的指针/引用。如果要使用双向链表，则还需要一个属性 prev 以指示链表中的上一个节点。假设链表中的所有节点都是 0-index 的。
 * 在链表类中实现这些功能：
 * get(index)：获取链表中第 index 个节点的值。如果索引无效，则返回-1。
 * addAtHead(val)：在链表的第一个元素之前添加一个值为 val 的节点。插入后，新节点将成为链表的第一个节点。
 * addAtTail(val)：将值为 val 的节点追加到链表的最后一个元素。
 * addAtIndex(index,val)：在链表中的第 index 个节点之前添加值为 val  的节点。如果 index 等于链表的长度，则该节点将附加到链表的末尾。如果 index 大于链表长度，则不会插入节点。如果index小于0，则在头部插入节点。
 * deleteAtIndex(index)：如果索引 index 有效，则删除链表中的第 index 个节点。
 *
 * 示例：
 * 设计链表.MyLinkedList linkedList = new 设计链表.MyLinkedList();
 * linkedList.addAtHead(1);
 * linkedList.addAtTail(3);
 * linkedList.addAtIndex(1,2);   //链表变为1-> 2-> 3
 * linkedList.get(1);            //返回2
 * linkedList.deleteAtIndex(1);  //现在链表是1-> 3
 * linkedList.get(1);            //返回3
 *
 * 提示：
 * 所有val值都在 [1, 1000] 之内。
 * 操作次数将在  [1, 1000] 之内。
 * 请不要使用内置的 LinkedList 库。
 *
 * 单链表
 *
 * Created by Garden on 2020/10/14.
 */
public class MyLinkedList {

    /**
     * 链表节点
     */
    class ListNode {
        int val;
        ListNode next;
        public ListNode(int val) {
            this.val = val;
        }
    }

    /**
     * 链表长度
     */
    private int size;
    /**
     * 链表头节点
     */
    private ListNode head;

    /** Initialize your data structure here. */
    public MyLinkedList() {
        this.size = 0;
        this.head = new ListNode(0);
    }

    /** Get the value of the index-th node in the linked list. If the index is invalid, return -1. */
    public int get(int index) {
        //非法索引，返回-1
        if (index < 0 || index >= this.size) {
            return -1;
        }
        //从头节点开始遍历,至目标索引结束
        ListNode currNode = this.head;
        for(int i = 0; i < index + 1; i++) {
            currNode = currNode.next;
        }
        return currNode.val;
    }

    /** Add a node of value val before the first element of the linked list. After the insertion, the new node will be the first node of the linked list. */
    public void addAtHead(int val) {
        this.addAtIndex(0,val);
    }

    /** Append a node of value val to the last element of the linked list. */
    public void addAtTail(int val) {
        this.addAtIndex(this.size,val);
    }

    /** Add a node of value val before the index-th node in the linked list. If index equals to the length of linked list, the node will be appended to the end of linked list. If index is greater than the length, the node will not be inserted. */
    public void addAtIndex(int index, int val) {
        //如果index大于链表长度，则不会插入节点
        if (index > this.size) {
            return;
        }

        if (index < 0) {
            index = 0;
        }

        if (index == 0) {
            ++this.size;
            ListNode currNode = this.head;
            ListNode newNode = new ListNode(val);
            newNode.next = currNode;
            this.head = newNode;
        }

        if (index > 0) {
            ++this.size;
            ListNode preNode = this.head;
            for(int i = 0; i < index; ++i) {
                preNode = preNode.next;
            }
            ListNode newNode = new ListNode(val);
            newNode.next = preNode.next;
            preNode.next = newNode;
            return;
        }
    }

    /** Delete the index-th node in the linked list, if the index is valid. */
    public void deleteAtIndex(int index) {
        //索引越界，不做删除操作
        if (index < 0 || index >= this.size) {
            return;
        }

        if (index == 0) {
            this.size--;
            this.head = this.head.next;
        }else {
            this.size--;
            ListNode preNode = this.head;
            for(int i = 0; i < index; ++i) {
                preNode = preNode.next;
            }
            preNode.next = preNode.next.next;
        }

    }

    public static void main(String[] args) {
        MyLinkedList linkedList = new MyLinkedList();
        linkedList.addAtHead(1);
        linkedList.addAtTail(3);
        linkedList.addAtIndex(1,2);   //链表变为1-> 2-> 3
        System.err.println(linkedList.get(1));            //返回2
        linkedList.deleteAtIndex(1);  //现在链表是1-> 3
        System.err.println(linkedList.get(1));            //返回3
    }

}
