package 设计哈希映射;

import 设计哈希集合.MyHashSet;

/**
 * 不使用任何内建的哈希表库设计一个哈希映射
 * 具体地说，你的设计应该包含以下的功能
 * put(key, value)：向哈希映射中插入(键,值)的数值对。如果键对应的值已经存在，更新这个值。
 * get(key)：返回给定的键所对应的值，如果映射中不包含这个键，返回-1。
 * remove(key)：如果映射中存在这个键，删除这个数值对。
 *
 * 示例1：
 * MyHashMap hashMap = new MyHashMap();
 * hashMap.put(1, 1);          
 * hashMap.put(2, 2);        
 * hashMap.get(1);            // 返回 1
 * hashMap.get(3);            // 返回 -1 (未找到)
 * hashMap.put(2, 1);         // 更新已有的值
 * hashMap.get(2);            // 返回 1
 * hashMap.remove(2);         // 删除键为2的数据
 * hashMap.get(2);            // 返回 -1 (未找到)
 *
 * Created by Garden on 2020-11-10 21:32
 */
public class MyHashMap {

    //声明取模标准
    private int modeBase;
    //声明桶数组
    private Bucket[] buckets;

    /** Initialize your data structure here. */
    public MyHashMap() {
        this.modeBase = 997;
        this.buckets = new Bucket[this.modeBase];
    }

    /** value will always be non-negative. */
    public void put(int key, int value) {
        int hash = hash(key);
        if (null == this.buckets[hash]) {
            //空桶
            //构建桶，即伪头节点
            this.buckets[hash] = new Bucket(-1,-1);
            //伪头节点链接新节点
            this.buckets[hash].next = new Bucket(key,value);
        }else {
            //非空桶
            //遍历链表，查找目标节点的前一节点
            Bucket preNode = this.buckets[hash];
            while (null != preNode.next) {
                //若目标节点存在，则更新值
                if (key == preNode.next.key) {
                    preNode.next.value = value;
                    return;
                }
                preNode = preNode.next;
            }
            //最后节点链接新节点
            preNode.next = new Bucket(key,value);
        }
    }

    /** Returns the value to which the specified key is mapped, or -1 if this map contains no mapping for the key */
    public int get(int key) {
        int hash = hash(key);
        if (null != this.buckets[hash]) {
            //遍历链表，查找目标节点
            Bucket curNode = this.buckets[hash];
            while (null != curNode) {
                if (key == curNode.key) {
                    return curNode.value;
                }
                curNode = curNode.next;
            }
        }
        return -1;
    }

    /** Removes the mapping of the specified value key if this map contains a mapping for the key */
    public void remove(int key) {
        int hash = hash(key);
        if (null != this.buckets[hash]) {
            //非空桶
            //遍历链表，查找目标节点的前一节点
            Bucket preNode = this.buckets[hash];
            while (null != preNode.next) {
                //若目标节点存在，则删除节点
                if (key == preNode.next.key) {
                    Bucket targetNode = preNode.next;
                    preNode.next = targetNode.next;
                    targetNode.next = null;
                    return;
                }
                preNode = preNode.next;
            }
        }
    }

    //声明hash函数
    public int hash(Integer key) {
        return (key % this.modeBase);
    }

    //声明桶数据结构类
    // 使用链表，方便插入，删除
    // 自定义链表节点
    class Bucket {
        private int key;
        private int value;
        private Bucket next;
        public Bucket(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

}
