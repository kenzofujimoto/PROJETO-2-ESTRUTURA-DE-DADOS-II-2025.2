import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Scanner;


public class Principal 
{
    // javac -d bin src/*.java
    // java -cp bin Principal
    static int tamanhoArvore = 6607;
    public static void main(String[] args) 
    {
        String caminho = "./estudantes.csv";
        
        long inicio;
        long fim;

        // Criacao ABB

        inicio = System.currentTimeMillis();
        ABB.comparacoes = 0;
        ABB<Estudante> abb = LeitorCSV.CriarABB(caminho);
        fim = System.currentTimeMillis();
        long tempo = fim - inicio;
        double valoresPorMs = tempo > 0 ? (double) tamanhoArvore / tempo : Double.NaN;
        System.out.println(
            "Tempo para inserir " + tamanhoArvore + " valores na ABB: "
            + tempo + " ms (" + Math.round(valoresPorMs) + " valores/ms) "
            + ABB.comparacoes + " comparacoes"
        );
        ABB.comparacoes = 0;

        // Fim criacao ABB

        // Criacao AVL

        inicio = System.currentTimeMillis();
        AVL.comparacoes = 0;
        AVL.rotacoes = 0;
        AVL<Estudante> avl = LeitorCSV.CriarAVL(caminho);
        fim = System.currentTimeMillis();
        tempo = fim - inicio;
        valoresPorMs = tempo > 0 ? (double) tamanhoArvore / tempo : Double.NaN;
        System.out.println(
            "Tempo para inserir " + tamanhoArvore + " valores na AVL: "
            + tempo + " ms (" + Math.round(valoresPorMs) + " valores/ms) "
            + AVL.comparacoes + " comparacoes e " + AVL.rotacoes + " rotacoes"
        );
        AVL.comparacoes = 0;
        AVL.rotacoes = 0;

        // Fim criacao AVL

        System.out.println();
        System.out.println("Teste de insercao de elementos: ");

        // Inserção de elementos

        Estudante exemploEstudante = new Estudante(9999, "Luan Kenzo", 5, 76, "High", "High", "No", 5, 78, "Medium", "Yes", 0, "Medium", "High", "Private", "Positive", 1, "No", "High School", "Near", "Male", 61);
        inserirNo(exemploEstudante, avl, abb);

        // Fim Inserção

        System.out.println();
        System.out.println("Teste de busca de elementos: ");

        // Exemplo de busca
        // Nao ha metodo para buscar elementos na classe ABB fornecida
        
        Estudante exemploEstudante2 = new Estudante(9998, "Luan2 Kenzo2", 5, 76, "High", "High", "No", 5, 78, "Medium", "Yes", 0, "Medium", "High", "Private", "Positive", 1, "No", "High School", "Near", "Male", 61);
        buscarElemento(exemploEstudante, avl);
        buscarElemento(exemploEstudante2, avl);

        // Fim busca

        System.out.println();
        System.out.println("Exemplo de remocao");

        // Remover No solicitado pelo usuario

        try(Scanner scn = new Scanner(System.in))
        {
            System.out.println("Digite o Nome do usuario");
            String nome = scn.nextLine();
            Estudante exemploEstudante3 = new Estudante(9997, nome, 5, 76, "High", "High", "No", 5, 78, "Medium", "Yes", 0, "Medium", "High", "Private", "Positive", 1, "No", "High School", "Near", "Male", 61);
            removerNo(exemploEstudante3, avl, abb);
        }

        // Fim Remocao
        System.out.println();
        System.out.println("Inicio analises exploratorios: ");
        analisesEstatisticas(abb);
    }

    private static void inserirNo(Estudante estudante, AVL<Estudante> avl, ABB<Estudante> abb)
    {
        System.out.println("Inserindo estudante na ABB...");
        ABB.comparacoes = 0;
        abb.inserir(estudante);
        System.out.println(
            "Valor inserido na ABB: "
            + ABB.comparacoes + " comparacoes"
        );
        ABB.comparacoes = 0;

        System.out.println("Inserindo estudante na AVL...");
        AVL.comparacoes = 0;
        AVL.rotacoes = 0;
        avl.insereAVL(estudante);
        System.out.println(
            "Valor inserido na AVL: "
            + AVL.comparacoes + " comparacoes; "
            + AVL.rotacoes + " rotacoes"
        );
        AVL.comparacoes = 0;
        AVL.rotacoes = 0;
        tamanhoArvore++;
    }

