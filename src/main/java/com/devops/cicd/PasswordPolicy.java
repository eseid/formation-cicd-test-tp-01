package com.devops.cicd;

public class PasswordPolicy {

    private static final int MIN_LENGTH = 8;

    /**
     * Vérifie si un mot de passe est fort.
     * Un mot de passe fort doit contenir :
     * - au moins 8 caractères
     * - au moins une majuscule
     * - au moins une minuscule
     * - au moins un chiffre
     * - au moins un caractère spécial
     *
     * @param password le mot de passe à vérifier
     * @return true si le mot de passe est fort, false sinon
     */
    public static boolean isStrong(String password) {
        if (password == null || password.length() < MIN_LENGTH) {
            return false;
        }

        boolean hasUppercase = false;
        boolean hasLowercase = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) {
                hasUppercase = true;
            } else if (Character.isLowerCase(c)) {
                hasLowercase = true;
            } else if (Character.isDigit(c)) {
                hasDigit = true;
            } else if (!Character.isLetterOrDigit(c)) {
                hasSpecial = true;
            }
        }

        return hasUppercase && hasLowercase && hasDigit && hasSpecial;
    }
}
