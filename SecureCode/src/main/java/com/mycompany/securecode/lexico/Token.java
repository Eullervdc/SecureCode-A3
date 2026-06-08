package com.mycompany.securecode.lexico;

public class Token {
    private final TipoToken type;
    private final String value;
    private final int line;
    private final int column;

    public Token(TipoToken type, String value, int line, int column) {
        this.type = type;
        this.value = value;
        this.line = line;
        this.column = column;
    }

    public TipoToken getType() { return type; }
    public String getValue() { return value; }
    public int getLine() { return line; }
    public int getColumn() { return column; }

    @Override
    public String toString() {
        return String.format("Token[%s, '%s', Linha:%d, Col:%d]", type, value, line, column);
    }
}