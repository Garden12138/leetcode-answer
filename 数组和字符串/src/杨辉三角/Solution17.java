package 杨辉三角;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 给定一个非负整数 numRows，生成杨辉三角的前 numRows 行。
 *
 * 示例：
 * 输入: 5
 * 输出:
 * [
 * [1],
 * [1,1],
 * [1,2,1],
 * [1,3,3,1],
 * [1,4,6,4,1]
 * ]
 *
 * Created by Garden on 2020/8/20.
 */
public class Solution17 {

    public List<List<Integer>> generate(int numRows) {
        //使用二维数组进行存储，初始化二维数组
        Integer[][] arry = new Integer[numRows][];
        List<List<Integer>> list = new ArrayList<>();
        //每行开始第一位以及最后一位赋值1，如果开始第一位以及最后一位之间存在其他元素，
        //即行数 - 2 > 0，则取该区间并在该区间循环遍历赋值（取该下标下的上一行 + 上一行的前一位）
        for (int i = 0; i < numRows; i++) {
            Integer[] subArry = new Integer[i + 1];
            subArry[0] = 1;
            subArry[(i + 1) - 1] = 1;
            if ((i + 1) - 2 > 0) {
                for(int j = 1; j < (i + 1) - 1; j++) {
                    subArry[j] = arry[i - 1][j] + arry[i - 1][j - 1];
                }
            }
            arry[i] = subArry;
            list.add(Arrays.asList(subArry));
        }
        return list;
    }

    public static void main(String[] args) {
        Solution17 solution17 = new Solution17();
        List<List<Integer>> list = solution17.generate(5);
        list.forEach(subList -> {
            subList.forEach(e -> {
                System.err.print(e + " ");
            });
            System.err.println();
        });
    }

}
