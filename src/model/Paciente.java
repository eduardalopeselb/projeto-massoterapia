
package model;

public class Paciente {
    private int id;
    private String nome;
    private String telefone;
    
    //Construtor
    public Paciente(int id, String nome, String telefone) {
        this.id = id;
        this.nome = nome;
        this.telefone = telefone;
    }
    
    //Getters
    public String getNome() { return nome; }
    public String getTelefone() { return telefone; }
    public int getId() { return id; }
    }
    
