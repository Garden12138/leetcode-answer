package 打开转盘锁;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

/**
 * 你有一个带有四个圆形拨轮的转盘锁。每个拨轮都有10个数字： '0', '1', '2', '3', '4', '5', '6', '7', '8', '9' 。每个拨轮可以自由旋转：例如把 '9' 变为  '0'，'0' 变为 '9' 。每次旋转都只能旋转一个拨轮的一位数字。
 * 锁的初始数字为 '0000' ，一个代表四个拨轮的数字的字符串。
 * 列表 deadends 包含了一组死亡数字，一旦拨轮的数字和列表里的任何一个元素相同，这个锁将会被永久锁定，无法再被旋转。
 * 字符串 target 代表可以解锁的数字，你需要给出最小的旋转次数，如果无论如何不能解锁，返回 -1。
 *
 * 示例1：
 * 输入：deadends = ["0201","0101","0102","1212","2002"], target = "0202"
 * 输出：6
 * 解释：
 * 可能的移动序列为 "0000" -> "1000" -> "1100" -> "1200" -> "1201" -> "1202" -> "0202"。
 * 注意 "0000" -> "0001" -> "0002" -> "0102" -> "0202" 这样的序列是不能解锁的，
 * 因为当拨动到 "0102" 时这个锁就会被锁定
 *
 * 示例2：
 * 输入: deadends = ["8888"], target = "0009"
 * 输出：1
 * 解释：
 * 把最后一位反向旋转一次即可 "0000" -> "0009"。
 *
 * 示例3：
 * 输入: deadends = ["8887","8889","8878","8898","8788","8988","7888","9888"], target = "8888"
 * 输出：-1
 * 解释：
 * 无法旋转到目标数字且不被锁定。
 *
 * 示例4：
 * 输入: deadends = ["0000"], target = "8888"
 * 输出：-1
 *
 * Created by Garden on 2020-08-30 15:29
 */
public class Solution24 {

    public int openLock(String[] deadends, String target) {
        //死亡数字辅助集合，将死亡数组转换为死亡集合，易于用于判断出队节点值是否为死亡数字
        Set<String> dead = new HashSet();
        for (String d: deadends) dead.add(d);
        //已搜索节点辅助集合，用于判断入队时节点是否已搜索过，初始化根节点
        Set<String> seen = new HashSet();
        seen.add("0000");
        //BFS辅助队列，初始化根节点以及每轮结束标志null
        Queue<String> queue = new LinkedList();
        queue.offer("0000");
        queue.offer(null);
        //初始化深度即旋转次数
        int depth = 0;
        //若队列不为空，则队首节点出队，
        // 若出队节点为空则递增深度且下一个节点不为空增加结束标志null；
        // 若出队节点不为空且等于目标节点，则返回深度
        // 若出队节点不为空且不等于目标节点，则获取出队节点的邻居（8个）且未搜索过的节点入队
        while (!queue.isEmpty()) {
            String node = queue.poll();
            if (node == null) {
                depth++;
                if (queue.peek() != null)
                    queue.offer(null);
            } else if (node.equals(target)) {
                return depth;
            } else if (!dead.contains(node)) {
                for (int i = 0; i < 4; ++i) {
                    for (int d = -1; d <= 1; d += 2) {
                        //对于环遍历，下一个元素 = （当前元素 + 偏移量 + 长度）% 长度
                        int y = ((node.charAt(i) - '0') + d + 10) % 10;
                        String nei = node.substring(0, i) + ("" + y) + node.substring(i+1);
                        if (!seen.contains(nei)) {
                            seen.add(nei);
                            queue.offer(nei);
                        }
                    }
                }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Solution24 solution24 = new Solution24();
        System.err.println(solution24.openLock(new String[]{"0201","0101","0102","1212","2002"},"0202"));
    }

}
