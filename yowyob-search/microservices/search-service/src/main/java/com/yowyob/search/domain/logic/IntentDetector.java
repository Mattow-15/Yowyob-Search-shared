package com.yowyob.search.domain.logic;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Détecte l'intention sémantique d'une requête utilisateur.
 *
 * Intents disponibles (par ordre de priorité de détection) :
 *  - PRODUCT_SEARCH  : l'utilisateur veut acheter / commander un produit précis
 *  - PROFILE_SEARCH  : l'utilisateur cherche un commerce / prestataire (fiche profil)
 *  - RECOMMENDATION  : l'utilisateur veut une recommandation
 *  - INFORMATION     : l'utilisateur cherche une info pratique (horaires, prix, contact)
 *  - NAVIGATION      : l'utilisateur cherche un itinéraire / une adresse
 *  - GENERAL         : cas générique, pas d'intent spécifique détecté
 */
public class IntentDetector {

    public enum Intent {
        PRODUCT_SEARCH,
        PROFILE_SEARCH,
        RECOMMENDATION,
        INFORMATION,
        NAVIGATION,
        GENERAL
    }

    // LinkedHashMap pour garantir l'ordre d'évaluation (du plus spécifique au plus général)
    private static final Map<Intent, List<String>> INTENT_KEYWORDS;

    static {
        INTENT_KEYWORDS = new LinkedHashMap<>();

        // Recherche d'un produit à acheter / commander
        INTENT_KEYWORDS.put(Intent.PRODUCT_SEARCH, List.of(
            "acheter", "commander", "prix de", "combien coûte", "combien coute",
            "disponible", "en stock", "livraison", "commander en ligne",
            "je veux acheter", "je cherche à acheter", "trouver un produit"
        ));

        // Recherche d'un profil commerce / prestataire
        INTENT_KEYWORDS.put(Intent.PROFILE_SEARCH, List.of(
            "profil", "fiche", "boutique", "commerce", "entreprise",
            "prestataire", "fournisseur", "agence", "société", "compagnie",
            "voir le profil", "fiche du commerce", "informations sur"
        ));

        // Recommandation / conseil
        INTENT_KEYWORDS.put(Intent.RECOMMENDATION, List.of(
            "meilleur", "mieux", "recommande", "conseil", "top",
            "où manger", "où acheter", "où trouver",
            "suggestion", "propose", "bonne adresse",
            "manger", "faim", "boire", "soif",
            "veux trouver", "besoin", "envie", "chercher"
        ));

        // Information pratique (horaires, prix, contact)
        INTENT_KEYWORDS.put(Intent.INFORMATION, List.of(
            "horaire", "heure", "ouvert", "fermé", "ferme",
            "prix", "tarif", "numéro", "telephone", "téléphone",
            "adresse", "contact", "email", "site web", "website"
        ));

        // Navigation / itinéraire
        INTENT_KEYWORDS.put(Intent.NAVIGATION, List.of(
            "comment aller", "itinéraire", "itineraire", "chemin", "route",
            "direction", "trajet", "aller à", "aller a", "se rendre",
            "localisation", "où se trouve", "ou se trouve"
        ));
    }

    public Intent detect(String query) {
        if (query == null || query.isBlank()) return Intent.GENERAL;
        String lower = query.toLowerCase();

        // Évaluation dans l'ordre d'insertion (du plus spécifique au plus général)
        for (var entry : INTENT_KEYWORDS.entrySet()) {
            for (String keyword : entry.getValue()) {
                if (lower.contains(keyword)) {
                    return entry.getKey();
                }
            }
        }
        return Intent.GENERAL;
    }
}
