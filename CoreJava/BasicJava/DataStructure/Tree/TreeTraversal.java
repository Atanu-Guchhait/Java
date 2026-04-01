package DataStructure.Tree;

import java.util.*;

class TreeNode
{
    int data;
    TreeNode left;
    TreeNode right;
   

    TreeNode()
    {

    }

    TreeNode(int data)
    {
        this.data = data;
    }

    TreeNode(int data,TreeNode left, TreeNode right)
    {
        this.data = data;
        this.left = left;
        this.right = right;
    }

}
class TreeTraversal
{
    public static  List<Integer> inorderTraversal(TreeNode root)
    {
        List<Integer> L = new ArrayList<>();
        if(root == null)
        {
            return L;
        }

        // inorderTraversal(root.left);
        // L.add(root.data);
        // inorderTraversal(root.right);

        L.addAll(inorderTraversal(root.left));
        L.add(root.data);
        L.addAll(inorderTraversal(root.right));

        return L;



    }
    public static void main(String []args)
    {
        TreeNode root = new TreeNode(5);
        TreeNode rootLeft = new TreeNode(2);
        TreeNode rootRight = new TreeNode(10);

        root.left = rootLeft;
        root.right = rootRight;

        System.out.println(root.data);
        System.out.print(inorderTraversal(root));
        

        
    }
}
