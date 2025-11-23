public class Node<E extends Comparable<? super E>> {

    // Kenzo Ferreira Fujimoto - 10223991
    // Luan Kenzo Freire - 10364170

    private E value;
    private Node<E> filhoEsq;
    private Node<E> filhoDir;

    public Node(E value){
        this.value = value;
        this.filhoDir = null;
        this.filhoEsq = null;
    }

    public E getValue() { return value; }
    public void setValue(E value) { this.value = value; }

    public Node<E> getFilhoDir() { return filhoDir; }
    public Node<E> getFilhoEsq() { return filhoEsq; }

    public void setFilhoDir(Node<E> filhoDir) { this.filhoDir = filhoDir; }
    public void setFilhoEsq(Node<E> filhoEsq) { this.filhoEsq = filhoEsq; }
}
