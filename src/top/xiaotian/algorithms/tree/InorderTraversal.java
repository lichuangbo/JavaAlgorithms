package top.xiaotian.algorithms.tree;

import top.xiaotian.util.TreeNode;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/**
 * 94. 二叉树的中序遍历
 * 给定一个二叉树的根节点 root ，返回 它的 中序 遍历 。
 *
 *
 *
 * 示例 1：
 *
 *
 * 输入：root = [1,null,2,3]
 * 输出：[1,3,2]
 * 示例 2：
 *
 * 输入：root = []
 * 输出：[]
 * 示例 3：
 *
 * 输入：root = [1]
 * 输出：[1]
 *
 *
 * 提示：
 *
 * 树中节点数目在范围 [0, 100] 内
 * -100 <= Node.val <= 100
 *
 *
 * 进阶: 递归算法很简单，你可以通过迭代算法完成吗？
 */
public class InorderTraversal {
    private List<Integer> resList;

    /**
     * 递归
     * 时间 O(n)
     * 空间 O(n) 最坏情况下，树退化为一个链表，递归栈深度为n
     */
    public List<Integer> inorderTraversal(TreeNode root) {
        resList = new ArrayList<>();
        help(root, resList);
        return resList;
    }

    private void help(TreeNode root, List<Integer> resList) {
        if (root == null) {
            return;
        }

        help(root.left, resList);
        resList.add(root.val);
        help(root.right, resList);
    }

    /**
     * 迭代
     * 时间 O(n)
     * 空间 O(n)
     */
    public List<Integer> inorderTraversal2(TreeNode root) {
        Stack<TreeNode> stack = new Stack<>();
        TreeNode curr = root;
        List<Integer> resList = new ArrayList<>();
        while (!stack.isEmpty() || curr != null) {
            while (curr != null) {
                stack.push(curr);
                curr = curr.left;
            }

            TreeNode tmp = stack.pop();
            resList.add(tmp.val);
            curr = tmp.right;
        }
        return resList;
    }
}
