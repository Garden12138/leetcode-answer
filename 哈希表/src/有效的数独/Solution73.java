package 有效的数独;

import java.util.HashMap;
import java.util.Map;

/**
 * 判断一个 9x9 的数独是否有效。只需要根据以下规则，验证已经填入的数字是否有效即可。
 * 数字 1-9 在每一行只能出现一次。
 * 数字 1-9 在每一列只能出现一次。
 * 数字 1-9 在每一个以粗实线分隔的 3x3 宫内只能出现一次。
 * 数独部分空格内已填入了数字，空白格用 '.' 表示。
 *
 * 示例1：
 * 输入:
 * [
 *   ["5","3",".",".","7",".",".",".","."],
 *   ["6",".",".","1","9","5",".",".","."],
 *   [".","9","8",".",".",".",".","6","."],
 *   ["8",".",".",".","6",".",".",".","3"],
 *   ["4",".",".","8",".","3",".",".","1"],
 *   ["7",".",".",".","2",".",".",".","6"],
 *   [".","6",".",".",".",".","2","8","."],
 *   [".",".",".","4","1","9",".",".","5"],
 *   [".",".",".",".","8",".",".","7","9"]
 * ]
 * 输出: true
 *
 * 示例2：
 * 输入:
 * [
 *   ["8","3",".",".","7",".",".",".","."],
 *   ["6",".",".","1","9","5",".",".","."],
 *   [".","9","8",".",".",".",".","6","."],
 *   ["8",".",".",".","6",".",".",".","3"],
 *   ["4",".",".","8",".","3",".",".","1"],
 *   ["7",".",".",".","2",".",".",".","6"],
 *   [".","6",".",".",".",".","2","8","."],
 *   [".",".",".","4","1","9",".",".","5"],
 *   [".",".",".",".","8",".",".","7","9"]
 * ]
 * 输出: false
 * 解释: 除了第一行的第一个数字从 5 改为 8 以外，空格内其他数字均与 示例1 相同。
 *      但由于位于左上角的 3x3 宫内有两个 8 存在, 因此这个数独是无效的。
 *
 * 说明:
 * 一个有效的数独（部分已被填充）不一定是可解的。
 * 只需要根据以上规则，验证已经填入的数字是否有效即可。
 * 给定数独序列只包含数字 1-9 和字符 '.' 。
 * 给定数独永远是 9x9 形式的。
 *
 * Created by Garden on 2020-11-26 10:17
 */
public class Solution73 {

    public boolean isValidSudoku(char[][] board) {
        //使用哈希映射辅助实现，每行，每列，每个子数独都使用一个哈希映射维护
        Map<Integer,Integer> [] rowMapArr = new Map[9];
        Map<Integer,Integer> [] columnsMapArr = new Map[9];
        Map<Integer,Integer> [] boxMapArr = new Map[9];
        //初始化行，列，子数独哈希映射数组
        for (int i = 0; i < 9; i++) {
            rowMapArr[i] = new HashMap<>();
            columnsMapArr[i] = new HashMap<>();
            boxMapArr[i] = new HashMap<>();
        }
        //遍历
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                char numChar = board[i][j];
                if ('.' != numChar) {
                    int num = (int)numChar;
                    //确定当前单元格所属子数独单索引
                    int boxIndex = (i / 3) * 3 + (j / 3);
                    //给当前单元格所属的行哈希映射，列哈希映射，子数独哈希映射计数
                    rowMapArr[i].put(num,rowMapArr[i].getOrDefault(num,0) + 1);
                    columnsMapArr[j].put(num,columnsMapArr[j].getOrDefault(num,0) + 1);
                    boxMapArr[boxIndex].put(num,boxMapArr[boxIndex].getOrDefault(num,0) + 1);
                    //判断当前单元格所属的行哈希映射，列哈希映射，子数独哈希映射计数是否大于1，是则存在相同，返回false
                    if (rowMapArr[i].get(num) > 1 || columnsMapArr[j].get(num) > 1 || boxMapArr[boxIndex].get(num) > 1) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

}
