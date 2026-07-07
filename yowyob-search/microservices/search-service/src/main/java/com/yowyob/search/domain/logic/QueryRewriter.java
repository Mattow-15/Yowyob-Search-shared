package com.yowyob.search.domain.logic;

import java.util.List;

public class QueryRewriter {

    private static final List<String> INTENT_NOISE = List.of(
        "informations sur", "fiche du commerce", "voir le profil",
        "je veux acheter", "je cherche à acheter", "je cherche a acheter",
        "trouver un produit", "un peu de",
        "je", "veux", "besoin", "envie", "cherche", "chercher", "trouver",
        "j ai", "j'ai", "un", "une", "des", "du", "le", "la", "les",
        "acheter", "commander", "disponible"
    );

    public String rewrite(String query, IntentDetector.Intent intent) {
        if (query == null || query.isBlank()) return query;

        String rewritten = query.trim();

        rewritten = switch (intent) {
            case PRODUCT_SEARCH -> {
                String cleaned = rewritten.toLowerCase();
                for (String noise : INTENT_NOISE) {
                    cleaned = cleaned.replaceAll("(?i)\\b" + noise + "\\b", " ");
                }
                cleaned = cleaned.trim().replaceAll("\\s+", " ");
                yield cleaned.isEmpty() ? rewritten : cleaned;
            }
            case PROFILE_SEARCH -> {
                String cleaned = rewritten.toLowerCase();
                for (String noise : INTENT_NOISE) {
                    cleaned = cleaned.replaceAll("(?i)\\b" + noise + "\\b", " ");
                }
                cleaned = cleaned.trim().replaceAll("\\s+", " ");
                yield cleaned.isEmpty() ? rewritten : cleaned;
            }
            case RECOMMENDATION -> {
                String cleaned = rewritten.toLowerCase();
                for (String noise : INTENT_NOISE) {
                    cleaned = cleaned.replaceAll("(?i)\\b" + noise + "\\b", " ");
                }
                cleaned = cleaned.trim().replaceAll("\\s+", " ");
                yield cleaned.isEmpty() ? rewritten : cleaned;
            }
            case INFORMATION ->
                rewritten + " contact information";
            case NAVIGATION ->
                rewritten + " localisation adresse";
            default -> rewritten;
        };

        return rewritten.trim();
    }
}
