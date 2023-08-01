package 面试题1711单词距离;

import java.util.ArrayList;
import java.util.List;

/**
 * 有个内含单词的超大文本文件，给定任意两个不同的单词，找出在这个文件中这两个单词的最短距离(相隔单词数)。如果寻找过程在这个文件中会重复多次，而每次寻找的单词不同，你能对此优化吗?
 * 示例1：
 * 输入：words = ["I","am","a","student","from","a","university","in","a","city"], word1 = "a", word2 = "student"
 * 输出：1
 *
 * 提示：
 * words.length <= 100000
 *
 */
public class Solution245 {

    public int findClosest(String[] words, String word1, String word2) {
        int ans = Integer.MAX_VALUE;
        List<Integer> l1 = new ArrayList<>();
        List<Integer> l2 = new ArrayList<>();
        for (int i = 0; i < words.length; i++) {
            if (words[i].equals(word1)) {
                l1.add(i);
            }
            if (words[i].equals(word2)) {
                l2.add(i);
            }
        }
        for (int i = 0; i < l1.size(); i++) {
            for (int j = 0; j < l2.size(); j++) {
                int v = l2.get(j) - l1.get(i);
                if (v > 0) {
                    if (v < ans) {
                        ans = v;
                    }
                    break;
                } else {
                    int abs = Math.abs(v);
                    if (abs < ans) {
                        ans = abs;
                    }
                }
            }
        }
        return ans;
    }

    public int findClosest2(String[] words, String word1, String word2) {
        int n = words.length;
        int ans = n;
        int p1 = -1, p2 = -1;
        for (int i = 0; i < n; i++) {
            if (words[i].equals(word1)) {
                p1 = i;
            }
            if (words[i].equals(word2)) {
                p2 = i;
            }
            if (p1 != -1 && p2 != -1) {
                // 已标记目标字符串，计算距离
                ans = Math.min(ans, Math.abs(p1 - p2));
            }
        }
        return ans;
    }

}
