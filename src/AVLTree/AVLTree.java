package AVLTree;


import BinarySearchTree.BinarySearchTree;
import BinarySearchTree.ComparableContent;

public class AVLTree<ContentType extends ComparableContent<ContentType>>
        extends BinarySearchTree<ContentType>
{
    private static class AVLNode<CT extends ComparableContent<CT>> {
        CT content;
        int height;
        AVLTree<CT> left;
        AVLTree<CT> right;

        public AVLNode(CT pContent) {
            content = pContent;
            height = 1;
            left = new AVLTree<CT>();
            right = new AVLTree<CT>();

        }
    }

        private AVLNode<ContentType> root;
        public AVLTree()
        {
            root=null;
        }

        public boolean isEmpty()
        {
            if(root==null)
            {
                return true;
            }else{
                return false;
            }
        }
        public ContentType getContent()
        {
            if(isEmpty())
            {
                return null;
            }else{
                return root.content;

            }
        }

        public AVLTree<ContentType> getLeftTree()
        {
            if(isEmpty())
            {
                return null;
            }else{
                return root.left;

            }
        }
    public AVLTree<ContentType> getRightTree()
    {
        if(isEmpty())
        {
            return null;
        }else{
            return root.right;

        }
    }
    public void inster(ContentType pContent)
    {
        if(pContent==null)
        {
            return;
        }
        if(isEmpty())
        {
            root= new AVLNode<ContentType>(pContent);

        }else{
            if(pContent.isLess(root.content))
            {
                root.left.inster(pContent);

            }else if(pContent.isGreater(root.content)){
                root.right.inster(pContent);


            }
        }
        updateHeight();
        balance();

    }

    private void balance() {
            if(isEmpty()){
                return;
            }
            int balance= balanceFactor();
            //links
        if(balance<-1)
        {
            if(root.left.balanceFactor()<=0)
            {
                rotateRight();

            }else{
                root.left.rotateLeft();
                rotateRight();
            }
        }
        //right
        if(balance>1)
        {
            if(root.right.balanceFactor()<=0)
            {
                rotateLeft();

            }else{
                root.right.rotateRight();
                rotateLeft();

            }
        }




    }
    private void rotateLeft()
    {
        if(isEmpty())
        {
            return;
        }
        if(root.right.isEmpty())
        {
            return;
        }
        AVLNode<ContentType> altewurzel= root;
        AVLNode<ContentType> neuewurzel= root.right.root;
        AVLTree<ContentType> neuerlinksbaum= new AVLTree<ContentType>();
        neuerlinksbaum.root = altewurzel;
        neuerlinksbaum.root.right = new AVLTree<ContentType>();
        neuerlinksbaum.root.right.root = neuewurzel.left.root;
        neuerlinksbaum.updateHeight();
        root= neuewurzel;
        root.left= neuerlinksbaum;
        updateHeight();





    }
    public void rotateRight()
    {

        if(isEmpty())
        {
            return;
        }
        if(root.left.isEmpty())
        {
            return;
        }
        AVLNode<ContentType> altewurzel= root;
        AVLNode<ContentType> neuewurzel= root.left.root;
        AVLTree<ContentType> neuerrechtsbaum= new AVLTree<ContentType>();
        neuerrechtsbaum.root = altewurzel;
        neuerrechtsbaum.root.right = new AVLTree<ContentType>();
        neuerrechtsbaum.root.right.root = neuewurzel.left.root;
        neuerrechtsbaum.updateHeight();
        root= neuewurzel;
        root.right= neuerrechtsbaum;
        updateHeight();


    }
    public ContentType search(ContentType pContent)
    {
        if(isEmpty())
        {
            return null;

        }
        if(pContent==null)
        {
            return null;
        }
        if(pContent.isLess(root.content))
        {
            return root.left.search(pContent);

        }else if(pContent.isGreater(root.content))
        {
            return root.right.search(pContent);

        }else{
            return root.content;
        }


    }

    private int balanceFactor()
    {
        if(isEmpty()){
            return 0;

        }else{
            return root.right.getHeight()- root.left.getHeight();

        }
    }

    private void updateHeight() {
            if(!isEmpty())
            {
                int leftHeight= root.left.getHeight();
                int rightHeight = root.right.getHeight();
                root.height= 1+ Math.max(leftHeight, rightHeight);
            }
    }
    public int getHeight()
    {
        if(isEmpty())
        {
            return 0;

        }else{
            return root.height;

        }
    }


}
