package 宝石与石头;

import java.util.HashSet;
import java.util.Set;

/**
 * 给定字符串J代表石头中宝石的类型，和S字符串代表你拥有的石头。中每个字符代表了一种你拥有的石头的类型，你想知道你拥有的石头中有多少是宝石。
 * J中的字母不重复，J和S中的所有字符都是字母。字母区分大小写，因此"a"和"A"是不同类型的石头。
 *
 * 示例1：
 * 输入: J = "aA", S = "aAAbbbb"
 * 输出: 3
 *
 * 示例2：
 * 输入: J = "z", S = "ZZ"
 * 输出: 0
 *
 * 注意：
 * S 和 J 最多含有50个字母。
 *  J 中的字符不重复。
 *
 * Created by Garden on 2020-11-29 15:47
 */
public class Solution75 {

    public int numJewelsInStones(String J, String S) {
        //使用哈希集合辅助实现
        Set<Character> set = new HashSet<>();
        //声明返回值
        int count = 0;
        //遍历J，维护哈希集合
        for (char ch : J.toCharArray()) {
            set.add(ch);
        }
        //遍历S，若存在set中则计数
        for (char ch : S.toCharArray()) {
            if (set.contains(ch)) {
                count++;
            }
        }
        return count;
    }

}
