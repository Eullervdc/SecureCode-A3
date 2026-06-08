package com.mycompany.securecode.lexico;

public enum TipoToken {
    
    AUDITORIA, DEFINIR, EXECUTAR, FIM, REGRA, NIVEL, SE, ACAO,
    
    
    BAIXA, MEDIA, ALTA, CRITICA,
    
    
    TOKEN, SCOPE, USER_ROLE, FILE_TYPE, PERMISSION,
    
    
    CONTAINS, EQUALS, MATCHES, NOT,
    
    
    AND, OR,
    
    
    REJEITAR, NOTIFICAR, SOLICITAR_MFA, LOG_ERROR,
    
    
    PONTO_VIRGULA, // ;
    
    
    ID,            
    STRING,        
    
    
    EOF
}