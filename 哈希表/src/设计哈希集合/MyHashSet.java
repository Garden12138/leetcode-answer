package 设计哈希集合;

import java.util.LinkedList;

/**
 * 不使用任何内建的哈希表库设计一个哈希集合
 * 具体地说，你的设计应该包含以下的功能
 * add(value)：向哈希集合中插入一个值。
 * contains(value) ：返回哈希集合中是否存在这个值。
 * remove(value)：将给定值从哈希集合中删除。如果哈希集合中没有这个值，什么也不做。
 *
 * 示例：
 * MyHashSet hashSet = new MyHashSet();
 * hashSet.add(1);        
 * hashSet.add(2);        
 * hashSet.contains(1);    // 返回 true
 * hashSet.contains(3);    // 返回 false (未找到)
 * hashSet.add(2);          
 * hashSet.contains(2);    // 返回 true
 * hashSet.remove(2);          
 * hashSet.contains(2);    // 返回  false (已经被删除)
 *
 * Created by Garden on 2020-11-08 16:41
 */
public class MyHashSet {

    //声明取模标准
    private int modeBase;
    //声明桶数组
    private Bucket[] buckets;

    /** Initialize your data structure here. */
    public MyHashSet() {
        this.modeBase = 997;
        this.buckets = new Bucket[this.modeBase];
        for (int i = 0; i < this.modeBase; i++) {
            buckets[i] = new Bucket();
        }
    }

    public void add(int key) {
        int hashValue = hash(key);
        this.buckets[hashValue].add(key);
    }

    public void remove(int key) {
        int hashValue = hash(key);
        this.buckets[hashValue].remove(key);
    }

    /** Returns true if this set contains the specified element */
    public boolean contains(int key) {
        int hashValue = hash(key);
        return this.buckets[hashValue].contains(key);
    }

    //声明hash函数
    public int hash(Integer key) {
        return (key % this.modeBase);
    }

    //声明桶数据结构类，
    // 使用链表，方便插入，删除
    // 使用LinkedList
    class Bucket {
        //声明LinkedList
        private LinkedList<Integer> container;
        public Bucket() {
            this.container = new LinkedList<>();
        }
        //添加
        public void add(Integer key) {
            //若不存在元素，则添加
            if (!this.container.contains(key)) {
                this.container.addFirst(key);
            }
        }
        //删除
        public void remove(Integer key) {
            this.container.remove(key);
        }
        //是否存在
        public boolean contains(Integer key) {
            return this.container.contains(key);
        }

    }

}
