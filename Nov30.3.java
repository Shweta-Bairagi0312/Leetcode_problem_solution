class BSTIterator {
    private Stack<TreeNode>st = new Stack<>();
    

    public BSTIterator(TreeNode root) {
        while(root != null){
            st.push(root);
            root = root.left;
        }
       
    }
    
    public int next() {
        TreeNode curr = st.pop();
        TreeNode root = curr.right;
        while(root!= null){
            st.push(root);
            root = root.left;
            
        }
        return curr.val;
    }
    
    public boolean hasNext() {
        return !st.isEmpty();
        
    }
    
    
}
