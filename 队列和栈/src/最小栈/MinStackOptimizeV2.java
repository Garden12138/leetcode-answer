package 最小栈;

/**
 * 优化版本V2
 * 链表模拟栈实现
 * Created by Garden on 2020-09-06 15:27
 */
public class MinStackOptimizeV2 {

    //声明链表节点结构
    class Node{
        //元素值
        int value;
        //最小值
        int min;
        //下一节点
        Node next;
        //节点构造
        Node(int x, int min){
            this.value=x;
            this.min=min;
            next = null;
        }
    }
    Node head;
    //每次加入的节点放到头部
    public void push(int x) {
        if(null==head){
            head = new Node(x,x);
        }else{
            //当前值和之前头结点的最小值较小的做为当前的 min
            Node n = new Node(x, Math.min(x,head.min));
            n.next=head;
            head=n;
        }
    }

    public void pop() {
        if(head!=null)
            head =head.next;
    }

    public int top() {
        if(head!=null)
            return head.value;
        return -1;
    }

    public int getMin() {
        if(null!=head)
            return head.min;
        return -1;
    }

}
