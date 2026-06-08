package com.mycompany.securecode.semantico;

public class Regra {
    private final String nome;
    private final String prioridade;
    private final String chave;
    private final String operador;
    private final String valor;
    private final String acao;

    public Regra(String nome, String prioridade, String chave, String operador, String valor, String acao) {
        this.nome = nome;
        this.prioridade = prioridade;
        this.chave = chave;
        this.operador = operador;
        this.valor = valor;
        this.acao = acao;
    }

    public String getNome() { return nome; }
    public String getPrioridade() { return prioridade; }
    public String getChave() { return chave; }
    public String getOperador() { return operador; }
    public String getValor() { return valor; }
    public String getAcao() { return acao; }
}