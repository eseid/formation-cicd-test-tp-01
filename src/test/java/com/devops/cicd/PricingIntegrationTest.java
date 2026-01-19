package com.devops.cicd;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PricingIntegrationTest {

    @Test
    @DisplayName("Flux complet de pricing avec fichier de configuration réel")
    void fullPricingFlow_withRealConfigFile() {
        // Chargement de la configuration réelle depuis app.properties
        PricingConfigLoader loader = new PricingConfigLoader();
        PricingConfig config = loader.load();

        // Vérification que la configuration est correctement chargée
        assertEquals(20.0, config.getVatRate(), 0.01);
        assertEquals(50.0, config.getFreeShippingThreshold(), 0.01);

        // Création du service avec la configuration réelle
        PricingService service = new PricingService(config);

        // Scénario : client VIP, montant HT = 100€
        // Attendu :
        // - 100€ HT -> 120€ TTC (TVA 20%)
        // - 120€ -> 108€ (remise VIP 10%)
        // - Livraison gratuite (108€ >= 50€)
        // - Total = 108€
        double total = service.finalTotal(100.0, true);
        assertEquals(108.0, total, 0.01);
    }

    @Test
    @DisplayName("Flux complet pour client non VIP avec petit montant")
    void fullPricingFlow_nonVipSmallAmount() {
        PricingConfigLoader loader = new PricingConfigLoader();
        PricingConfig config = loader.load();
        PricingService service = new PricingService(config);

        // Scénario : client non VIP, montant HT = 20€
        // Attendu :
        // - 20€ HT -> 24€ TTC (TVA 20%)
        // - Pas de remise VIP
        // - Frais de livraison 4.99€ (24€ < 50€)
        // - Total = 24 + 4.99 = 28.99€
        double total = service.finalTotal(20.0, false);
        assertEquals(28.99, total, 0.01);
    }

    @Test
    @DisplayName("Vérification du chargement complet de la configuration")
    void configLoader_shouldLoadAllProperties() {
        PricingConfigLoader loader = new PricingConfigLoader();
        PricingConfig config = loader.load();

        assertNotNull(config);
        assertTrue(config.getVatRate() > 0, "Le taux de TVA doit être positif");
        assertTrue(config.getFreeShippingThreshold() > 0, "Le seuil de livraison gratuite doit être positif");
    }
}
