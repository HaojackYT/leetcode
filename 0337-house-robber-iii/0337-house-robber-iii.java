/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
// Iterative DFS Postorder Traversal
// Time & Space Complexity: O(n)

class Solution {

    class NodeState {
        TreeNode node;
        int withRoot;
        int withoutRoot;
        int state; // 0: left, 1: right

        NodeState(TreeNode node, int withRoot, int withoutRoot, int state) {
            this.node = node;
            this.withRoot = withRoot;
            this.withoutRoot = withoutRoot;
            this.state = state;
        }
    }

    public int rob(TreeNode root) {
        Stack<NodeState> stack = new Stack<>();
        stack.push(new NodeState(root, root.val, 0, 0));

        int answer = 0;
        while (!stack.isEmpty()) {
            NodeState current = stack.peek();

            if (current.state == 0) {

                if (current.node.left != null) {
                    stack.push(new NodeState(
                            current.node.left, current.node.left.val, 0, 0));
                }
                current.state++;

            } else if (current.state == 1) {

                if (current.node.right != null) {
                    stack.push(new NodeState(
                            current.node.right, current.node.right.val, 0, 0));
                }
                current.state++;

            } else {
                // Remove the current node that is being processed
                stack.pop();

                if (!stack.isEmpty()) {

                    stack.peek().withoutRoot += Math.max(
                            current.withRoot, current.withoutRoot);
                    // current.node.val + withoutRoot
                    stack.peek().withRoot += current.withoutRoot;

                } else {
                    answer = Math.max(current.withRoot, current.withoutRoot);
                }

            }
        }

        return answer;
    }
}

// Recursive DFS Postorder Traversal
// Time & Space Complexity: O(n)

// class Solution {

//     class Pair<K, V> {
//         K first;
//         V second;

//         Pair(K first, V second) {
//             this.first = first;
//             this.second = second;
//         }
//     }

//     public int rob(TreeNode root) {
//         Pair<Integer, Integer> answer = robHelper(root);
//         return Math.max(answer.first, answer.second);
//     }

//     public Pair<Integer, Integer> robHelper(TreeNode node) {
//         if (node == null) {
//             return new Pair<>(0, 0);
//         }

//         Pair<Integer, Integer> left_subtree = robHelper(node.left);
//         Pair<Integer, Integer> right_subtree = robHelper(node.right);

//         // The current node's value + the maximum total value that can be robbed
//         // from the left and right subtrees without the current node's children
//         int with_root = node.val + left_subtree.second + right_subtree.second;

//         // The maximum total value that can be robbed from the left and right subtrees
//         // including the the current node's children
//         int without_root = Math.max(left_subtree.first, left_subtree.second) +
//                 Math.max(right_subtree.first, right_subtree.second);

//         return new Pair<>(with_root, without_root);
//     }
// }