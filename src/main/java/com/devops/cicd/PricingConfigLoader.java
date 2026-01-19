package com.devops.cicd;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class PricingConfigLoader {

    private static final String CONFIG_FILE = "app.properties";

    public PricingConfig load() {
        Properties props = new Properties();

        try (InputStream input = getClass().getClassLoader().getResourceAsStream(CONFIG_FILE)) {
            if (input == null) {
                throw new IllegalStateException("Fichier de configuration introuvable : " + CONFIG_FILE);
            }
            props.load(input);
        } catch (IOException e) {
            throw new IllegalStateException("Erreur lors du chargement de la configuration", e);
        }

        double vatRate = Double.parseDouble(required(props, "vatRate"));
        double freeShippingThreshold = Double.parseDouble(required(props, "freeShippingThreshold"));

        return new PricingConfig(vatRate, freeShippingThreshold);
    }

    private String required(Properties props, String key) {
        String value = props.getProperty(key);
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalStateException("Propriété requise manquante : " + key);
        }
        return value.trim();
    }
}
