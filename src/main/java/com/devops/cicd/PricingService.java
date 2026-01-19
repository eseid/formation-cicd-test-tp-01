package com.devops.cicd;

public final class PricingService {

    private static final double VIP_DISCOUNT_RATE = 0.10;
    private static final double SHIPPING_COST = 4.99;

    private final PricingConfig config;

    public PricingService(PricingConfig config) {
        this.config = config;
    }

    /**
     * Applique la TVA sur un montant HT.
     * @param amountExclVat montant hors taxe
     * @return montant TTC
     */
    public double applyVat(double amountExclVat) {
        double vatMultiplier = 1 + (config.getVatRate() / 100.0);
        return amountExclVat * vatMultiplier;
    }

    /**
     * Applique la remise VIP (10%) si le client est VIP.
     * @param amount montant avant remise
     * @param vip true si client VIP
     * @return montant après remise
     */
    public double applyVipDiscount(double amount, boolean vip) {
        if (vip) {
            return amount * (1 - VIP_DISCOUNT_RATE);
        }
        return amount;
    }

    /**
     * Calcule les frais de livraison.
     * Gratuit si le montant >= seuil, sinon 4.99€.
     * @param amount montant de la commande
     * @return frais de livraison
     */
    public double shippingCost(double amount) {
        if (amount >= config.getFreeShippingThreshold()) {
            return 0.0;
        }
        return SHIPPING_COST;
    }

    /**
     * Calcule le total final :
     * - TVA appliquée d'abord : HT -> TTC
     * - remise VIP appliquée sur TTC
     * - frais de livraison ajoutés ensuite (calculés sur TTC après remise)
     * @param amountExclVat montant hors taxe
     * @param vip true si client VIP
     * @return total final
     */
    public double finalTotal(double amountExclVat, boolean vip) {
        double ttc = applyVat(amountExclVat);
        double afterDiscount = applyVipDiscount(ttc, vip);
        double shipping = shippingCost(afterDiscount);
        return afterDiscount + shipping;
    }
}