    private static void buscarElemento(Estudante estudante, AVL<Estudante> avl)
    {
        System.out.println("buscando estudante na AVL...");
        AVL.comparacoes = 0;
        AVL.rotacoes = 0;
        NoAVL<Estudante> achado = avl.searchAVL(estudante);
        if(achado == null)
        {
            System.out.println(
            "Valor NAO esta na AVL: "
            + AVL.comparacoes + " comparacoes"
            );
        }
        else
        {
            System.out.println(
            "Valor esta na AVL: "
            + AVL.comparacoes + " comparacoes"
            );
        }
        
        AVL.comparacoes = 0;
        AVL.rotacoes = 0;
    }

    private static void removerNo(Estudante estudante, AVL<Estudante> avl, ABB<Estudante> abb)
    {
        System.out.println("Removendo estudante na ABB...");
        ABB.comparacoes = 0;
        if(abb.eliminar(estudante)){
            System.out.println(
                "Valor removido da ABB: "
                + ABB.comparacoes + " comparacoes"
            );
        }
        else{
            System.out.println(
                "Valor nao foi encontrado na ABB: "
                + ABB.comparacoes + " comparacoes"
            );
        }
        ABB.comparacoes = 0;

        System.out.println("Removendo estudante na AVL...");
        AVL.comparacoes = 0;
        AVL.rotacoes = 0;
        if(avl.removeAVL(estudante))
        {
            System.out.println(
            "Valor removido na AVL: "
            + AVL.comparacoes + " comparacoes; "
            + AVL.rotacoes + " rotacoes"
        );
        tamanhoArvore--;
        }
        AVL.comparacoes = 0;
        AVL.rotacoes = 0;
    }

