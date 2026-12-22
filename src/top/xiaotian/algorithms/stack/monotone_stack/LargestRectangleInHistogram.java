package top.xiaotian.algorithms.stack.monotone_stack;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * 84. 柱状图中最大的矩形
 * 给定 n 个非负整数，用来表示柱状图中各个柱子的高度。每个柱子彼此相邻，且宽度为 1 。
 *
 * 求在该柱状图中，能够勾勒出来的矩形的最大面积。
 *
 *
 *
 * 示例 1:
 *       #
 *     # #
 *     # #
 *     # #   #
 * #   # # # #
 * # # # # # #
 * 输入：heights = [2,1,5,6,2,3]
 * 输出：10
 * 解释：最大的矩形为图中红色区域，面积为 10
 * 示例 2：
 *
 *
 *
 * 输入： heights = [2,4]
 * 输出： 4
 *
 *
 * 提示：
 *
 * 1 <= heights.length <=105
 * 0 <= heights[i] <= 104
 *
 * @author lichuangbo
 * @date 2022/9/15
 */
public class LargestRectangleInHistogram {

    /**
     * 暴力解法
     * 求柱子围成的最大矩形面积，首先合法矩形有两个硬性条件
     * 1. 底部要连续，不能中断
     * 2. 高，不能超过柱子区间中最矮的那个
     *
     * 以每个柱子作为矩形的高度，向右扩展尽可能宽的区间，计算各自组成的面积，从中取得最大值
     * 时间 O(n2)
     * 空间 O(1)
     *
     * 可优化的点
     * 很多区间可以不必要单独算。比如区间[i, j]的最小值如果是 heights[k]，那么只要区间还包含 k 且不引入更矮的柱子，最小高度就不变。
     */
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int maxArea = 0;
        for (int l = 0; l < n; l++) {
            int minHeight = heights[l];
            // 枚举右边界
            for (int r = l; r < n; r++) {
                // 最小高度取决于最低的柱子
                minHeight = Math.min(minHeight, heights[r]);
                // 计算面积
                int width = r - l + 1;
                int area = minHeight * width;
                maxArea = Math.max(maxArea, area);
            }
        }
        return maxArea;
    }

    /**
     * 角度转换
     * 每根柱子只作为最小高度计算一次，枚举每个柱子作为最小高度能组成的面积，从中取最大值
     * 从当前柱子出发，向左右扩展
     * 矩形能往左延伸的条件是左边的柱子不低于 h（>= h）。只要满足，矩形就能把左边这根柱子"盖住"；不满足，说明矩形盖不住了，得停止
     *
     * 可优化的点
     * 对每根柱子，都重新向左右扫一遍。但是向左找"第一个比 h 矮的"这个过程，很多柱子的结果是可以复用的。单调栈非常擅长这类工作
     */
    public int largestRectangleArea2(int[] heights) {
        int n = heights.length;
        int maxArea = 0;
        for (int i = 0; i < n; i++) {
            int h = heights[i];

            int left = i;
            while (left > 0 && heights[left - 1] >= h)
                left--;
            int right = i;
            while (right < n - 1 && heights[right + 1] >= h)
                right++;

            maxArea = Math.max(maxArea, h * (right - left + 1));
        }
        return maxArea;
    }

    /**
     * 单调栈
     * 时间 O(n)
     * 空间 O(n)
     */
    public int largestRectangleArea3(int[] heights) {
        int n = heights.length;
        // 预处理数组： l[i] 代表位置 i 左边最近一个比其矮的位置（初始值为 −1，左边没有比它更矮的），r[i] 代表位置 i 右边最近一个比其小的位置（初始值为 n，同理）
        int[] l = new int[n], r = new int[n];
        Arrays.fill(l, -1);
        Arrays.fill(r, n);
        Deque<Integer> d = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            // 栈顶柱子比当前柱子高：当前柱子 i 就是栈顶柱子"右边第一个更矮的"，那就更新栈顶柱子的右边界
            while (!d.isEmpty() && heights[d.peekLast()] > heights[i])
                r[d.pollLast()] = i;
            d.addLast(i);
        }
        d.clear();
        for (int i = n - 1; i >= 0; i--) {
            while (!d.isEmpty() && heights[d.peekLast()] > heights[i])
                l[d.pollLast()] = i;
            d.addLast(i);
        }

        int maxArea = 0;
        for (int i = 0; i < n; i++) {
            int h = heights[i], left = l[i], right = r[i];
            maxArea = Math.max(maxArea, (right - left - 1) * h);
        }
        return maxArea;
    }
}
