package BinaryTree;

public class Ahnenbaum
{
    private BinaryTree<Ahne> einhornFamilie;

    public Ahnenbaum()
    {
        einhornFamilie = new BinaryTree();
    }

    /**
     * Mmit Hilfe der Methoder wirs der Ahnenbaum der Einhornfamilei mit den entsprechenden Ahnenobjekten gefüllt.
     *
     */
    public void fuellen()
    {
        Ahne links, rechts;
        BinaryTree<Ahne> aktuell;
        einhornFamilie.setObject(new Ahne("Karl","Einhorn", 'm'));
        links= new Ahne("Kerstin","Einhorn", 'w');
        rechts= new Ahne("Sebastian", "Einhorn", 'm');
einhornFamilie.setLeftTree(new BinaryTree(links));
einhornFamilie.setRightTree(new BinaryTree(rechts));
aktuell= einhornFamilie.getLeftTree();
links= new Ahne("Beate", "Einhorn", 'w');
rechts= new Ahne("Fritz", "Einhorn", 'm');
aktuell.setLeftTree(new BinaryTree(links));
aktuell.setRightTree((new BinaryTree(rechts)));
aktuell= einhornFamilie.getRightTree();
        links= new Ahne("Isabell","Einhorn", 'w');
        rechts= new Ahne("Dieter", "Einhorn", 'm');


        aktuell.setLeftTree(new BinaryTree(links));
        aktuell.setRightTree((new BinaryTree(rechts)));

    }

    /**
     * Preorder Traversierung. Die Ausgabe der Traversierung erfolgt auf der Konsole mit Hilfe von System.out.println().
     */
    public void preorderAusgabe(){
        preorderIntern(einhornFamilie);
    }

    /**
     *  Interne Methode der Preordertraversierung. Hier erfolgt der rekursive Aufruf.
     */
    private void preorderIntern(BinaryTree<Ahne> pTeilbaum){

        if(pTeilbaum.getObject() != null)
        {
            System.out.println(pTeilbaum.getObject().getName() + " " + pTeilbaum.getObject().getVorname() + " " + pTeilbaum.getObject().getGeschlecht() + " ");
        }
        if(pTeilbaum.getLeftTree() != null)
        {
            preorderIntern(pTeilbaum.getLeftTree());
        }
        if(pTeilbaum.getRightTree() != null)
        {
            preorderIntern(pTeilbaum.getRightTree());
        }
    }

    /**
     * Inorder Traversierung. Die Ausgabe der Traversierung erfolgt auf der Konsole mit Hilfe von System.out.println().
     */
    public void inorderAusgabe(){
        inorderIntern(einhornFamilie);
    }

    /**
     *  Interne Methode der Inordertraversierung. Hier erfolgt der rekursive Aufruf.
     */
    private void inorderIntern(BinaryTree<Ahne> pTeilbaum){
        if(pTeilbaum.getLeftTree() != null)
        {
            inorderIntern(pTeilbaum.getLeftTree());
        }
        if(pTeilbaum.getObject() != null)
        {

            System.out.println(pTeilbaum.getObject().getName() + " " + pTeilbaum.getObject().getVorname() + " " + pTeilbaum.getObject().getGeschlecht() + " ");
        }
        if(pTeilbaum.getRightTree() != null)
        {
            inorderIntern(pTeilbaum.getRightTree());
        } //Dein Quellcode hier
        //Tipp: Rekursiver Aufruf
    }

    /**
     * Postorder Traversierung. Die Ausgabe der Traversierung erfolgt auf der Konsole mit Hilfe von System.out.println().
     */
    public void postorderAusgabe(){
        postorderIntern(einhornFamilie);
    }

    /**
     *  Interne Methode der postordertraversierung. Hier erfolgt der rekursive Aufruf.
     */
    private void postorderIntern(BinaryTree<Ahne> pTeilbaum){
        if(pTeilbaum.getLeftTree() != null)
        {
            postorderIntern(pTeilbaum.getLeftTree());
        }

        if(pTeilbaum.getRightTree() != null)
        {
            postorderIntern(pTeilbaum.getRightTree());
        }
        if(pTeilbaum.getObject() != null)
        {

            System.out.println(pTeilbaum.getObject().getName() + " " + pTeilbaum.getObject().getVorname() + " " + pTeilbaum.getObject().getGeschlecht() + " ");
        }
        //Dein Quellcode hier
        //Tipp: Rekursiver Aufruf
    }
}