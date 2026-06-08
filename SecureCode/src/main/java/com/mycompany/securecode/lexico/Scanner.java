package com.mycompany.securecode.lexico;

import java.util.ArrayList;
import java.util.List;

public class Scanner {
    private final String textoBruto;
    private final List<Token> tokens = new ArrayList<>();
    private int index = 0;
    private int linha = 1;
    private int coluna = 1;

    public Scanner(String textoBruto) {
        this.textoBruto = textoBruto;
    }

    public List<Token> gerarTokens() {
        while (!isAtEnd()) {
            char c = advance();
            
            switch (c) {
                case ' ':
                case '\r':
                case '\t':
                    break;
                case '\n':
                    linha++;
                    coluna = 1;
                    break;
                case ';':
                    addToken(TipoToken.PONTO_VIRGULA, ";");
                    break;
                case '"':
                    pegarString();
                    break;
                default:
                    if (letra(c) || c == '_') {
                        processarPalavra(c);
                    } else {
                        System.err.printf("Erro Lexico: Caractere inesperado '%c' na linha %d, coluna %d\n", c, linha, coluna - 1);
                    }
                    break;
            }
        }
        
        tokens.add(new Token(TipoToken.EOF, "", linha, coluna));
        return tokens;
    }

    private void pegarString() {
        int startCol = coluna - 1;
        StringBuilder sb = new StringBuilder();
        
        while (!isAtEnd() && peek() != '"') {
            if (peek() == '\n') {
                linha++;
                coluna = 1;
            }
            sb.append(advance());
        }

        if (isAtEnd()) {
            System.err.printf("Erro Lexico: String nao fechada na linha %d\n", linha);
            return;
        }

        advance(); 
        tokens.add(new Token(TipoToken.STRING, sb.toString(), linha, startCol));
    }

    private void processarPalavra(char firstChar) {
        int startCol = coluna - 1;
        StringBuilder sb = new StringBuilder();
        sb.append(firstChar);

        while (!isAtEnd() && (letraDigito(peek()) || peek() == '_')) {
            sb.append(advance());
        }

        String text = sb.toString();
        TipoToken type = acharTipo(text);

        tokens.add(new Token(type, text, linha, startCol));
    }

    private TipoToken acharTipo(String text) {
        switch (text) {
            case "AUDITORIA":      return TipoToken.AUDITORIA;
            case "DEFINIR":        return TipoToken.DEFINIR;
            case "EXECUTAR":       return TipoToken.EXECUTAR;
            case "FIM":            return TipoToken.FIM;
            case "REGRA":          return TipoToken.REGRA;
            case "NIVEL":          return TipoToken.NIVEL;
            case "SE":             return TipoToken.SE;
            case "ACAO":           return TipoToken.ACAO;
            case "BAIXA":          return TipoToken.BAIXA;
            case "MEDIA":          return TipoToken.MEDIA;
            case "ALTA":           return TipoToken.ALTA;
            case "CRITICA":        return TipoToken.CRITICA;
            case "TOKEN":          return TipoToken.TOKEN;
            case "SCOPE":          return TipoToken.SCOPE;
            case "USER_ROLE":      return TipoToken.USER_ROLE;
            case "FILE_TYPE":      return TipoToken.FILE_TYPE;
            case "PERMISSION":     return TipoToken.PERMISSION;
            case "CONTAINS":       return TipoToken.CONTAINS;
            case "EQUALS":         return TipoToken.EQUALS;
            case "MATCHES":        return TipoToken.MATCHES;
            case "NOT":            return TipoToken.NOT;
            case "AND":            return TipoToken.AND;
            case "OR":             return TipoToken.OR;
            case "REJEITAR":       return TipoToken.REJEITAR;
            case "NOTIFICAR":      return TipoToken.NOTIFICAR;
            case "SOLICITAR_MFA":  return TipoToken.SOLICITAR_MFA;
            case "LOG_ERROR":      return TipoToken.LOG_ERROR;
            default:               return TipoToken.ID; 
        }
    }

    private boolean isAtEnd() { return index >= textoBruto.length(); }
    private char advance() { coluna++; return textoBruto.charAt(index++); }
    private char peek() { return isAtEnd() ? '\0' : textoBruto.charAt(index); }
    private boolean letra(char c) { return (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z'); }
    private boolean digito(char c) { return c >= '0' && c <= '9'; }
    private boolean letraDigito(char c) { return letra(c) || digito(c); }
    private void addToken(TipoToken type, String value) { tokens.add(new Token(type, value, linha, coluna - 1)); }
}