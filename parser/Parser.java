package parser;

import lexer.*;
import errors.ErrorHandler;
import java.util.*;

public class Parser {
    private List<Token> tokens;
    private int pos = 0;
    private ErrorHandler errors = new ErrorHandler();
    
    public Parser(List<Token> tokens) {
        this.tokens = tokens;
    }
    
    public void parse() {
        while (pos < tokens.size() && tokens.get(pos).type != TokenType.EOF) {
            Token current = tokens.get(pos);
            
            if (current.type == TokenType.SWITCH) {
                parseSwitch();
            } 
            else if (current.type == TokenType.ID || 
                     current.type == TokenType.TON_NOM || 
                     current.type == TokenType.TON_PRENOM) {
                // Simple affectation ou instruction
                pos++;
                if (pos < tokens.size() && tokens.get(pos).type == TokenType.ASSIGN) {
                    pos++; // skip =
                    // Expression simple
                    if (pos < tokens.size() && 
                        (tokens.get(pos).type == TokenType.NUMBER || 
                         tokens.get(pos).type == TokenType.ID ||
                         tokens.get(pos).type == TokenType.STRING)) {
                        pos++;
                    }
                }
                if (pos < tokens.size() && tokens.get(pos).type == TokenType.SEMICOLON) {
                    pos++;
                }
            }
            else {
                // Ignorer autres structures
                pos++;
            }
        }
        
        if (errors.hasErrors()) {
            System.out.println("✗ Analyse syntaxique échouée");
            errors.printErrors();
        } else {
            System.out.println("✓ Analyse syntaxique réussie");
        }
    }
    
    private void parseSwitch() {
        System.out.println("Analyse d'un switch...");
        pos++; // skip 'switch'
        
        if (pos < tokens.size() && tokens.get(pos).type == TokenType.LPAREN) pos++;
        else errors.add("'(' attendu après switch", tokens.get(pos-1).line);
        
        // Expression
        if (pos < tokens.size() && 
            (tokens.get(pos).type == TokenType.ID || 
             tokens.get(pos).type == TokenType.NUMBER)) {
            pos++;
        }
        
        if (pos < tokens.size() && tokens.get(pos).type == TokenType.RPAREN) pos++;
        else errors.add("')' attendu", tokens.get(pos-1).line);
        
        if (pos < tokens.size() && tokens.get(pos).type == TokenType.LBRACE) pos++;
        else errors.add("'{' attendu", tokens.get(pos-1).line);
        
        // Cases
        while (pos < tokens.size() && tokens.get(pos).type != TokenType.RBRACE) {
            if (tokens.get(pos).type == TokenType.CASE) {
                parseCase();
            } else if (tokens.get(pos).type == TokenType.DEFAULT) {
                parseDefault();
            } else {
                errors.add("'case' ou 'default' attendu", tokens.get(pos).line);
                break;
            }
        }
        
        if (pos < tokens.size() && tokens.get(pos).type == TokenType.RBRACE) {
            pos++;
            System.out.println("Switch analysé avec succès");
        } else {
            errors.add("'}' attendu pour fermer le switch", tokens.get(pos-1).line);
        }
    }
    
    private void parseCase() {
        pos++; // skip 'case'
        
        // Expression du case
        if (pos < tokens.size() && 
            (tokens.get(pos).type == TokenType.NUMBER || 
             tokens.get(pos).type == TokenType.ID ||
             tokens.get(pos).type == TokenType.STRING)) {
            pos++;
        } else {
            errors.add("Expression attendue après 'case'", tokens.get(pos).line);
        }
        
        if (pos < tokens.size() && tokens.get(pos).type == TokenType.COLON) {
            pos++;
        } else {
            errors.add("':' attendu après l'expression du case", tokens.get(pos).line);
        }
        
        // Instructions jusqu'au prochain case/default/}
        while (pos < tokens.size() && 
               tokens.get(pos).type != TokenType.CASE &&
               tokens.get(pos).type != TokenType.DEFAULT &&
               tokens.get(pos).type != TokenType.RBRACE) {
            pos++;
        }
    }
    
    private void parseDefault() {
        pos++; // skip 'default'
        
        if (pos < tokens.size() && tokens.get(pos).type == TokenType.COLON) {
            pos++;
        } else {
            errors.add("':' attendu après 'default'", tokens.get(pos).line);
        }
        
        // Instructions
        while (pos < tokens.size() && 
               tokens.get(pos).type != TokenType.CASE &&
               tokens.get(pos).type != TokenType.DEFAULT &&
               tokens.get(pos).type != TokenType.RBRACE) {
            pos++;
        }
    }
}