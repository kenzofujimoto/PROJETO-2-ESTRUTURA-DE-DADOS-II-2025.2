import java.util.LinkedList;
import java.util.Queue;

public class ABB<E extends Comparable<? super E>> {
    private Node<E> raiz;
    public static long comparacoes;

    public ABB() {
        raiz = null; // árvore vazia
    }

    public Node<E> getRaiz() {
        return raiz;
    }

    public void setRaiz(Node<E> raiz) {
        this.raiz = raiz;
    }

    public boolean isEmpty() {
        return raiz == null;
    }

    // método inserir
    public E inserir(E valor) {
        Node<E> novo = new Node<>(valor);
        inserir(novo, raiz);
        return valor;
    }

    public Node<E> inserir(Node<E> novo, Node<E> anterior) {
        if (raiz == null) { // ou if(isEmpty())
            raiz = novo;
            return raiz;
        }
        if (anterior != null) {
            // qdo o nó a ser inserido for menor que o anterior
            comparacoes++;
            if (novo.getValue().compareTo(anterior.getValue()) < 0) {
                anterior.setFilhoEsq(inserir(novo, anterior.getFilhoEsq()));
            } else {
                anterior.setFilhoDir(inserir(novo, anterior.getFilhoDir()));
            }
        } else {
            anterior = novo;
        }
        return anterior;
    }

    // percorrer
    // em-ordem
    /*
    public void emOrdem() {
        emOrdem(raiz);
    }

    public void emOrdem(Node<E> no) {
        if (no != null) {
            emOrdem(no.getFilhoEsq());
            System.out.println(no.getValue().toString());
            emOrdem(no.getFilhoDir());
        }
    }
    */

    public void emOrdem()
    {
        java.util.LinkedList<Node<E>> pilha = new java.util.LinkedList<>();
        Node<E> atual = raiz;
        while (atual != null || !pilha.isEmpty())
        {
            while (atual != null)
            {
                pilha.addFirst(atual);
                atual = atual.getFilhoEsq();
            }
            atual = pilha.removeFirst();
            System.out.println(atual.getValue());
            atual = atual.getFilhoDir();
        }
    }

    // pré-ordem
    /* 
    public void preOrdem() {
        preOrdem(raiz);
    }

    public void preOrdem(Node<E> no) {
        if (no != null) {
            System.out.print(no.getValue());
            preOrdem(no.getFilhoEsq());
            preOrdem(no.getFilhoDir());
        }
    }
    */

    public void preOrdem(){
        if (raiz == null) return;
        java.util.LinkedList<Node<E>> pilha = new java.util.LinkedList<>();
        pilha.addFirst(raiz);
        while (!pilha.isEmpty()){
            Node<E> no = pilha.removeFirst();
            System.out.println(no.getValue());
            if (no.getFilhoDir() != null) pilha.addFirst(no.getFilhoDir());
            if (no.getFilhoEsq() != null) pilha.addFirst(no.getFilhoEsq());
        }
    }

    // pós-ordem
    /* 
    public void posOrdem() {
        posOrdem(raiz);
    }

    public void posOrdem(Node<E> no) {
        if (no != null) {
            posOrdem(no.getFilhoEsq());
            posOrdem(no.getFilhoDir());
            System.out.print(no.getValue());
        }
    }
    */

    public void posOrdem(){
        if (raiz == null) return;
        java.util.LinkedList<Node<E>> s1 = new java.util.LinkedList<>();
        java.util.LinkedList<Node<E>> s2 = new java.util.LinkedList<>();
        s1.addFirst(raiz);
        while (!s1.isEmpty()){
            Node<E> no = s1.removeFirst();
            s2.addFirst(no);
            if (no.getFilhoEsq() != null) s1.addFirst(no.getFilhoEsq());
            if (no.getFilhoDir() != null) s1.addFirst(no.getFilhoDir());
        }
        while (!s2.isEmpty()){
            System.out.println(s2.removeFirst().getValue());
        }
    }

