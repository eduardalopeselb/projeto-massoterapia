package model;

public class Anamnese {
    private int id;
    private String observacoes;
    private Paciente paciente; // Relacionamento com a classe Paciente
    
    public Anamnese (int id, String observacoes, Paciente paciente) {
        this.id = id;
        this.observacoes = observacoes;
        this.paciente = paciente;
    }
    
   // Método para exibir as informações de saúde
    public void exibirAnamnese() {
        System.out.println("--- FICHA DE ANAMNESE (SAÚDE) ---");
        System.out.println("Pacinete: " + paciente.getNome());
        System.out.println("Observações: " + observacoes);
        System.out.println("---------------------------------");
    }
}
