package BinarySearchTree;
/**
 * Durch diese innere Klasse kann man dafuer sorgen, dass ein leerer Baum
 * null ist, ein nicht-leerer Baum jedoch immer eine nicht-null-Wurzel sowie
 * nicht-null-Teilbaeume hat.
 */
public class BSTNode<CT extends ComparableContent<CT>> {

    private CT content;
    private BinarySearchTree<CT> left, right;

    public BSTNode(CT pContent) {
        // Der Knoten hat einen linken und rechten Teilbaum, die
        // beide von null verschieden sind. Also hat ein Blatt immer zwei
        // leere Teilbaeume unter sich.
        this.content = pContent;
        left = new BinarySearchTree<CT>();
        right = new BinarySearchTree<CT>();
    }
}
