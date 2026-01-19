package Binary_Tree;

public class SubOfAnotherTree {
    public static class Node{
        int data;
        Node left,right;
        Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }
    }
    public static boolean isIdentical(Node node,Node subRoot){
        //for both empty trees itself identical
        if(node==null&&subRoot==null){
            return true;
        }
        //if one subtree is empty then it is not identical 
        //also if root data is not same then too not identical
        else if(node==null||subRoot==null||node.data!=subRoot.data){
            return false;
        }
        //left sub leaves is not same then not identical
        if(!isIdentical(node.left, subRoot.left)) return false;
        //right sub leaves is not same then not identical
        if(!isIdentical(node.right, subRoot.right)) return false;
        //if all cases were after it is finally identical
        return true;
    }
    public static boolean isSubTree(Node root,Node subRoot){
        if(root==null){
            return false;
        }
        if(root.data==subRoot.data){
            if(isIdentical(root,subRoot)){
                return true;
            }
        }
        return isSubTree(root.left, subRoot)||isIdentical(root.right, subRoot);
    }
     public static void main(String [] args){
        //Tree
        Node root=new Node(1);
        root.left=new Node(2);
        root.right=new Node(3);
        root.left.left=new Node(4);
        root.left.right=new Node(5);
        root.right.left=new Node(6);
        root.right.right=new Node(7);
        //subTree
        Node subRoot=new Node(2);
        subRoot.left=new Node(4);
        subRoot.right=new Node(5);
        System.out.println(isSubTree(root, subRoot));
}
}
