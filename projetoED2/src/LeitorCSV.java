import java.io.*;
import java.nio.charset.StandardCharsets;


public class LeitorCSV 
{
    public static ABB<Estudante> CriarABB(String caminho) 
    {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(caminho), StandardCharsets.UTF_8))) 
        {
            ABB<Estudante> arvore = new ABB<>();
            String linha; 
            br.readLine(); // cabeçalho
            while ((linha = br.readLine()) != null) 
            {
                if (linha.trim().isEmpty()) continue;

                // protege contra cabeçalho invisível
                if (linha.toLowerCase().startsWith("id,")) continue;

                String[] dados = linha.split(",", -1);

                // garante formato
                if (dados.length < 22) continue;

                int id = Integer.parseInt(dados[0]);
                String name = dados[1].trim();
                int hoursStudied = Integer.parseInt(dados[2]);
                int attendance = Integer.parseInt(dados[3]);
                String parentalInvolvement = dados[4].trim();
                String accessToResources = dados[5].trim();
                String extracurricularActivities = dados[6].trim();
                int sleepHours = Integer.parseInt(dados[7]);
                int previousScores = Integer.parseInt(dados[8]);
                String motivationLevel = dados[9].trim();
                String internetAccess = dados[10].trim();
                int tutoringSessions = Integer.parseInt(dados[11]);
                String familyIncome = dados[12].trim();
                String teacherQuality = dados[13].trim();
                String schoolType = dados[14].trim();
                String peerInfluence = dados[15].trim();
                int physicalActivity = Integer.parseInt(dados[16]);
                String learningDisabilities = dados[17].trim();
                String parentalEducationLevel = dados[18].trim();
                String distanceFromHome = dados[19].trim();
                String gender = dados[20].trim();
                int examScore = Integer.parseInt(dados[21]);
                

                Estudante estudante = new Estudante(id, name, hoursStudied, attendance, parentalInvolvement, accessToResources, extracurricularActivities, sleepHours, previousScores, motivationLevel, internetAccess, tutoringSessions, familyIncome, teacherQuality, schoolType, peerInfluence, physicalActivity, learningDisabilities, parentalEducationLevel, distanceFromHome, gender, examScore);
                arvore.inserir(estudante);
            }
            System.out.println("Dados lidos com sucesso!");
            return arvore;
        } catch (IOException e) 
        {
            System.out.println("Erro ao abrir CSV: " + e.getMessage());
        }
        return null;
    }

    public static AVL<Estudante> CriarAVL(String caminho) 
    {
        try (BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(caminho), StandardCharsets.UTF_8))) 
        {
            AVL<Estudante> arvore = new AVL<>();
            String linha; 
            br.readLine(); // cabeçalho
            while ((linha = br.readLine()) != null) 
            {
                if (linha.trim().isEmpty()) continue;

                // protege contra cabeçalho invisível
                if (linha.toLowerCase().startsWith("id,")) continue;

                String[] dados = linha.split(",", -1);

                // garante formato
                if (dados.length < 22) continue;

                int id = Integer.parseInt(dados[0]);
                String name = dados[1].trim();
                int hoursStudied = Integer.parseInt(dados[2]);
                int attendance = Integer.parseInt(dados[3]);
                String parentalInvolvement = dados[4].trim();
                String accessToResources = dados[5].trim();
                String extracurricularActivities = dados[6].trim();
                int sleepHours = Integer.parseInt(dados[7]);
                int previousScores = Integer.parseInt(dados[8]);
                String motivationLevel = dados[9].trim();
                String internetAccess = dados[10].trim();
                int tutoringSessions = Integer.parseInt(dados[11]);
                String familyIncome = dados[12].trim();
                String teacherQuality = dados[13].trim();
                String schoolType = dados[14].trim();
                String peerInfluence = dados[15].trim();
                int physicalActivity = Integer.parseInt(dados[16]);
                String learningDisabilities = dados[17].trim();
                String parentalEducationLevel = dados[18].trim();
                String distanceFromHome = dados[19].trim();
                String gender = dados[20].trim();
                int examScore = Integer.parseInt(dados[21]);
                

                Estudante estudante = new Estudante(id, name, hoursStudied, attendance, parentalInvolvement, accessToResources, extracurricularActivities, sleepHours, previousScores, motivationLevel, internetAccess, tutoringSessions, familyIncome, teacherQuality, schoolType, peerInfluence, physicalActivity, learningDisabilities, parentalEducationLevel, distanceFromHome, gender, examScore);
                arvore.insereAVL(estudante);
            }
            System.out.println("Dados lidos com sucesso!");
            return arvore;
        } catch (IOException e) 
        {
            System.out.println("Erro ao abrir CSV: " + e.getMessage());
        }
        return null;
    }

}
