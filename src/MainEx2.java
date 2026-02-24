public class MainEx2 {
    public static void main(String[] args) {

        String[] alunos = new String[5];
        alunos[0] = "Giancarlo";
        alunos[1] = "Bruno Carlo";
        alunos[2] = "Carlo";

        Turma turma = new Turma("POO II", alunos);

        turma.imprimirTurma();
        System.out.println("Qtd cadastrados: " + turma.quantidadeAlunos());
        System.out.println("Buscar giancarlo: " + turma.buscarAluno("giancarlo"));
        System.out.println("Buscar Carlos: " + turma.buscarAluno("Maria"));
    }
}