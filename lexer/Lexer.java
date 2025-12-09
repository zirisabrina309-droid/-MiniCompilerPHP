package lexer;

import java.util.*;

public class Lexer {
    private String input;
    private int pos = 0;
    private int line = 1;
    
    public Lexer(String input) {
        this.input = input;
    }
    
    public List<Token> tokenize() {
        List<Token> tokens = new ArrayList<>();
        while (pos < input.length()) {
            char c = input.charAt(pos);
            
            if (Character.isWhitespace(c)) {
                if (c == '\n') line++;
                pos++;
            }
            else if (c == '$') {
                // Variable
                pos++;
                int start = pos;
                while (pos < input.length() && 
                      (Character.isLetterOrDigit(input.charAt(pos)) || input.charAt(pos) == '_')) {
                    pos++;
                }
                String varName = input.substring(start, pos);
                tokens.add(new Token(TokenType.ID, "$" + varName, line));
            }
            else if (Character.isLetter(c)) {
                // Mot-clé ou identifiant
                int start = pos;
                while (pos < input.length() && Character.isLetterOrDigit(input.charAt(pos))) {
                    pos++;
                }
                String word = input.substring(start, pos);
                
                TokenType type;
                switch (word) {
                    case "switch": type = TokenType.SWITCH; break;
                    case "case": type = TokenType.CASE; break;
                    case "default": type = TokenType.DEFAULT; break;
                    case "if": type = TokenType.IF; break;
                    case "else": type = TokenType.ELSE; break;
                    case "while": type = TokenType.WHILE; break;
                    case "for": type = TokenType.FOR; break;
                    case "break": type = TokenType.BREAK; break;
                    case "mohamed": type = TokenType.TON_NOM; break;
                    case "ali": type = TokenType.TON_PRENOM; break;
                    default: type = TokenType.ID; break;
                }
                tokens.add(new Token(type, word, line));
            }
            else if (Character.isDigit(c)) {
                // Nombre
                int start = pos;
                while (pos < input.length() && Character.isDigit(input.charAt(pos))) {
                    pos++;
                }
                String num = input.substring(start, pos);
                tokens.add(new Token(TokenType.NUMBER, num, line));
            }
            else {
                // Symboles
                switch (c) {
                    case '=': 
                        tokens.add(new Token(TokenType.ASSIGN, "=", line)); 
                        break;
                    case '(': tokens.add(new Token(TokenType.LPAREN, "(", line)); break;
                    case ')': tokens.add(new Token(TokenType.RPAREN, ")", line)); break;
                    case '{': tokens.add(new Token(TokenType.LBRACE, "{", line)); break;
                    case '}': tokens.add(new Token(TokenType.RBRACE, "}", line)); break;
                    case ';': tokens.add(new Token(TokenType.SEMICOLON, ";", line)); break;
                    case ':': tokens.add(new Token(TokenType.COLON, ":", line)); break;
                    case '+': tokens.add(new Token(TokenType.PLUS, "+", line)); break;
                    case '-': tokens.add(new Token(TokenType.MINUS, "-", line)); break;
                }
                pos++;
            }
        }
        tokens.add(new Token(TokenType.EOF, "", line));
        return tokens;
    }
}