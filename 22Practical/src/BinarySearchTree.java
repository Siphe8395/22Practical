public class BinarySearchTree {
    private Node root;
    private int size;
    //default constructor
    public BinarySearchTree(){
        this.root=null;
        this.size=0;

    }//loaded constructor
    public BinarySearchTree(Node root,int size){
        this.root=root;
        this.size=size;
    }
    //getter method
    public Node getRoot() {
        return root;
    }

    public int getSize() {
        return size;
    }

    //setter method
    public void setRoot(Node root) {
        this.root = root;
    }

    public void setSize(int size) {
        this.size = size;
    }

    //search method
    public boolean search(int data){
        return searchRec(root,data);
    }
    //recursive search method
    public boolean searchRec(Node root , int data) {
        if (root == null) {
            return false;
        }
        if (data == root.getData()) {
            return true;
        } else if (data < root.getData()) {
            return searchRec(root.getLeft(), data);
        }else {
            return searchRec(root.getRight(),data);
        }

    }
    //insert method
    public void insert(int data){
        root=insertRec(root,data);
        size++;

    }
    //recursive insert method
    public Node insertRec(Node root,int data){
        if(root==null){
            root=new Node(data);
        } else if(data<root.getData()){
            root.setLeft(insertRec(root.getLeft(),data));
        }else if(data> root.getData()){
            root.setRight(insertRec(root.getRight(),data));
        }else{
            System.out.println("invalid data, duplicate");
            return root;
        }
        return root;
    }
    //height method
    public int height(){
        return heightRec(root);
    }
    // recursive height method
    public int heightRec(Node root){
        if(root==null){
            return 0;
        }
        int leftHeight = heightRec(root.getLeft());
        int rightHeight = heightRec(root.getRight());

        return 1+Math.max(leftHeight,rightHeight);
    }
    //in-order traversal
    public void print_in_order() {
        inOrderRec(root);
        System.out.println();
    }

    private void inOrderRec(Node node) {
        if (node != null) {
            inOrderRec(node.getLeft());
            System.out.print(node.getData() + " ");
            inOrderRec(node.getRight());
        }
    }
    private int count = 0;

    public void find_kth_smallest(int k){
        count = 0;

        if(k > size){
            System.out.println("Input not valid");
            return;
        }

        findKth(root, k);
    }

    private void findKth(Node root, int k){
        if(root == null) return;

        findKth(root.getLeft(), k);

        count++;
        if(count == k){
            System.out.println(root.getData());
            return;
        }

        findKth(root.getRight(), k);
    }
    //deletion method
    public void delete(int data) {
        if (!search(data)) {
            System.out.println("Input not valid");
            return;
        }

        root = deleteRec(root, data);
        size--;
    }
    private Node deleteRec(Node root, int data) {
        if (root == null) return null;

        if (data < root.getData())
            root.setLeft(deleteRec(root.getLeft(), data));
        else if (data > root.getData())
            root.setRight(deleteRec(root.getRight(), data));
        else {
            // one child or no child
            if (root.getLeft() == null)
                return root.getRight();
            else if (root.getRight() == null)
                return root.getLeft();

            // two children → use predecessor
            int maxLeft = maxValue(root.getLeft());
            root.setData(maxLeft);
            root.setLeft(deleteRec(root.getLeft(), maxLeft));
        }

        return root;
    }

    private int maxValue(Node root ){
        while (root.getRight() != null)
            root = root.getRight();
        return root.getData();
    }


}
