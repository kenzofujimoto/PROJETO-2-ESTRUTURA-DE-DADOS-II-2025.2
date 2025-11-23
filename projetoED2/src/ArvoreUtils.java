import java.util.LinkedList;

public class ArvoreUtils {

    // Imprime os n primeiros níveis (nível 0 = raiz)
    public static <T extends Comparable<? super T>> void imprimePrimeirosNiveis(AVL<T> arvore, int n) {
        if (arvore == null || arvore.isEmpty() || n <= 0) {
            return;
        }

        LinkedList<NoAVL<T>> fila = new LinkedList<>();
        fila.add(arvore.getRaiz());

        int contador = 0;         // nível atual
        while (contador < n && !fila.isEmpty()) {
            int qtdNoNivel = fila.size();  // quantidade de nós nesse nível

            // --- aqui você trata TODOS os nós do nível "contador" ---
            for (int i = 0; i < qtdNoNivel; i++) {
                NoAVL<T> no = fila.removeFirst();

                // aqui você faz o que quiser com o nó
                System.out.print(no.getDado() + " ");

                if (no.getEsq() != null) {
                    fila.addLast(no.getEsq());
                }
                if (no.getDir() != null) {
                    fila.addLast(no.getDir());
                }
            }
            System.out.println(); // quebra de linha ao final do nível
            System.out.println(); // quebra de linha ao final do nível

            contador++; // foi para o próximo nível
        }
    }

    // Versão que retorna String em vez de imprimir
    public static <T extends Comparable<? super T>> String primeirosNiveisString(AVL<T> arvore, int n) {
        if (arvore == null || arvore.isEmpty() || n <= 0) {
            return "";
        }

        StringBuilder sb = new StringBuilder();
        LinkedList<NoAVL<T>> fila = new LinkedList<>();
        fila.add(arvore.getRaiz());

        int contador = 0;
        while (contador < n && !fila.isEmpty()) {
            int qtdNoNivel = fila.size();

            for (int i = 0; i < qtdNoNivel; i++) {
                NoAVL<T> no = fila.removeFirst();

                sb.append(no.getDado()).append(" ");

                if (no.getEsq() != null) {
                    fila.addLast(no.getEsq());
                }
                if (no.getDir() != null) {
                    fila.addLast(no.getDir());
                }
            }
            sb.append("\n");
            contador++;
        }
        return sb.toString();
    }
}
