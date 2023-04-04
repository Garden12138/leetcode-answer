package 找到小镇的法官;

import java.util.stream.IntStream;

/**
 * 小镇里有 n 个人，按从 1 到 n 的顺序编号。传言称，这些人中有一个暗地里是小镇法官。
 *
 * 如果小镇法官真的存在，那么：
 *
 *     小镇法官不会信任任何人。
 *     每个人（除了小镇法官）都信任这位小镇法官。
 *     只有一个人同时满足属性 1 和属性 2 。
 *
 * 给你一个数组 trust ，其中 trust[i] = [ai, bi] 表示编号为 ai 的人信任编号为 bi 的人。
 *
 * 如果小镇法官存在并且可以确定他的身份，请返回该法官的编号；否则，返回 -1 。
 *
 * 示例1：
 * 输入：n = 2, trust = [[1,2]]
 * 输出：2
 *
 * 示例2：
 * 输入：n = 3, trust = [[1,3],[2,3]]
 * 输出：3
 *
 * 示例3：
 * 输入：n = 3, trust = [[1,3],[2,3],[3,1]]
 * 输出：-1
 *
 * 提示：
 * 1 <= n <= 1000
 * 0 <= trust.length <= 104
 * trust[i].length == 2
 * trust 中的所有trust[i] = [ai, bi] 互不相同
 * ai != bi
 * 1 <= ai, bi <= n
 *
 * @author Garden
 * @date: 2023/4/4 21:40
 */
public class Solution125 {

    public int findJudge(int n, int[][] trust) {
        // 计算每个顶点的出度与入度，若小镇法官存在即出度为0，入度为n-1
        int[] out = new int[n];
        int[] in = new int[n];
        for (int[] t : trust) {
            out[t[0] - 1]++;
            in[t[1] - 1]++;
        }
        return IntStream.range(0, n).filter(i -> out[i] == 0 && in[i] == n - 1).map(i -> i + 1).findAny().orElse(-1);
    }

}
