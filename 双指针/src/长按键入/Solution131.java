package 长按键入;

/**
 * 你的朋友正在使用键盘输入他的名字 name。偶尔，在键入字符 c 时，按键可能会被长按，而字符可能被输入 1 次或多次。
 *
 * 你将会检查键盘输入的字符 typed。如果它对应的可能是你的朋友的名字（其中一些字符可能被长按），那么就返回 True。
 *
 * 示例1：
 * 输入：name = "alex", typed = "aaleex"
 * 输出：true
 * 解释：'alex' 中的 'a' 和 'e' 被长按。
 *
 * 示例2：
 * 输入：name = "saeed", typed = "ssaaedd"
 * 输出：false
 * 解释：'e' 一定需要被键入两次，但在 typed 的输出中不是这样。
 *
 * 提示：
 * 1 <= name.length, typed.length <= 1000
 * name 和 typed 的字符都是小写字母
 *
 * @author Garden
 * @date: 2023/4/10 19:29
 */
public class Solution131 {

    public boolean isLongPressedName(String name, String typed) {
        // 使用指针i，j分别代表遍历name与typed字符的指针，
        // 若指向的字符相等则双双向后移一位，
          // 若不相等则判断在typed字符的前一位是否与当前字符相同，相同则证明当前字符为上一个字符的重复字符，j指针向后移一位
            // 若不相等，则返回false
        // 最后若指针i遍历完毕则返回true
        int i = 0, j = 0;
        char[] nameChars = name.toCharArray();
        char[] typedChars = typed.toCharArray();
        while (j < typedChars.length) {
            if (i < nameChars.length && nameChars[i] == typedChars[j]) {
                i++;
                j++;
            } else if (j >0 && typedChars[j - 1] == typedChars[j]) {
                j++;
            } else {
                return false;
            }
        }
        return i == nameChars.length;
    }

}
