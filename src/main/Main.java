package main;

import model.Paciente;
import model.Sessao;
import java.time.LocalDate;
import model.Anamnese;
        
public class Main {
    public static void main(String[] args) {
        // Simulando o RF001 - Cadastro de Paciente
        Paciente p1 = new Paciente (1, "Thiago Felix", "(81)99244-5725");
        
        //Simulando o RF004 - Registro de Anamnese/Observações
        Anamnese anamnese1 = new Anamnese(1, "Paciente com lombalgia recorrente", p1);
        anamnese1.exibirAnamnese();
        
        // Simulando o RF002 - Registro de Sessao
        Sessao s1 = new Sessao(LocalDate.now(), 80.0, "Relaxante", p1);
        
        // Executando o protótipo
        System.out.println("Sistema PacientesMassoterapia iniciado...");
        s1.imprimirRecibo();
    } 
}
