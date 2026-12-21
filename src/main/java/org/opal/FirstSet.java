package org.opal;

import java.util.EnumSet;

public class FirstSet {


  public static final EnumSet<Token.Kind> STANDARD_STATEMENT = EnumSet.of (
    Token.Kind.BREAK,
    Token.Kind.L_BRACE,
    Token.Kind.CONTINUE,
    Token.Kind.DO,
    Token.Kind.FOR,
    Token.Kind.LOOP,
    Token.Kind.SEMICOLON,
    Token.Kind.IF,
    Token.Kind.RETURN,
    Token.Kind.UNTIL,
    Token.Kind.WHILE
  );


  public static final EnumSet<Token.Kind> EXPRESSION = EnumSet.of (
    Token.Kind.IDENTIFIER,
    Token.Kind.L_PARENTHESIS,
    Token.Kind.CAST,
    Token.Kind.DIVINE,
    Token.Kind.TRANSMUTE,
    Token.Kind.NEW,
    Token.Kind.DELETE,
    Token.Kind.AMPERSAND,
    Token.Kind.ASTERISK,
    Token.Kind.EXCLAMATION,
    Token.Kind.MINUS,
    Token.Kind.PLUS,
    Token.Kind.TILDE,
    Token.Kind.FALSE,
    Token.Kind.TRUE,
    Token.Kind.CHARACTER_LITERAL,
    Token.Kind.FLOAT32_LITERAL,
    Token.Kind.FLOAT64_LITERAL,
    Token.Kind.INT32_LITERAL,
    Token.Kind.INT64_LITERAL,
    Token.Kind.NULL,
    Token.Kind.STRING_LITERAL,
    Token.Kind.UINT32_LITERAL,
    Token.Kind.UINT64_LITERAL
  );

  public static final EnumSet<Token.Kind> LITERAL = EnumSet.of (
    Token.Kind.FALSE,
    Token.Kind.TRUE,
    Token.Kind.CHARACTER_LITERAL,
    Token.Kind.FLOAT32_LITERAL,
    Token.Kind.FLOAT64_LITERAL,
    Token.Kind.INT32_LITERAL,
    Token.Kind.INT64_LITERAL,
    Token.Kind.NULL,
    Token.Kind.STRING_LITERAL,
    Token.Kind.UINT32_LITERAL,
    Token.Kind.UINT64_LITERAL
  );

  // DECLARATORS

  public static final EnumSet<Token.Kind> PRIMITIVE_TYPE =
    EnumSet.of (
      Token.Kind.BOOL,
      Token.Kind.DOUBLE,
      Token.Kind.FLOAT,
      Token.Kind.FLOAT32,
      Token.Kind.FLOAT64,
      Token.Kind.INT,
      Token.Kind.INT8,
      Token.Kind.INT16,
      Token.Kind.INT32,
      Token.Kind.INT64,
      Token.Kind.LONG,
      Token.Kind.NULL_T,
      Token.Kind.SHORT,
      Token.Kind.UINT,
      Token.Kind.UINT8,
      Token.Kind.UINT16,
      Token.Kind.UINT32,
      Token.Kind.UINT64,
      Token.Kind.VOID
    );

}
