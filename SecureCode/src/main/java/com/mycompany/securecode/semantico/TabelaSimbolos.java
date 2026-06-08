package com.mycompany.securecode.semantico;

import java.util.HashMap;
import java.util.Map;

public class TabelaSimbolos {
    
    private final Map<String, String> simbolos = new HashMap<>();

        public void adicionarRegra(String nome, String prioridade, int linha, int coluna) {
        if (simbolos.containsKey(nome)) {
            throw new RuntimeException(String.format(
                "Erro Semantico: A regra '%s' ja foi declarada anteriormente. (Linha: %d, Coluna: %d)", 
                nome, linha, coluna));
        }
        simbolos.put(nome, prioridade);
    }

    public boolean existe(String nome) {
        return simbolos.containsKey(nome);
    }
}