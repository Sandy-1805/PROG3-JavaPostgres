package com.productmanagement;

import com.productmanagement.dao.dataRetriever;
import com.productmanagement.model.Product;
import com.productmanagement.util.DBConnection;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Démarrage de l'application Product Management ===\n");
        
        // Tester la connexion à la base de données
        System.out.println("1. Test de connexion à la base de données...");
        DBConnection.testConnection();
        
        // Note : Pour l'instant, on ne peut pas exécuter les requêtes
        // car PostgreSQL n'est pas installé
        // Mais on peut montrer comment ça fonctionnerait
        
        System.out.println("\n2. Exemple d'utilisation des méthodes :");
        System.out.println("(Ces exemples ne fonctionneront que lorsque PostgreSQL sera installé)");
        
        dataRetriever retriever = new dataRetriever();
        
        // Exemple 1: Pagination
        System.out.println("\n   Exemple - Pagination (page 1, 5 éléments):");
        System.out.println("   List<Product> page1 = retriever.getProductList(1, 5);");
        
        // Exemple 2: Filtrage
        System.out.println("\n   Exemple - Filtrage par nom:");
        System.out.println("   List<Product> filtered = retriever.getProductsByCriteria(");
        System.out.println("       \"Laptop\",  // productName");
        System.out.println("       \"Electronics\",  // categoryName");
        System.out.println("       Instant.now().minus(30, ChronoUnit.DAYS),  // creationMin");
        System.out.println("       Instant.now()  // creationMax");
        System.out.println("   );");
        
        // Exemple 3: Filtrage + Pagination
        System.out.println("\n   Exemple - Filtrage + Pagination:");
        System.out.println("   List<Product> result = retriever.getProductsByCriteria(");
        System.out.println("       \"Laptop\", null, null, null, 1, 10");
        System.out.println("   );");
        
        System.out.println("\n=== Application prête! ===");
        System.out.println("\nPour utiliser cette application, vous devez:");
        System.out.println("1. Installer PostgreSQL");
        System.out.println("2. Exécuter les scripts SQL dans l'ordre:");
        System.out.println("   - init_db.sql");
        System.out.println("   - schema.sql");
        System.out.println("   - data.sql (avec vos données)");
        System.out.println("3. Redémarrer l'application");
    }
}