package com.mycompany.securecode.sintatico;

import com.mycompany.securecode.lexico.Token;
import com.mycompany.securecode.lexico.TipoToken;
import static com.mycompany.securecode.lexico.TipoToken.MATCHES;
import com.mycompany.securecode.semantico.Regra;
import com.mycompany.securecode.semantico.TabelaSimbolos;
import java.util.List;

public class Parser {
    private final List<Token> tokens;
    private int posicaoAtual = 0;
    
    private final TabelaSimbolos tabela = new TabelaSimbolos();
    
    private final java.util.List<Regra> regrasCompiladas = new java.util.ArrayList<>();

    public Parser(List<Token> tokens) {
        this.tokens = tokens;
    }

    public void parse() {
        try {
            projeto();
            System.out.println("=== ANALISE SINTATICA E SEMANTICA CONCLUIDAS COM SUCESSO ===");
        } catch (RuntimeException e) {
            System.err.println(e.getMessage());
        }
    }

    private void projeto() {
        exigirToken(TipoToken.AUDITORIA, "Esperado 'AUDITORIA' no inicio do arquivo.");
        exigirToken(TipoToken.ID, "Esperado um identificador para o nome da auditoria.");
        exigirToken(TipoToken.DEFINIR, "Esperada a palavra-chave 'DEFINIR' antes das regras.");
        
        regras();
        
        exigirToken(TipoToken.EXECUTAR, "Esperada a palavra-chave 'EXECUTAR' apos as regras.");
        exigirToken(TipoToken.FIM, "Esperada a palavra-chave 'FIM' no termino do projeto.");
        exigirToken(TipoToken.EOF, "Tokens residuais encontrados apos o fim do programa.");
    }

    private void __regras_loop() {
        validarRegra();
        while (verificarTipo(TipoToken.REGRA)) {
            validarRegra();
        }
    }

    private void regras() {
        __regras_loop();
    }

        private void validarRegra() {
        exigirToken(TipoToken.REGRA, "Esperada a palavra-chave 'REGRA'.");
        
        Token tokenNomeRegra = exigirToken(TipoToken.ID, "Esperado um identificador para o nome da regra.");
        String nomeRegra = tokenNomeRegra.getValue();
        
        exigirToken(TipoToken.NIVEL, "Esperada a palavra-chave 'NIVEL'.");
        String nivelPrioridade = prioridade();
        
        tabela.adicionarRegra(nomeRegra, nivelPrioridade, tokenNomeRegra.getLine(), tokenNomeRegra.getColumn());
        
        exigirToken(TipoToken.SE, "Esperada a palavra-chave 'SE' para iniciar a condicao.");
        
                String chaveSeguranca = peek().getValue(); 
        chave();
        String operadorSeguranca = peek().getValue();
        operador();
        String valorSeguranca = peek().getValue();
        exigirToken(TipoToken.STRING, "Esperado um valor em texto entre aspas (String).");
        
               while (match(TipoToken.AND, TipoToken.OR)) {
            validarTermo();
        }
        
        exigirToken(TipoToken.ACAO, "Esperada a palavra-chave 'ACAO' para o resultado da regra.");
        String acaoResultado = resultado();
        
        if (nivelPrioridade.equals("BAIXA") && acaoResultado.equals("REJEITAR")) {
            throw new RuntimeException(String.format(
                "Erro Semantico: Regra de nivel 'BAIXA' ('%s') nao pode conter a acao 'REJEITAR' sem justificativa. (Linha: %d)", 
                nomeRegra, tokenNomeRegra.getLine()));
        }
        
                regrasCompiladas.add(new Regra(nomeRegra, nivelPrioridade, chaveSeguranca, operadorSeguranca, valorSeguranca, acaoResultado));
        
        exigirToken(TipoToken.PONTO_VIRGULA, "Esperado ';' no final da regra.");
    }

       private String prioridade() {
        if (match(TipoToken.BAIXA, TipoToken.MEDIA, TipoToken.ALTA, TipoToken.CRITICA)) {
            return previous().getValue(); // Retorna o texto da prioridade (ex: "BAIXA")
        }
        throw error(peek(), "Esperado um nivel de prioridade valido (BAIXA, MEDIA, ALTA, CRITICA).");
    }

    private void checarCondicao() {
        validarTermo();
        while (match(TipoToken.AND, TipoToken.OR)) {
            validarTermo();
        }
    }

    private void validarTermo() {
        chave();
        operador();
        exigirToken(TipoToken.STRING, "Esperado um valor em texto entre aspas (String).");
    }

    private void chave() {
        if (match(TipoToken.TOKEN, TipoToken.SCOPE, TipoToken.USER_ROLE, TipoToken.FILE_TYPE, TipoToken.PERMISSION)) {
            return;
        }
        throw error(peek(), "Esperada uma chave de seguranca valida (TOKEN, SCOPE, USER_ROLE, FILE_TYPE, PERMISSION).");
    }

    private void operador() {
        if (match(TipoToken.CONTAINS, TipoToken.EQUALS, MATCHES, TipoToken.NOT)) {
            return;
        }
        throw error(peek(), "Esperado um operador valido (CONTAINS, EQUALS, MATCHES, NOT).");
    }

        private String resultado() {
        if (match(TipoToken.REJEITAR, TipoToken.NOTIFICAR, TipoToken.SOLICITAR_MFA, TipoToken.LOG_ERROR)) {
            return previous().getValue(); // Retorna o texto da acao (ex: "REJEITAR")
        }
        throw error(peek(), "Esperado um resultado/acao valida (REJEITAR, NOTIFICAR, SOLICITAR_MFA, LOG_ERROR).");
    }

    private boolean match(TipoToken... types) {
        for (TipoToken type : types) {
            if (verificarTipo(type)) {
                proximo();
                return true;
            }
        }
        return false;
    }

    private Token exigirToken(TipoToken type, String message) {
        if (verificarTipo(type)) return proximo();
        throw error(peek(), message);
    }

    private boolean verificarTipo(TipoToken type) {
        if (isAtEnd()) return type == TipoToken.EOF;
        return peek().getType() == type;
    }

    private Token proximo() {
        if (!isAtEnd()) posicaoAtual++;
        return previous();
    }

    private boolean isAtEnd() {
        return peek().getType() == TipoToken.EOF;
    }

    private Token peek() {
        return tokens.get(posicaoAtual);
    }

    private Token previous() {
        return tokens.get(posicaoAtual - 1);
    }

    private RuntimeException error(Token token, String message) {
        return new RuntimeException(String.format("Erro Sintatico: %s Encontrado '%s' na Linha %d, Coluna %d.", 
                message, token.getValue(), token.getLine(), token.getColumn()));
    }
    
    public java.util.List<Regra> getRegrasCompiladas() {
    return regrasCompiladas;
}
}