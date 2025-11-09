package com.pharmacie.gestion_pharmacie.config;

import com.pharmacie.gestion_pharmacie.entites.*;
import com.pharmacie.gestion_pharmacie.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private CategorieRepository categorieRepository;

    @Autowired
    private FournisseurRepository fournisseurRepository;

    @Autowired
    private TagRepository tagRepository;

    @Autowired
    private ProduitRepository produitRepository;

    @Override
    public void run(String... args) throws Exception {
        // Charger les données seulement si la base est vide
        if (categorieRepository.count() == 0) {
            loadData();
        }
    }

    private void loadData() {
        // Catégories
        Categorie antibiotiques = categorieRepository.save(new Categorie("Antibiotiques", "Médicaments utilisés pour traiter les infections bactériennes."));
        Categorie antalgiques = categorieRepository.save(new Categorie("Antalgiques", "Médicaments pour soulager la douleur."));
        Categorie vitamines = categorieRepository.save(new Categorie("Vitamines", "Compléments nutritionnels et fortifiants."));
        Categorie antiseptiques = categorieRepository.save(new Categorie("Antiseptiques", "Produits désinfectants pour usage externe."));

        // Fournisseurs
        Fournisseur pharmaMaroc = fournisseurRepository.save(new Fournisseur("PharmaMaroc", "contact@pharmamaroc.ma", "Casablanca, Maroc"));
        Fournisseur medisupFrance = fournisseurRepository.save(new Fournisseur("Medisup France", "info@medisup.fr", "Paris, France"));
        Fournisseur sandoz = fournisseurRepository.save(new Fournisseur("Sandoz", "export@sandoz.com", "Bâle, Suisse"));
        Fournisseur cooperPharma = fournisseurRepository.save(new Fournisseur("Cooper Pharma", "support@cooperpharma.ma", "Rabat, Maroc"));

        // Tags
        Tag sansOrdonnance = tagRepository.save(new Tag("Sans ordonnance"));
        Tag prescriptionObligatoire = tagRepository.save(new Tag("Prescription obligatoire"));
        Tag enPromotion = tagRepository.save(new Tag("En promotion"));
        Tag stockLimite = tagRepository.save(new Tag("Stock limité"));
        Tag importe = tagRepository.save(new Tag("Importé"));

        // Produit 1 - Amoxicilline
        Produit produit1 = new Produit("Amoxicillinre 500mg", "Antibiotique à large spectre.",
                new BigDecimal("45.00"), "AWX500-2025", LocalDate.of(2026, 3, 10));
        produit1.setCategorie(antibiotiques);
        produit1.setFournisseur(pharmaMaroc);

        // Créer et associer le détail pour le produit 1
        DetailProduit detail1 = new DetailProduit("Sanofi", "France", "Amoxicillinre trihydratée 500 mg", "500 mg", "Infections ORL et respiratoires");
        produit1.setDetailProduit(detail1);

        produit1.addTag(prescriptionObligatoire);
        produitRepository.save(produit1);

        // Produit 2 - Doliprane
        Produit produit2 = new Produit("Doliprane 500mg", "Antalgique et antipyrétique.",
                new BigDecimal("25.50"), "DLP500-2025", LocalDate.of(2025, 11, 1));
        produit2.setCategorie(antalgiques);
        produit2.setFournisseur(medisupFrance);

        DetailProduit detail2 = new DetailProduit("Bayer", "Allemagne", "Paracétanol 500 mg", "500 mg", "Douleurs légères à modérées, fièvre");
        produit2.setDetailProduit(detail2);

        produit2.addTag(sansOrdonnance);
        produit2.addTag(enPromotion);
        produitRepository.save(produit2);

        // Produit 3 - Vitamine C
        Produit produit3 = new Produit("Vitamine C 1000mg", "Complément pour renforcer les défenses.",
                new BigDecimal("30.00"), "VITC1000-2025", LocalDate.of(2026, 6, 15));
        produit3.setCategorie(vitamines);
        produit3.setFournisseur(sandoz);

        DetailProduit detail3 = new DetailProduit("Pfizer", "États-Unis", "Vitamine C 1000 mg", "1000 mg", "Renforcement immunitaire");
        produit3.setDetailProduit(detail3);

        produit3.addTag(sansOrdonnance);
        produit3.addTag(importe);
        produitRepository.save(produit3);

        // Produit 4 - Bétadine
        Produit produit4 = new Produit("Bétadine Solution 10%", "Désinfectant pour usage externe.",
                new BigDecimal("18.00"), "BETADINE10-2025", LocalDate.of(2027, 1, 30));
        produit4.setCategorie(antiseptiques);
        produit4.setFournisseur(cooperPharma);

        DetailProduit detail4 = new DetailProduit("Johnson & Johnson", "Maroc", "Povidone iodée 10%", "10%", "Désinfection des plaies");
        produit4.setDetailProduit(detail4);

        produit4.addTag(sansOrdonnance);
        produit4.addTag(stockLimite);
        produitRepository.save(produit4);

        // Produit 5 - Nurofen
        Produit produit5 = new Produit("Nurofen 400mg", "Soulage la douleur et la fièvre.",
                new BigDecimal("42.00"), "NURO400-2025", LocalDate.of(2026, 2, 20));
        produit5.setCategorie(antalgiques);
        produit5.setFournisseur(sandoz);

        DetailProduit detail5 = new DetailProduit("GSK", "Royaume-Uni", "Ibuprofène 400 mg", "400 mg", "Inflammations et douleurs musculaires");
        produit5.setDetailProduit(detail5);

        produit5.addTag(sansOrdonnance);
        produit5.addTag(importe);
        produitRepository.save(produit5);

        System.out.println("Données initiales chargées avec succès!");
    }
}