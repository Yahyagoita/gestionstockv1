package com.gestionStocks.gestionStock.utils;

public final class ResponseMessages {

    private ResponseMessages() {
        // Empêche l'instanciation de cette classe
    }

    // Messages de création
    public static final String CREATED =
            "%s créé(e) avec succès";

    // Messages de modification
    public static final String UPDATED =
            "%s modifié(e) avec succès";

    // Messages de recherche
    public static final String FOUND =
            "%s trouvé(e) avec succès";

    // Messages de suppression
    public static final String DELETED =
            "%s supprimé(e) avec succès";
}