package com.devops.cicd;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PricingServiceTest {

    private final PricingConfig fakeConfig = new PricingConfig(20.0, 50.0);
    private final PricingService service = new PricingService(fakeConfig);

    @Nested
    @DisplayName("Tests TVA")
    class VatTests {

        @Test
        @DisplayName("Applique 20% de TVA sur un montant HT")
        void applyVat_shouldAddTwentyPercent() {
            double result = service.applyVat(100.0);
            assertEquals(120.0, result, 0.01);
        }

        @Test
        @DisplayName("TVA sur montant zéro retourne zéro")
        void applyVat_onZeroAmount_shouldReturnZero() {
            double result = service.applyVat(0.0);
            assertEquals(0.0, result, 0.01);
        }
    }

    @Nested
    @DisplayName("Tests remise VIP")
    class VipDiscountTests {

        @Test
        @DisplayName("Client VIP obtient 10% de remise")
        void applyVipDiscount_whenVip_shouldApplyTenPercentDiscount() {
            double result = service.applyVipDiscount(100.0, true);
            assertEquals(90.0, result, 0.01);
        }

        @Test
        @DisplayName("Client non VIP n'obtient pas de remise")
        void applyVipDiscount_whenNotVip_shouldNotApplyDiscount() {
            double result = service.applyVipDiscount(100.0, false);
            assertEquals(100.0, result, 0.01);
        }
    }

    @Nested
    @DisplayName("Tests frais de livraison")
    class ShippingCostTests {

        @Test
        @DisplayName("Livraison gratuite si montant >= 50€")
        void shippingCost_whenAmountAboveThreshold_shouldBeFree() {
            double result = service.shippingCost(50.0);
            assertEquals(0.0, result, 0.01);
        }

        @Test
        @DisplayName("Livraison gratuite si montant > 50€")
        void shippingCost_whenAmountWellAboveThreshold_shouldBeFree() {
            double result = service.shippingCost(100.0);
            assertEquals(0.0, result, 0.01);
        }

        @Test
        @DisplayName("Frais de livraison 4.99€ si montant < 50€")
        void shippingCost_whenAmountBelowThreshold_shouldCost499() {
            double result = service.shippingCost(49.99);
            assertEquals(4.99, result, 0.01);
        }
    }

    @Nested
    @DisplayName("Tests total final")
    class FinalTotalTests {

        @Test
        @DisplayName("Total final pour client VIP avec livraison gratuite")
        void finalTotal_vipCustomer_freeShipping() {
            // 100€ HT -> 120€ TTC -> 108€ après remise VIP 10%
            // 108€ >= 50€ donc livraison gratuite
            // Total = 108€
            double result = service.finalTotal(100.0, true);
            assertEquals(108.0, result, 0.01);
        }

        @Test
        @DisplayName("Total final pour client non VIP avec livraison gratuite")
        void finalTotal_nonVipCustomer_freeShipping() {
            // 100€ HT -> 120€ TTC
            // 120€ >= 50€ donc livraison gratuite
            // Total = 120€
            double result = service.finalTotal(100.0, false);
            assertEquals(120.0, result, 0.01);
        }

        @Test
        @DisplayName("Total final pour client VIP avec frais de livraison")
        void finalTotal_vipCustomer_withShipping() {
            // 30€ HT -> 36€ TTC -> 32.40€ après remise VIP 10%
            // 32.40€ < 50€ donc livraison = 4.99€
            // Total = 32.40 + 4.99 = 37.39€
            double result = service.finalTotal(30.0, true);
            assertEquals(37.39, result, 0.01);
        }

        @Test
        @DisplayName("Total final pour client non VIP avec frais de livraison")
        void finalTotal_nonVipCustomer_withShipping() {
            // 30€ HT -> 36€ TTC
            // 36€ < 50€ donc livraison = 4.99€
            // Total = 36 + 4.99 = 40.99€
            double result = service.finalTotal(30.0, false);
            assertEquals(40.99, result, 0.01);
        }
    }
}
