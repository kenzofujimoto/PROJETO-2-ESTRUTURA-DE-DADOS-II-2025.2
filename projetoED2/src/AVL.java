import java.util.LinkedList;

public class AVL<T extends Comparable<? super T>> {

    private NoAVL<T> raiz;         // Raiz da árvore
    private boolean flagInsercao;  // Verifica se já foi feita a inserção
    private boolean flagRemove;    // Verifica se já foi feita a remoção

    public static long comparacoes;
    public static long rotacoes;
    

    public AVL(T dado, NoAVL<T> pai, NoAVL<T> esq, NoAVL<T> dir) {
        raiz = new NoAVL<>(dado, pai, esq, dir);
    }

    public AVL(T dado) {
        this(dado, null, null, null);
    }

    public AVL() {
        raiz = null;
    }

    public NoAVL<T> getRaiz() {
        return raiz;
    }

    public void setRaiz(NoAVL<T> _raiz) {
        raiz = _raiz;
    }

    public boolean isEmpty() {
        return (raiz == null);
    }

    private int compara(T ob1, T ob2) {
        comparacoes++;
        return ob1.compareTo(ob2);
    }

    private NoAVL<T> searchNoAVL(NoAVL<T> raiz, T e) {
        // Se a raiz estiver nula, o elemento não existe
        if (raiz == null) {
            return null;
        } else if (compara(e, raiz.getDado()) == 0) {
            // Elemento encontrado na raiz
            return raiz;
        } else if (compara(e, raiz.getDado()) < 0) {
            // Continue procurando recursivamente à esquerda
            return searchNoAVL(raiz.getEsq(), e);
        } else {
            // Continue procurando recursivamente à direita
            return searchNoAVL(raiz.getDir(), e);
        }
    }

    public NoAVL<T> searchAVL(T e) {
        return searchNoAVL(raiz, e);
    }

    // Rotação Simples para a Direita
    private NoAVL<T> rotacaoSD(NoAVL<T> A) {
        rotacoes++;
        NoAVL<T> B = A.getEsq();

        // Se não for a raiz, A tem um pai:
        if (A.getPai() != null) {
            if (A.getPai().getEsq() == A) {
                // Se A for o filho esquerdo, o pai assume como filho esquerdo o B
                A.getPai().setEsq(B);
            } else {
                // Senão o pai assume como filho direito o B
                A.getPai().setDir(B);
            }
        }

        // O pai de B agora é o pai de A
        B.setPai(A.getPai());

        // Como o B subiu, pode ter deixado um órfão (direito) que quem assume é o A
        A.setEsq(B.getDir());
        // Se A assumiu o filho do B, então setar o pai dele sendo o A
        if (A.getEsq() != null) {
            A.getEsq().setPai(A);
        }

        // B passa a ser o pai de A e A será filho de B
        B.setDir(A);
        A.setPai(B);

        return B;
    }

    // Rotação Simples para a Esquerda
    private NoAVL<T> rotacaoSE(NoAVL<T> A) {
        rotacoes++;
        NoAVL<T> B = A.getDir();
        // Se não for a raiz, tem um pai
        if (A.getPai() != null) {
            // Se A for o filho direito, o pai assume como filho direito o B
            if (A.getPai().getDir() == A) {
                A.getPai().setDir(B);
            } else { // Senão o pai assume como filho esquerdo o B
                A.getPai().setEsq(B);
            }
        }
        // O pai de B agora é o pai de A
        B.setPai(A.getPai());
        // Como o B subiu, pode ter deixado um órfão que quem assume é o A
        A.setDir(B.getEsq());
        // Se assumiu o filho, setar o pai dele sendo o A
        if (A.getDir() != null) {
            A.getDir().setPai(A);
        }
        // B passa a ser pai de A e A filho de B
        B.setEsq(A);
        A.setPai(B);
        return B;
    }

    // Rotação dupla para a direita
    private NoAVL<T> rotacaoDD(NoAVL<T> A) {
        rotacoes++;
        rotacaoSE(A.getEsq());
        return rotacaoSD(A);
    }

