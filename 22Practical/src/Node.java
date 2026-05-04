public class Node {
    private int data;
    private Node left;
    private Node right;
    //default constructor
    public Node(){
        this.data=0;
        this.left=null;
        this.right=null;
    }
    //loaded constructor
    public Node(int data){
        this.data=data;
        this.left=null;
        this.right=null;
    }
    //getter methods
    public int getData(){
        return data;
    }
    public Node getLeft(){
        return left;
    }
    public Node getRight(){
        return right;
    }
    //setter methods
    public void setData(int data){
        this.data=data;
    }
    public void setLeft(Node left){
        this.left=left;
    }
    public void setRight(Node right){
        this.right=right;
    }
}
