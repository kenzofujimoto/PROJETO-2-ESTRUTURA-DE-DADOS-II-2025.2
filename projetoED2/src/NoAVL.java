public class NoAVL<T> {
    private T dado;            // Dado do nó
    private NoAVL<T> pai;      // Pai do nó
    private NoAVL<T> esq;      // Filho Esquerdo
    private NoAVL<T> dir;      // Filho Direito
    private int fb;            // Fator de Balanceamento

    public NoAVL(T x, NoAVL<T> p, NoAVL<T> e, NoAVL<T> d) {
        dado = x;
        pai  = p;
        esq  = e;
        dir  = d;
        fb   = 0;
    }

    public NoAVL() {
        this(null, null, null, null);
    }

    public NoAVL(T _dado) {
        this(_dado, null, null, null);
    }

    public T getDado() {
        return dado;
    }

    public void setDado(T _dado) {
        dado = _dado;
    }

    public NoAVL<T> getPai() {
        return pai;
    }

    public void setPai(NoAVL<T> _pai) {
        pai = _pai;
    }

    public NoAVL<T> getEsq() {
        return esq;
    }

    public void setEsq(NoAVL<T> _esq) {
        esq = _esq;
    }

    public NoAVL<T> getDir() {
        return dir;
    }

    public void setDir(NoAVL<T> _dir) {
        dir = _dir;
    }

    public void setFb(int _fb) {
        fb = _fb;
    }

    public int getFb() {
        return fb;
    }

    @Override
    public String toString() {
        return String.valueOf(dado);
    }
}
