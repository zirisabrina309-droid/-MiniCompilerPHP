import lexer.Lexer;
import lexer.Token;
import parser.Parser;
import java.util.List;
import java.io.*;

public class Main {
    public static void main(String[] args) {
        String filename = "test.txt";  // Fichier réel
        String displayName = "test.php";  // Nom affiché
        
        if (args.length > 0) {
            filename = args[0];
            displayName = args[0].replace(".txt", ".php");
        }
        
        try {
            BufferedReader reader = new BufferedReader(new FileReader(filename));
            StringBuilder content = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
            reader.close();
            
            System.out.println("=== MINI COMPILATEUR PHP ===\n");
            System.out.println("Fichier analysé : " + displayName);
            System.out.println("\nCode source :");
            System.out.println(content.toString());
            System.out.println("=".repeat(50));
            
            // Analyse lexicale
            System.out.println("\n1. ANALYSE LEXICALE :");
            System.out.println("-".repeat(30));
            Lexer lexer = new Lexer(content.toString());
            List<Token> tokens = lexer.tokenize();
            
            for (Token token : tokens) {
                System.out.println(token);
            }
            
            // Analyse syntaxique
            System.out.println("\n\n2. ANALYSE SYNTAXIQUE :");
            System.out.println("-".repeat(30));
            Parser parser = new Parser(tokens);
            parser.parse();
            
            System.out.println("\n" + "=".repeat(50));
            System.out.println("Fin de la compilation.");
            
        } catch (IOException e) {
            System.err.println("Erreur: Fichier non trouvé - " + displayName);
            System.err.println("Placez " + filename + " dans le dossier du projet.");
        }
    }
}