    // Rotação dupla para a esquerda
    private NoAVL<T> rotacaoDE(NoAVL<T> A) {
        rotacoes++;
        rotacaoSD(A.getDir());
        return rotacaoSE(A);
    }

    // Insere um item na árvore a partir da raiz (método público)
    public void insereAVL(T k) {
        flagInsercao = false;
        setRaiz(insereNoAVL(raiz, k));
    }

    // Método que faz a inserção
    private NoAVL<T> insereNoAVL(NoAVL<T> raiz, T x) {
        if (raiz != null) { // Se o nó não for nulo
            if (compara(x, raiz.getDado()) < 0) { // Insere recursivamente à esquerda
                raiz.setEsq(insereNoAVL(raiz.getEsq(), x));
                raiz.getEsq().setPai(raiz);
                if (flagInsercao) { // Se já inseriu
                    switch (raiz.getFb()) {
                        case 1 -> { // Tinha 1 filho direito, o esquerdo balanceou
                            raiz.setFb(0);
                            flagInsercao = false;
                        }
                        case 0 -> // Não tinha filhos, agora tem só o esquerdo
                                raiz.setFb(-1);
                        case -1 -> { // Já tinha um filho esquerdo, tem que rotacionar
                            if (raiz.getEsq().getFb() == -1) {
                                // Filho esquerdo só tinha um filho esquerdo -> rotação simples direita
                                raiz = rotacaoSD(raiz);
                                raiz.setFb(0);
                                raiz.getDir().setFb(0);
                            } else {
                                // Caso contrário, rotação dupla direita
                                raiz = rotacaoDD(raiz); // rotacaoDD retorna a nova raiz
                                raiz.getDir().setFb(0);
                                raiz.getEsq().setFb(0);
                                raiz.setFb(0);
                            }
                            flagInsercao = false;
                        }
                        default -> {
                        }
                    }
                }
            } else { // Insere Recursivamente à direita
                raiz.setDir(insereNoAVL(raiz.getDir(), x));
                raiz.getDir().setPai(raiz);
                if (flagInsercao) { // Se já inseriu
                    switch (raiz.getFb()) {
                        case 0 -> // Se não tinha filhos, agora tem só o direito
                                raiz.setFb(1);
                        case -1 -> { // Se só tinha um esquerdo, equilibrou
                            raiz.setFb(0);
                            flagInsercao = false;
                        }
                        case 1 -> { // Se já tinha filho direito, tem que rotacionar
                            if (raiz.getDir().getFb() == 1) {
                                // Filho direito só tinha um filho direito -> rotação simples esquerda
                                raiz = rotacaoSE(raiz);
                                raiz.setFb(0);
                                raiz.getEsq().setFb(0);
                            } else {
                                // Caso contrário, rotação dupla esquerda
                                raiz = rotacaoDE(raiz); // rotacaoDE retorna a nova raiz
                                raiz.getDir().setFb(0);
                                raiz.getEsq().setFb(0);
                                raiz.setFb(0);
                            }
                            flagInsercao = false;
                        }
                        default -> {
                        }
                    }
                }
            }
        } else {
            // Chegou depois da folha (raiz == null): cria nó
            raiz = new NoAVL<>(x);
            flagInsercao = true;
        }

        return raiz;
    }

    // Remove um elemento k da árvore AVL (método público)
    public boolean removeAVL(T k) {
        flagRemove = false;
        if (isEmpty()) {
            System.out.println("Erro ao remover, árvore AVL está vazia!");
            return false;
        } else if (searchAVL(k) == null) {
            System.out.println("Erro ao remover, elemento não existe na árvore!");
            return false;
        } else {
            raiz = removeNoAVL(raiz, k);
            return true;
        }
    }

