package top.xiaotian.algorithms.dfs;

import top.xiaotian.util.TreeNode;

/**
 * 543. 二叉树的直径
 * 给定一棵二叉树，你需要计算它的直径长度。一棵二叉树的直径长度是任意两个结点路径长度中的最大值。
 * 这条路径可能穿过也可能不穿过根结点。
 *
 *
 *
 * 示例 :
 * 给定二叉树
 *
 *           1
 *          / \
 *         2   3
 *        / \
 *       4   5
 * 返回 3, 它的长度是路径 [4,2,1,3] 或者 [5,2,1,3]。
 *
 *
 *
 * 注意：两结点之间的路径长度是以它们之间边的数目表示。
 */
public class DiameterOfBinaryTree {

    // 错误：直径的计算不一定经过根节点，所以需要记录所有情况(不经过根)中最大值
    public int diameterOfBinaryTree(TreeNode root) {
        if (root == null) {
            return 0;
        }

        int left = diameterOfBinaryTree(root.left);
        int right = diameterOfBinaryTree(root.right);
        return Math.max(left, right) + 1;
    }

    /**
     * 对于树中的任意一个节点 node，经过该节点的最长路径，
     * 必然是从其左子树中的某个最深节点出发，向上到达 node，再向下到达其右子树中的某个最深节点
     * 所以，将“求任意两节点间的最长路径”转化为“在每个节点处，求其左右子树深度之和的最大值”
     * 时间 O(n)  help 函数会恰好访问二叉树中的每一个节点一次
     * 空间 O(n)  最坏情况下是一个链表
     */
    private int res;
    public int diameterOfBinaryTree2(TreeNode root) {
        dfs(root);
        return res;
    }

    // 方法语义：返回以 node 为根节点的子树的最大深度，单位是“节点数”。
    private int dfs(TreeNode node) {
        // 空节点的深度是 0
        if (node == null) {
            return 0;
        }

        // 以 node.left 为根的左子树的最大深度，以 node.right 为根的右子树的最大深度
        int left = dfs(node.left);
        int right = dfs(node.right);

        // 更新全局最大直径值，经过当前 node 的最长路径长度 = 左子树深度 + 右子树深度
        res = Math.max(left + right, res);

        // 返回当前子树的深度，单位是“节点数”，当前节点自己也要算一层，所以 +1
        return Math.max(left, right) + 1;
    }
}