    // em nível
    public void emNivel() {
        if (raiz == null) return;
        Queue<Node<E>> fila = new LinkedList<>();
        fila.add(raiz);
        while (!fila.isEmpty()) {
            Node<E> atual = fila.poll();
            System.out.println(atual.getValue());
            if (atual.getFilhoEsq() != null) fila.add(atual.getFilhoEsq());
            if (atual.getFilhoDir() != null) fila.add(atual.getFilhoDir());
        }
    }

    // Determina o maior elemento a partir de um nó 'raiz'
    // (e enlaça seu pai para eliminar esse nodo 'raiz' desta posição).
    // Retorna o nodo com maior valor desta subárvore.
    public Node<E> getMax(Node<E> raiz, Node<E> paiRaiz) {
        if (raiz == null) return null;

        Node<E> aux;
        // Se não tiver mais filho direito => encontrou o maior
        if (raiz.getFilhoDir() == null) {
            aux = raiz;
            // Se tiver um pai, ele assume o filho esquerdo (nunca terá filho direito)
            if (paiRaiz != null) {
                if (paiRaiz.getFilhoEsq() == raiz) { // se 'raiz' era filho esquerdo do pai
                    paiRaiz.setFilhoEsq(raiz.getFilhoEsq());
                } else { // se 'raiz' era filho direito do pai
                    paiRaiz.setFilhoDir(raiz.getFilhoEsq());
                }
            }
            return aux;
        } else {
            return getMax(raiz.getFilhoDir(), raiz);
        }
    }

    // comparação type-safe (sem raw Comparable)
    private int compara(E ob1, E ob2) {
        comparacoes++;
        return ob1.compareTo(ob2);
    }

    public boolean eliminar(E e) {
        return eliminar(raiz, null, e);
    }

    // Rotina para eliminar (type-safe)
    private boolean eliminar(Node<E> node, Node<E> paiRaiz, E e) {
        if (node == null) { // não achou o elemento
            return false;
        } else {
            if (compara(e, node.getValue()) == 0) { // achou o nó a eliminar
                //Node<E> aux = node;

                // caso 1: nó folha
                if (node.getFilhoEsq() == null && node.getFilhoDir() == null) {
                    if (paiRaiz == null) { // era a raiz
                        setRaiz(null);
                    } else {
                        // deserdar o filho
                        if (paiRaiz.getFilhoEsq() != null && compara(paiRaiz.getFilhoEsq().getValue(), e) == 0) {
                            paiRaiz.setFilhoEsq(null);
                        } else if (paiRaiz.getFilhoDir() != null && compara(paiRaiz.getFilhoDir().getValue(), e) == 0) {
                            paiRaiz.setFilhoDir(null);
                        }
                    }

                // caso 2a: só filho esquerdo
                } else if (node.getFilhoDir() == null) {
                    if (paiRaiz != null) {
                        if (paiRaiz.getFilhoEsq() != null && compara(paiRaiz.getFilhoEsq().getValue(), e) == 0) {
                            paiRaiz.setFilhoEsq(node.getFilhoEsq());
                        } else {
                            paiRaiz.setFilhoDir(node.getFilhoEsq());
                        }
                    } else { // raiz sem pai: mover raiz
                        node.setValue(node.getFilhoEsq().getValue());
                        raiz = raiz.getFilhoEsq();
                    }

                // caso 2b: só filho direito
                } else if (node.getFilhoEsq() == null) {
                    if (paiRaiz != null) {
                        if (paiRaiz.getFilhoEsq() != null && compara(paiRaiz.getFilhoEsq().getValue(), e) == 0) {
                            paiRaiz.setFilhoEsq(node.getFilhoDir());
                        } else {
                            paiRaiz.setFilhoDir(node.getFilhoDir());
                        }
                    } else { // raiz sem pai: mover raiz
                        node.setValue(node.getFilhoDir().getValue());
                        raiz = raiz.getFilhoDir();
                    }

                // caso 3: dois filhos
                } else {
                    Node<E> max = getMax(node.getFilhoEsq(), node); // maior da esquerda
                    node.setValue(max.getValue());
                }
                return true;

            } else { // continuar procurando
                if (compara(e, node.getValue()) < 0) {
                    return eliminar(node.getFilhoEsq(), node, e);
                } else {
                    return eliminar(node.getFilhoDir(), node, e);
                }
            }
        }
    }
}