    // Método privado recursivo
    private NoAVL<T> removeNoAVL(NoAVL<T> raiz, T x) {
        if (compara(x, raiz.getDado()) < 0) {
            // Elemento menor que a raiz -> vai para esquerda
            raiz.setEsq(removeNoAVL(raiz.getEsq(), x));
            // Se já removeu, rebalancear
            if (flagRemove) {
                raiz = balanceamentoEsquerdo(raiz);
            }
        } else if (compara(x, raiz.getDado()) > 0) {
            // Elemento maior que a raiz -> vai para direita
            raiz.setDir(removeNoAVL(raiz.getDir(), x));
            // Se já removeu, rebalancear
            if (flagRemove) {
                raiz = balanceamentoDireito(raiz);
            }
        } else {
            // Encontrou o nó a remover
            if (raiz.getDir() == null) {
                // Não tem filho direito
                if (raiz.getEsq() != null) {
                    raiz.getEsq().setPai(raiz.getPai());
                }
                raiz = raiz.getEsq(); // Filho esquerdo sobe
                flagRemove = true;
            } else if (raiz.getEsq() == null) {
                // Não tem filho esquerdo
                if (raiz.getDir() != null) {
                    raiz.getDir().setPai(raiz.getPai());
                }
                raiz = raiz.getDir(); // Filho direito sobe
                flagRemove = true;
            } else {
                // Tem os dois filhos, usar o maior da subárvore esquerda
                raiz.setEsq(buscaRemove(raiz.getEsq(), raiz));
                if (flagRemove) {
                    raiz = balanceamentoEsquerdo(raiz);
                }
            }
        }
        return raiz;
    }

    // Reorganiza os fatores de balanceamento na remoção (lado esquerdo)
    private NoAVL<T> balanceamentoEsquerdo(NoAVL<T> no) {
        switch (no.getFb()) {
            case -1 -> // Tinha um nó esquerdo, removeu e balanceou
                    no.setFb(0);
            case 0 -> // Não tinha filhos, ficou com um à direita
                    no.setFb(1);
            case 1 -> {
                // Tinha 1 nível a mais à direita, balanceou
                NoAVL<T> subDir = no.getDir();
                int fb = subDir.getFb();
                if (fb >= 0) {
                    subDir = rotacaoSE(no);
                    if (fb == 0) {
                        no.setFb(1);
                        subDir.setFb(-1);
                        flagRemove = false;
                    } else {
                        no.setFb(0);
                        subDir.setFb(0);
                    }
                    no = subDir;
                } else {
                    no = rotacaoDD(no);
                    switch (no.getFb()) {
                        case 0 -> {
                            no.getDir().setFb(0);
                            no.getEsq().setFb(0);
                        }
                        case 1 -> {
                            no.setFb(0);
                            no.getDir().setFb(0);
                            no.getEsq().setFb(-1);
                        }
                        default -> {
                            no.setFb(0);
                            no.getDir().setFb(1);
                            no.getEsq().setFb(0);
                        }
                    }
                }
            }
            default -> {
            }
        }
        return no;
    }

    // Reorganiza os fatores de balanceamento na remoção (lado direito)
    private NoAVL<T> balanceamentoDireito(NoAVL<T> no) {
        switch (no.getFb()) {
            case 1 -> // Tinha um nó direito, removeu e balanceou
                    no.setFb(0);
            case 0 -> { // Não tinha filhos, ficou com um à esquerda
                no.setFb(-1);
                flagRemove = false;
            }
            case -1 -> {
                // Tinha 1 nível a mais à esquerda, balanceou
                NoAVL<T> subEsq = no.getEsq();
                int fb = subEsq.getFb();
                if (fb <= 0) {
                    subEsq = rotacaoSD(no);
                    if (fb == 0) {
                        no.setFb(-1);
                        subEsq.setFb(1);
                        flagRemove = false;
                    } else {
                        no.setFb(0);
                        subEsq.setFb(0);
                    }
                    no = subEsq;
                } else {
                    no = rotacaoDE(no);
                    switch (no.getFb()) {
                        case 0 -> {
                            no.getDir().setFb(0);
                            no.getEsq().setFb(0);
                        }
                        case -1 -> {
                            no.setFb(0);
                            no.getDir().setFb(1);
                            no.getEsq().setFb(0);
                        }
                        default -> {
                            no.setFb(0);
                            no.getDir().setFb(0);
                            no.getEsq().setFb(-1);
                        }
                    }
                }
            }
            default -> {
            }
        }
        return no;
    }

