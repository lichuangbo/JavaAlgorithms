package top.xiaotian.algorithms.backtrack.combination;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * 39. 组合总和
 * 给定一个无重复元素的数组 candidates 和一个目标数 target ，找出 candidates 中所有可以使数字和为 target 的组合。
 * <p>
 * candidates 中的数字可以无限制重复被选取。
 * <p>
 * 说明：
 * <p>
 * 所有数字（包括 target）都是正整数。
 * 解集不能包含重复的组合。
 * 示例 1：
 * <p>
 * 输入：candidates = [2,3,6,7], target = 7,
 * 所求解集为：
 * [
 * [7],
 * [2,2,3]
 * ]
 */
public class CombinationSum {

    /**
     * 回溯法
     * 递归深度决定指数的大小（次方数），每层分支数决定指数的底数
     * 时间   O(n^(T/m))，每层递归最多有 n 个分支，n是candidates数组长度
     * 空间   O(t/m), 递归深度最大为 T / m（每次至少减少 m）,m是candidates数组最小值，计算最差时间复杂度
     */
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> resList = new ArrayList<>();
        help(candidates, target, resList, 0, new LinkedList<>());
        return resList;
    }

    private void help(int[] candidates, int target, List<List<Integer>> resList, int index, LinkedList<Integer> currList) {
        if (target == 0) {
            resList.add(new ArrayList<>(currList));
            return;
        }

        for (int i = index; i < candidates.length; i++) {
            // 循环内提前判断: 提前判断选择这个数字后的状态是否已经无效。如果无效，则根本不选择它，直接跳过本次循环，尝试下一个数字
            if (candidates[i] > target) {
                continue;
            }
            currList.add(candidates[i]);
            help(candidates, target - candidates[i], resList, i, currList);
            currList.removeLast();
        }
    }
}
