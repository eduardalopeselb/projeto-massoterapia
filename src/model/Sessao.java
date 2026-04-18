package model;

import java.time.LocalDate;

public class Sessao {
    private int id;
    private LocalDate data;
    private double valor;
    private String tipoMassagem;
    private Paciente paciente; // Regra de negócio: a sessão precisa de um paciente
    
    public Sessao(LocalDate data, double valor, String tipo, Paciente paciente) {
        this.data = data;
        this.valor = valor;
        this.tipoMassagem = tipo;
        this.paciente = paciente;
    }
    
    public void imprimirRecibo() {
        System.out.println("--- COMPROVANTE DE SESSÃO ---");
        System.out.println("Paciente: " + paciente.getNome());
        System.out.println("Tipo: " + tipoMassagem);
        System.out.println("Valor: R$ " + valor);
        System.out.println("Data: " + data);
        System.out.println("-----------------------------");
    }
}
