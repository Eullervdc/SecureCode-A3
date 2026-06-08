package com.mycompany.securecode.semantico;

import java.util.List;

public class AnalisadorEstatico {

      public void processarLog(List<Regra> regras, List<String> linhasLog) {
        System.out.println("\n=== INICIANDO MOTOR DE INFERENCIA (AUDITORIA DE LOG) ===");
        
        int contadorErros = 0;

        for (int i = 0; i < linhasLog.size(); i++) {
            String linha = linhasLog.get(i);
            int numeroLinhaLog = i + 1;

            for (Regra regra : regras) {
                boolean violou = false;

               
                if (regra.getOperador().equals("EQUALS")) {
                    if (linha.contains(regra.getChave()) && linha.contains("\"" + regra.getValor() + "\"")) {
                        violou = true;
                    }
                } else if (regra.getOperador().equals("CONTAINS")) {
                    if (linha.contains(regra.getChave()) && linha.contains(regra.getValor())) {
                        violou = true;
                    }
                } else if (regra.getOperador().equals("NOT")) {
                    if (linha.contains(regra.getChave()) && !linha.contains(regra.getValor())) {
                        violou = true;
                    }
                }

                if (violou) {
                    contadorErros++;
                    System.out.printf("[ALERTA] Violação na Linha %d do Log! Regra: %s | Nivel: %s | Ação: %s\n",
                            numeroLinhaLog, regra.getNome(), regra.getPrioridade(), regra.getAcao());
                    System.out.println("  -> Conteúdo afetado: " + linha);
                }
            }
        }

        if (contadorErros == 0) {
            System.out.println("Auditoria finalizada: Nenhuma atividade suspeita encontrada.");
        } else {
            System.out.printf("Auditoria finalizada: %d vulnerabilidade(s)/padrão(ões) detectado(s).\n", contadorErros);
        }
    }
}