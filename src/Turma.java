public class Turma {

    private String nomeTurma;
    private String[] alunos;

    public Turma() {
        this.nomeTurma = "Sem Nome";
        this.alunos = new String[5];
    }

    public Turma(String nomeTurma, String[] alunos) {
        this.nomeTurma = nomeTurma;
        this.alunos = alunos;
    }

    public void imprimirTurma() {
        System.out.println("Turma: " + nomeTurma);
        for (int i = 0; i < alunos.length; i++) {
            if (alunos[i] == null){
                break;
            }
            System.out.println("Aluno " + (i + 1) + ": " + alunos[i]);
        }
    }

    public int quantidadeAlunos() {
        int contador = 0;
        for (int i = 0; i < alunos.length; i++) {
            if (alunos[i] != null) {
                contador++;
            }
        }
        return contador;
    }

    public boolean buscarAluno(String nome) {
        for (int i = 0; i < alunos.length; i++) {
            if (alunos[i] != null && alunos[i].equalsIgnoreCase(nome)) {
                return true;
            }
        }
        return false;
    }
}