    // Para analise estatistica foi escolhida a ABB
    private static void analisesEstatisticas(ABB<Estudante> abb)
    {
        Map<String, Integer> mapaNotaEnvolvimentoParental = new HashMap<>() {{
            put("Low", 0);
            put("Medium", 0);
            put("High", 0);
        }};

        Map<String, Integer> mapaEnvolvimentoParental = new HashMap<>() {{
            put("Low", 0);
            put("Medium", 0);
            put("High", 0);
        }};

        Map<String, Integer> mapaNotaAcessoAInternet = new HashMap<>() {{
            put("Yes", 0);
            put("No", 0);
        }};

        Map<String, Integer> mapaAcessoAInternet = new HashMap<>() {{
            put("Yes", 0);
            put("No", 0);
        }};

        Queue<Node<Estudante>> fila = new LinkedList<>();
        int mediaDeHoras = CalculaMediaDeHoras(abb);
        int notaHoraAcimaMedia = 0;
        int notaHoraAbaixoMedia = 0;
        int alunosAcimaHoraMedia = 0;
        int alunosAbaixoHoraMedia = 0;

        int maiorHora = -1;
        int menorHora = Integer.MAX_VALUE;
        int notaMaiorHora = -1;
        int notaMenorHora = -1;

        int numExtracurriculares = 0;
        int mediaNotaExtracurr = 0;
        int mediaNotaNaoExtracurr = 0;

        fila.add(abb.getRaiz());
        while (!fila.isEmpty()) {
            Node<Estudante> atual = fila.poll();

            // Analise das notas por envolvimento dos pais
            String envolvimento = atual.getValue().getParentalInvolvement();
            int nota = atual.getValue().getExamScore();
            mapaNotaEnvolvimentoParental.put(envolvimento, mapaNotaEnvolvimentoParental.get(envolvimento) + nota);
            mapaEnvolvimentoParental.put(envolvimento, mapaEnvolvimentoParental.get(envolvimento) + 1);

            // Analise do acesso a internet
            String acesso = atual.getValue().getInternetAccess();
            mapaNotaAcessoAInternet.put(acesso, mapaNotaAcessoAInternet.get(acesso) + nota);
            mapaAcessoAInternet.put(acesso, mapaAcessoAInternet.get(acesso) + 1);

            // Analise da nota (media) dos alunos que estudaram mais horas que a media
            if(atual.getValue().getHoursStudied() > mediaDeHoras)
            {
                notaHoraAcimaMedia += atual.getValue().getExamScore();
                alunosAcimaHoraMedia++;
            }
            else
            {
                notaHoraAbaixoMedia += atual.getValue().getExamScore();
                alunosAbaixoHoraMedia++;
            }

            // Analise da nota do mais e menos estudioso
            int horas = atual.getValue().getHoursStudied();
            int notaHoras  = atual.getValue().getExamScore();

            if (horas > maiorHora || (horas == maiorHora && notaHoras > notaMaiorHora)) {
                maiorHora = horas;
                notaMaiorHora = notaHoras;
            }

            if (horas < menorHora || (horas == menorHora && notaHoras > notaMenorHora)) {
                menorHora = horas;
                notaMenorHora = notaHoras;
            }

            // Nota Media de estudantes por atividades extracurriculares:
            if(atual.getValue().getExtracurricularActivities().compareTo("Yes") == 0)
            {
                numExtracurriculares++;
                mediaNotaExtracurr += atual.getValue().getExamScore();
            }
            else
            {
                mediaNotaNaoExtracurr += atual.getValue().getExamScore();
            }

            if (atual.getFilhoEsq() != null) fila.add(atual.getFilhoEsq());
            if (atual.getFilhoDir() != null) fila.add(atual.getFilhoDir());
        }

        // Envolvimento Parental
        System.out.println("Media das notas por envolvimento parental: ");
        for (String chave : mapaNotaEnvolvimentoParental.keySet()) {
            int num = mapaEnvolvimentoParental.get(chave);
            Double notaMedia = mapaNotaEnvolvimentoParental.get(chave) / (double) num;
            System.out.println(chave + ": " + Math.round(notaMedia));
        }

        System.out.println();
        // Acesso a Internet
        System.out.println("Media das notas por acesso a internet: ");
        for (String chave : mapaNotaAcessoAInternet.keySet()) {
            int num = mapaAcessoAInternet.get(chave);
            Double notaMedia = mapaNotaAcessoAInternet.get(chave) / (double) num;
            System.out.println(chave + ": " + Math.round(notaMedia));
        }

        System.out.println();
        // Horas Estudadas
        System.out.println("Media das notas por horas estudadas: ");
        System.out.println("Media de horas estudadas: " + mediaDeHoras);
        System.out.println("Nota media dos alunos que estudaram mais que a media: " + notaHoraAcimaMedia / alunosAcimaHoraMedia);
        System.out.println("Nota media dos alunos que estudaram menos que a media: " + notaHoraAbaixoMedia / alunosAbaixoHoraMedia);

        System.out.println();
        // Mais estudou e menos estudou
        System.out.println("Analise das notas de quem mais estudou e de quem menos estudou");
        System.out.println("*OBS: considerando o melhor dos dois cenarios");
        System.out.println("O estudante que mais estudou estudou: " + maiorHora + " horas");
        System.out.println("Sua nota foi: " + notaMaiorHora);
        System.out.println("O estudante que menos estudou estudou: " + menorHora + " horas");
        System.out.println("Sua nota foi: " + notaMenorHora);

        System.out.println();
        // Extracurriculares
        System.out.println("Analise de nota por atividades extracurriculares: ");
        int numNaoExtra = tamanhoArvore - numExtracurriculares;
        System.out.println("Media dos estudantes que fazem atividades extracurriculares: " + (mediaNotaExtracurr/numExtracurriculares));
        System.out.println("Media dos estudantes que nao fazem atividades extracurriculares: " + (mediaNotaNaoExtracurr/numNaoExtra));
    }

    public static int CalculaMediaDeHoras(ABB<Estudante> abb)
    {
        Queue<Node<Estudante>> fila = new LinkedList<>();
        int mediaDeHoras = 0;
        fila.add(abb.getRaiz());

        while (!fila.isEmpty()) {
            Node<Estudante> atual = fila.poll();

            mediaDeHoras += atual.getValue().getHoursStudied();

            if (atual.getFilhoEsq() != null) fila.add(atual.getFilhoEsq());
            if (atual.getFilhoDir() != null) fila.add(atual.getFilhoDir());
        }
        return (mediaDeHoras / tamanhoArvore);
    }
}
