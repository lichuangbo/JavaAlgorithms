package top.xiaotian.algorithms.dp.edit_distance;

/**
 * 72. 编辑距离
 * 给你两个单词 word1 和 word2， 请返回将 word1 转换成 word2 所使用的最少操作数  。
 * <p>
 * 你可以对一个单词进行如下三种操作：
 * <p>
 * 插入一个字符
 * 删除一个字符
 * 替换一个字符
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * 输入：word1 = "horse", word2 = "ros"
 * 输出：3
 * 解释：
 * horse -> rorse (将 'h' 替换为 'r')
 * rorse -> rose (删除 'r')
 * rose -> ros (删除 'e')
 * 示例 2：
 * <p>
 * 输入：word1 = "intention", word2 = "execution"
 * 输出：5
 * 解释：
 * intention -> inention (删除 't')
 * inention -> enention (将 'i' 替换为 'e')
 * enention -> exention (将 'n' 替换为 'x')
 * exention -> exection (将 'n' 替换为 'c')
 * exection -> execution (插入 'u')
 * <p>
 * <p>
 * 提示：
 * <p>
 * 0 <= word1.length, word2.length <= 500
 * word1 和 word2 由小写英文字母组成
 */
public class EditDistance {
    /**
     * 时间 O(m*n)
     * 空间 O(m*n)
     */
    public int minDistance(String word1, String word2) {
        /**
         * word1 horse
         *           i
         * word2 ros
         *         j
         * i j指向的坐标相同，跳过
         * i j指向的坐标不同，有三种选择，删除i（i左移一位 j不变），替换i（i j左移一位），插入（i不变，j左移一位）
         */
        char[] chars1 = word1.toCharArray(), chars2 = word2.toCharArray();
        int len1 = chars1.length, len2 = chars2.length;
        // dp[i][j]表示word1的前i个字符组成的子串与word2的前j个字符组成的子串，要达到相等需要的最少操作数
        // 多开一维空间的必要性：需要考虑空字符串的情况，这样dp[0][j]和dp[i][0]就是边界
        int[][] dp = new int[len1 + 1][len2 + 1];
        // 初始化：dp[i][0]表示的是：word1的前i个字符组成的字符串与空字符串的编辑距离
        for (int i = 0; i <= len1; i++) {
            dp[i][0] = i;
        }
        // 初始化：i=0，word1是空字符串，word1只能新增所有字符
        for (int j = 0; j <= len2; j++) {
            dp[0][j] = j;
        }
        for (int i = 1; i <= len1; i++) {
            for (int j = 1; j <= len2; j++) {
                if (chars1[i - 1] == chars2[j - 1]) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    // 结果来自于左 左上 上三个方向，需要初始化最左和最上
                    dp[i][j] = Math.min(dp[i - 1][j], Math.min(dp[i - 1][j - 1], dp[i][j - 1])) + 1;
                }
            }
        }
        return dp[len1][len2];
    }
}