    // Busca o maior valor da subárvore esquerda para substituir o nó excluído
    private NoAVL<T> buscaRemove(NoAVL<T> raiz, NoAVL<T> noChave) {
        if (raiz.getDir() != null) {
            raiz.setDir(buscaRemove(raiz.getDir(), noChave));
            if (flagRemove) {
                raiz = balanceamentoDireito(raiz);
            }
        } else {
            // Altera o valor da chave
            noChave.setDado(raiz.getDado());
            NoAVL<T> noRemovido = raiz;
            // Se nó direito com maior valor tem subárvore esquerda deve ser removido
            raiz = raiz.getEsq();
            if (raiz != null) {
                raiz.setPai(noRemovido.getPai());
            }
            flagRemove = true;
        }
        return raiz;
    }

    // Método público que retorna a String (em ordem)
    public String emOrdemString() {
        return emOrdemString(raiz);
    }

    // Atravessamento em ordem
    private String emOrdemString(NoAVL<T> raiz) {
        String resp = "";
        if (raiz != null) {
            resp += emOrdemString(raiz.getEsq());
            resp += raiz.getDado() + "\n";
            resp += emOrdemString(raiz.getDir());
        }
        return resp;
    }

    public String preOrdemString() {
        return preOrdemString(raiz);
    }

    // Atravessamento em pré-ordem
    private String preOrdemString(NoAVL<T> raiz) {
        String resp = "";
        if (raiz != null) {
            resp += raiz.getDado() + "\n";
            resp += preOrdemString(raiz.getEsq());
            resp += preOrdemString(raiz.getDir());
        }
        return resp;
    }

    // Método público
    public void posOrdem() {
        posOrdem(raiz);
    }

    // Atravessamento em pós-ordem
    private void posOrdem(NoAVL<T> raiz) {
        if (raiz != null) {
            posOrdem(raiz.getEsq());
            posOrdem(raiz.getDir());
            System.out.print(raiz.getDado() + "\n");
        }
    }

    // Método público
    public String posOrdemString() {
        return posOrdemString(raiz);
    }

    // Atravessamento em pós-ordem (retornando String)
    private String posOrdemString(NoAVL<T> raiz) {
        String resp = "";
        if (raiz != null) {
            resp += posOrdemString(raiz.getEsq());
            resp += posOrdemString(raiz.getDir());
            resp += raiz.getDado() + "\n";
        }
        return resp;
    }

    // Atravessamento em nível (imprime)
    public void emNivel() {
        if (!isEmpty()) {
            LinkedList<NoAVL<T>> f = new LinkedList<>();
            f.addLast(raiz);
            while (!f.isEmpty()) {
                NoAVL<T> noAux = f.removeFirst();
                if (noAux.getEsq() != null) {
                    f.addLast(noAux.getEsq());
                }
                if (noAux.getDir() != null) {
                    f.addLast(noAux.getDir());
                }
                System.out.print(noAux.getDado() + ", ");
            }
        }
    }

    // Atravessamento em nível (retorna String)
    public String emNivelString() {
        String resp = "";
        if (!isEmpty()) {
            LinkedList<NoAVL<T>> f = new LinkedList<>();
            f.addLast(raiz);
            while (!f.isEmpty()) {
                NoAVL<T> noAux = f.removeFirst();
                if (noAux.getEsq() != null) {
                    f.addLast(noAux.getEsq());
                }
                if (noAux.getDir() != null) {
                    f.addLast(noAux.getDir());
                }
                resp += noAux.getDado() + "\n";
            }
        }
        return resp;
    }
}
