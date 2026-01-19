package Binary_Tree;
public class Diameter_Tree {
    public static class Node{
        int data;
        Node left,right;
        public Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }
    }
    public static int Height(Node root){
        if(root==null){
            return 0;
        }
        int lh=Height(root.left);
        int rh=Height(root.right);
        return Math.max(lh,rh)+1;
    }
    public static int Diameter(Node root){
        if(root==null){
            return 0;
        }
        int ld=Diameter(root.left);
        int lh=Height(root.left);
        int rd=Diameter(root.right);
        int rh=Height(root.right);
        int self=lh+rh+1;
        return Math.max(self,Math.max(ld,rd));
    }
    public static void main(String[] args){
        /*  1
         * / \
     *    2   3
     *   / \ / \
        4  5 6  7          */
        Node root =new Node(1);
        root.left=new Node(2);
        root.right=new Node(3);
        root.left.left=new Node(4);
        root.left.right=new Node(5);
        root.right.left=new Node(6);
        root.right.right=new Node(7);
        System.out.println(Diameter(root));

    }
}
