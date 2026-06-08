package com.mycompany.securecode;

import com.mycompany.securecode.lexico.Scanner;
import com.mycompany.securecode.lexico.Token;
import com.mycompany.securecode.sintatico.Parser;
import com.mycompany.securecode.semantico.AnalisadorEstatico;
import com.mycompany.securecode.semantico.Regra;
import java.util.ArrayList;
import java.util.List;

public class SecureCode {

    public static void main(String[] args) {
        
        String regrasSeguranca = 
            "AUDITORIA ANALISE_PRODUCAO\n" +
            "DEFINIR\n" +
            "  REGRA BLOQUEIA_VISITANTE NIVEL ALTA SE USER_ROLE EQUALS \"VISITANTE\" ACAO REJEITAR;\n" +
            "  REGRA ALERTA_TOKEN_EXPOSTO NIVEL CRITICA SE TOKEN EQUALS \"chave_secreta_123\" ACAO LOG_ERROR;\n" +
            "EXECUTAR\n" +
            "FIM";

        System.out.println("=== EXECUCAO DO COMPILADOR SECURECODE ===");
        
        
        Scanner scanner = new Scanner(regrasSeguranca);
        List<Token> tokens = scanner.gerarTokens();
        
        Parser parser = new Parser(tokens);
        parser.parse();
        
        
        List<Regra> regrasValidadas = parser.getRegrasCompiladas();
        
        
        List<String> arquivoLogSimulado = new ArrayList<>();
        arquivoLogSimulado.add("INFO: 20:41:00 - Conexão estabelecida com IP 192.168.0.1");
        arquivoLogSimulado.add("WARN: 20:41:05 - Tentativa de login efetuada por USER_ROLE = \"VISITANTE\"");
        arquivoLogSimulado.add("INFO: 20:41:12 - Requisição enviada contendo TOKEN = \"token_comum\"");
        arquivoLogSimulado.add("CRIT: 20:41:30 - Vazamento detectado de TOKEN = \"chave_secreta_123\" no arquivo index.js");

        
        AnalisadorEstatico motor = new AnalisadorEstatico();
        motor.processarLog(regrasValidadas, arquivoLogSimulado);
    }
}