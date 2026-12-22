package top.xiaotian.algorithms.twoPointer.slidingWindow;

/**
 * 76. 最小覆盖子串
 * 给你一个字符串 s 、一个字符串 t 。返回 s 中涵盖 t 所有字符的最小子串。如果 s 中不存在涵盖 t 所有字符的子串，则返回空字符串 "" 。
 * <p>
 * <p>
 * <p>
 * 注意：
 * <p>
 * 对于 t 中重复字符，我们寻找的子字符串中该字符数量必须不少于 t 中该字符数量。
 * 如果 s 中存在这样的子串，我们保证它是唯一的答案。
 * <p>
 * <p>
 * 示例 1：
 * <p>
 * 输入：s = "ADOBECODEBANC", t = "ABC"
 * 输出："BANC"
 * 解释：最小覆盖子串 "BANC" 包含来自字符串 t 的 'A'、'B' 和 'C'。
 * 示例 2：
 * <p>
 * 输入：s = "a", t = "a"
 * 输出："a"
 * 解释：整个字符串 s 是最小覆盖子串。
 * 示例 3:
 * <p>
 * 输入: s = "a", t = "aa"
 * 输出: ""
 * 解释: t 中两个字符 'a' 均应包含在 s 的子串中，
 * 因此没有符合条件的子字符串，返回空字符串。
 * <p>
 * <p>
 * 提示：
 * <p>
 * m == s.length
 * n == t.length
 * 1 <= m, n <= 105
 * s 和 t 由英文字母组成
 * <p>
 * <p>
 * 进阶：你能设计一个在 o(m+n) 时间内解决此问题的算法吗？
 */
public class MinimumWindowSubstring {
    /**
     * 滑动窗口
     * ABC
     *  need arr=(A,1) (B,1) (C,1) needCount=3
     * ADOBECODEBANC
     * A
     *  window arr=(A,1) validCount=1
     * D
     *  window arr=(A,1) validCount=1
     * O
     *  window arr=(A,1) validCount=1
     * B
     *  window arr=(A,1) (B,1) validCount=2
     * E
     *  window arr=(A,1) (B,1) validCount=2
     * C
     *  window arr=(A,1) (B,1) (C,1) validCount=3
     *  窗口缩小 left=0 right=6     start=0 minLen=6
     *  window arr=(B,1) (C,1) validCount=2   跑到这里，跳出内层循环，拿到了第一个最短覆盖子串，长度为6
     * O
     *  window arr=(B,1) (C,1) validCount=2
     * D
     *  window arr=(B,1) (C,1) validCount=2
     * E
     *  window arr=(B,1) (C,1) validCount=2
     * B
     *  window arr=(B,2) (C,1) validCount=2
     * A
     *  window arr=(B,2) (C,1) (A,1) validCount=3
     *  窗口缩小，移除DOBEC,left=4,right=11
     *  window arr=(B,1) (A,1) validCount=2 跑到这里，跳出内层循环，拿到了第一个最短覆盖子串，长度为6
     * N
     *  window arr=(B,1) (A,1) validCount=2
     * C
     *  window arr=(B,1) (A,1) (C,1) validCount=3
     *  窗口缩小，移除ODEB,left=9,right=13     start=9，minLen=4
     * 时间 O(n)
     * 空间 O(k) k为t字符串中不同字符的数量
     */
    public String minWindow(String s, String t) {
        // 将 t 中字符的需求量存入 need 数组
        int[] need = new int[128];
        for (char c : t.toCharArray()) {
            need[c]++;
        }
        // need 中不同字符的数量（用于 validCount 判断）
        int needCount = 0;
        for (int count : need) {
            if (count > 0) needCount++;
        }

        int[] window = new int[128];      // 记录窗口内字符出现次数
        int left = 0, right = 0;           // 窗口 [left, right)
        int validCount = 0;                     // 已满足需求的字符种类数
        int start = 0, minLen = Integer.MAX_VALUE; // 记录结果

        while (right < s.length()) {
            // c 是准备移入窗口的字符
            char c = s.charAt(right);
            right++; // 扩大窗口

            // 如果 c 是需要的字符，更新 window 和 validCount
            if (need[c] > 0) {
                window[c]++;
                if (window[c] == need[c]) {
                    validCount++;
                }
            }

            // 当窗口已经包含所有所需字符，尝试收缩左边界
            while (validCount == needCount) {
                // 更新最小子串
                if (right - left < minLen) {
                    start = left;
                    minLen = right - left;
                }

                // d 是将移出窗口的字符
                char d = s.charAt(left);
                left++; // 收缩窗口

                // 如果d是需要的字符，处理validCount和window；不是的话，说明移除这个字符并不影响找到最小覆盖子串
                if (need[d] > 0) {
                    if (window[d] == need[d]) {
                        validCount--; // 移出后，该字符不再满足需求
                    }
                    window[d]--;
                }
            }
        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);
    }
}
