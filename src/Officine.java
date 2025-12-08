import java.util.*;
import java.util.regex.*;

public class Officine {
    private Map<String, Integer> stock = new HashMap<>();
    private Map<String, List<String>> recettes = new HashMap<>();
    private Map<String, String> pluriels = new HashMap<>();
    private Set<String> knownItems = new HashSet<>();

    public Officine() {
        // Définir les correspondances singulier ↔ pluriel
        pluriels.put("œil de grenouille", "yeux de grenouille");
        pluriels.put("larme de brume funèbre", "larmes de brume funèbre");
        pluriels.put("radicelle de racine hurlante", "radicelles de racine hurlante");
        pluriels.put("pincée de poudre de lune", "pincées de poudre de lune");
        pluriels.put("croc de troll", "crocs de troll");
        pluriels.put("fragment d'écaille de dragonnet", "fragments d'écaille de dragonnet");
        pluriels.put("goutte de sang de citrouille", "gouttes de sang de citrouille");
        pluriels.put("fiole de glaires purulentes", "fioles de glaires purulentes");
        pluriels.put("bille d'âme évanescente", "billes d'âme évanescente");
        pluriels.put("soupçon de sels suffocants", "soupçons de sels suffocants");
        pluriels.put("baton de pâte sépulcrale", "batons de pâte sépulcrale");
        pluriels.put("bouffée d'essence de cauchemar", "bouffées d'essence de cauchemar");

        // Recettes (nom potion → ingrédients)
        recettes.put("fiole de glaires purulentes",
                Arrays.asList("2 larmes de brume funèbre", "1 goutte de sang de citrouille"));
        recettes.put("bille d'âme évanescente",
                Arrays.asList("3 pincées de poudre de lune", "1 œil de grenouille"));
        recettes.put("soupçon de sels suffocants",
                Arrays.asList("2 crocs de troll", "1 fragment d'écaille de dragonnet", "1 radicelle de racine hurlante"));
        recettes.put("baton de pâte sépulcrale",
                Arrays.asList("3 radicelles de racine hurlante", "1 fiole de glaires purulentes"));
        recettes.put("bouffée d'essence de cauchemar",
                Arrays.asList("2 pincées de poudre de lune", "2 larmes de brume funèbre"));

        // construire l'ensemble des items connus (formes singulier/pluriel et ingrédients)
        for (Map.Entry<String, String> e : pluriels.entrySet()) {
            knownItems.add(e.getKey());
            knownItems.add(e.getValue());
        }
        for (String potion : recettes.keySet()) {
            knownItems.add(potion);
            for (String ligne : recettes.get(potion)) {
                String ingr = normaliserNom(ligne.replaceAll("\\d+", "").trim());
                knownItems.add(ingr);
            }
        }
    }

    /** Ajoute des ingrédients au stock. */
    public void rentrer(String texte) {
        int quantite = extraireNombre(texte);
        String nom = normaliserNom(texte.replaceAll("\\d+", "").trim());
        if (!knownItems.contains(nom)) {
            throw new IllegalArgumentException("Item inconnu: " + nom);
        }
        if (quantite < 0) {
            throw new IllegalArgumentException("Quantité négative: " + quantite);
        }
        stock.put(nom, stock.getOrDefault(nom, 0) + quantite);
    }

    /** Enleve des ingrédients au stock. */
//    public void enlever(String texte) {
//        int quantite = extraireNombre(texte);
//        String nom = normaliserNom(texte.replaceAll("\\d+", "").trim());
//        stock.put(nom, stock.getOrDefault(nom, 0) - quantite);
//    }

    /** Retourne la quantité d’un ingrédient/potion */
    public int quantite(String nom) {
        String n = normaliserNom(nom);
        if (!knownItems.contains(n)) {
            throw new java.util.NoSuchElementException("Item inconnu: " + n);
        }
        return stock.getOrDefault(n, 0);
    }

    /** Prépare une potion donnée en suivant la recette */
    public int preparer(String texte) {
        int quantiteDemandee = extraireNombre(texte);
        String potion = normaliserNom(texte.replaceAll("\\d+", "").trim());

        if (quantiteDemandee < 0) {
            throw new IllegalArgumentException("Quantité négative: " + quantiteDemandee);
        }

        if (!recettes.containsKey(potion)) {
            throw new java.util.NoSuchElementException("Aucune recette trouvée pour " + potion);
        }

        List<String> ingredients = recettes.get(potion);

        // Calcul du nombre maximum de potions possibles
        int maxPossible = Integer.MAX_VALUE;
        for (String ligne : ingredients) {
            int qte = extraireNombre(ligne);
            String ingr = normaliserNom(ligne.replaceAll("\\d+", "").trim());
            int enStock = stock.getOrDefault(ingr, 0);
            maxPossible = Math.min(maxPossible, enStock / qte);
        }

        // If nothing can be prepared but some quantity was requested, throw
        if (maxPossible == 0 && quantiteDemandee > 0) {
            throw new IllegalStateException("Ingrédients insuffisants pour préparer: " + potion);
        }

        int nbPreparees = Math.min(maxPossible, quantiteDemandee);
        if (nbPreparees == 0) return 0;

        // Retirer les ingrédients du stock
        for (String ligne : ingredients) {
            int qte = extraireNombre(ligne);
            String ingr = normaliserNom(ligne.replaceAll("\\d+", "").trim());
            stock.put(ingr, stock.getOrDefault(ingr, 0) - qte * nbPreparees);
        }

        // Ajouter les potions préparées
        stock.put(potion, stock.getOrDefault(potion, 0) + nbPreparees);
        return nbPreparees;
    }

    // --- Utilitaires ---
    private int extraireNombre(String s) {
        Matcher m = Pattern.compile("(-?\\d+)").matcher(s);
        return m.find() ? Integer.parseInt(m.group(1)) : 1;
    }

    /** Normalise : gère pluriel/singulier */
    private String normaliserNom(String nom) {
        nom = nom.toLowerCase().trim();
        for (Map.Entry<String, String> e : pluriels.entrySet()) {
            if (nom.equals(e.getKey()) || nom.equals(e.getValue()))
                return e.getKey(); // Retourne la forme singulière
        }
        return nom;
    }

}
