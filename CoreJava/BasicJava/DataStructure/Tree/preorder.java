package DataStructure.Tree;

import java.util.*;

// All Traversal Time complexiety 0(n)
class Tree {
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    static class BinaryTree {
        static int idx = -1;

        public Node buildtree(int nodes[]) {
            idx++;

            if (nodes[idx] == -1) {
                return null;
            }

            Node newNode = new Node(nodes[idx]);
            newNode.left = (buildtree(nodes));
            newNode.right = buildtree(nodes);

            return newNode;

        }
    }

    public static void preorder(Node root) {
        if (root == null) {
            return;
        }
        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    public static void Inorder(Node root) {
        if (root == null) {
            return;
        }
        Inorder(root.left);
        System.out.print(root.data + " ");
        Inorder(root.right);
    }

    public static void PostOrder(Node root) {
        if (root == null) {
            return;
        }
        PostOrder(root.left);
        PostOrder(root.right);
        System.out.print(root.data + " ");
    }

   public static void LevelOrder(Node root)
   {
     Queue<Node> q = new LinkedList<>();
     q.add(root);
     q.add(null);

     while(!q.isEmpty())
     {
        Node curNode = q.remove();

        if(curNode==null)
        {
            System.out.println();
            if(q.isEmpty())
            {
                break;
            }
            else
            {
                q.add(null);
            }
        }
        else
        {
            System.out.print(curNode.data + " ");

            if(curNode.left!=null)
            {
                q.add(curNode.left);
            }

            if(curNode.right!=null)
            {
                q.add(curNode.right);
            }
        }
     }
   }
    
   public static int countOfNodes(Node root)
   {
    if(root==null)
    {
        return 0;
    }

        int leftNodes = countOfNodes(root.left);
        int righhtNodes = countOfNodes(root.right);

        return leftNodes+righhtNodes+1;
   }

    public static void main(String[] args) {
        int nodes[] = { 1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1 };
        BinaryTree b = new BinaryTree();
        Node root = b.buildtree(nodes);
        System.out.println("Pre-Order Traversal Is ....>>");
        preorder(root);
        System.out.println("Inorder Traversal is >>>");
        Inorder(root);
        System.out.println("PostOrder Traversal is >>>");
        PostOrder(root);
        System.out.println("Level Order Traversal is >>>");
        LevelOrder(root);
        System.out.println("Total number of Nodes " + countOfNodes(root));

    }
}
