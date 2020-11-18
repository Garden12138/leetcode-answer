package 同构字符串;

import java.util.HashMap;
import java.util.Map;

/**
 * 给定两个字符串 s 和 t，判断它们是否是同构的。
 * 如果 s 中的字符可以被替换得到 t ，那么这两个字符串是同构的。
 * 所有出现的字符都必须用另一个字符替换，同时保留字符的顺序。两个字符不能映射到同一个字符上，但字符可以映射自己本身。
 *
 * 示例1：
 * 输入: s = "egg", t = "add"
 * 输出: true
 *
 * 示例2：
 * 输入: s = "foo", t = "bar"
 * 输出: false
 *
 * 示例3：
 * 输入: s = "paper", t = "title"
 * 输出: true
 *
 * 说明:
 * 你可以假设 s 和 t 具有相同的长度。
 *
 * Created by Garden on 2020-11-18 09:32
 */
public class Solution67 {

    public boolean isIsomorphic(String s, String t) {
        //s -> t 和 t -> s 都是同构
        return isIsomorphicHelper(s,t) && isIsomorphicHelper(t,s);
    }

    public boolean isIsomorphicHelper(String s, String t) {
        //使用哈希映射辅助实现
        Map<Character,Character> map = new HashMap<>();
        //同时遍历字符，若不存在哈希映射，则保存当前字符映射关系；若存在哈希映射，对比映射值，不相同则无法同构
        for (int i = 0; i < s.length(); i++) {
            char sChar = s.charAt(i);
            char tChar = t.charAt(i);
            if (map.containsKey(sChar)) {
                if (map.get(sChar) != tChar) {
                    return false;
                }
            }else {
                map.put(sChar,tChar);
            }
        }
        return true;
    }

}
