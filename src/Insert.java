public class Insert {
    Node root;
    int val;
    public void insert(int v) {
        if (root == null) {
            root = new Node(v);
            return;
        }
        Node cur = root;
        while (true) {
            if(v<cur.val){
                if(cur.left ==null){
                    cur.left=new Node(v);
                    return;
                }
                cur=cur.left;
            }else{
                if(cur.right ==null){
                    cur.right=new Node(v);
                    return;
                }
                cur=cur.right;
            }
        }

    }
}
