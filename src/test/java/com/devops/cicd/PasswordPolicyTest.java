package com.devops.cicd;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PasswordPolicyTest {

    @Nested
    @DisplayName("Tests de mots de passe forts valides")
    class ValidStrongPasswords {

        @Test
        @DisplayName("Mot de passe avec tous les critères est fort")
        void isStrong_withAllCriteria_shouldReturnTrue() {
            assertTrue(PasswordPolicy.isStrong("Abcdef1!"));
        }

        @Test
        @DisplayName("Mot de passe long avec tous les critères est fort")
        void isStrong_longPasswordWithAllCriteria_shouldReturnTrue() {
            assertTrue(PasswordPolicy.isStrong("MySecureP@ssw0rd123"));
        }

        @Test
        @DisplayName("Mot de passe avec différents caractères spéciaux")
        void isStrong_withVariousSpecialChars_shouldReturnTrue() {
            assertTrue(PasswordPolicy.isStrong("Test123#"));
            assertTrue(PasswordPolicy.isStrong("Test123$"));
            assertTrue(PasswordPolicy.isStrong("Test123@"));
            assertTrue(PasswordPolicy.isStrong("Test123%"));
        }
    }

    @Nested
    @DisplayName("Tests de mots de passe invalides - longueur")
    class InvalidLength {

        @Test
        @DisplayName("Mot de passe null n'est pas fort")
        void isStrong_withNull_shouldReturnFalse() {
            assertFalse(PasswordPolicy.isStrong(null));
        }

        @Test
        @DisplayName("Mot de passe vide n'est pas fort")
        void isStrong_withEmptyString_shouldReturnFalse() {
            assertFalse(PasswordPolicy.isStrong(""));
        }

        @Test
        @DisplayName("Mot de passe de moins de 8 caractères n'est pas fort")
        void isStrong_withLessThan8Chars_shouldReturnFalse() {
            assertFalse(PasswordPolicy.isStrong("Ab1!xyz"));
        }

        @Test
        @DisplayName("Mot de passe de exactement 7 caractères n'est pas fort")
        void isStrong_withExactly7Chars_shouldReturnFalse() {
            assertFalse(PasswordPolicy.isStrong("Abcd1!x"));
        }
    }

    @Nested
    @DisplayName("Tests de mots de passe invalides - critères manquants")
    class MissingCriteria {

        @Test
        @DisplayName("Mot de passe sans majuscule n'est pas fort")
        void isStrong_withoutUppercase_shouldReturnFalse() {
            assertFalse(PasswordPolicy.isStrong("abcdef1!"));
        }

        @Test
        @DisplayName("Mot de passe sans minuscule n'est pas fort")
        void isStrong_withoutLowercase_shouldReturnFalse() {
            assertFalse(PasswordPolicy.isStrong("ABCDEF1!"));
        }

        @Test
        @DisplayName("Mot de passe sans chiffre n'est pas fort")
        void isStrong_withoutDigit_shouldReturnFalse() {
            assertFalse(PasswordPolicy.isStrong("Abcdefg!"));
        }

        @Test
        @DisplayName("Mot de passe sans caractère spécial n'est pas fort")
        void isStrong_withoutSpecialChar_shouldReturnFalse() {
            assertFalse(PasswordPolicy.isStrong("Abcdefg1"));
        }

        @Test
        @DisplayName("Mot de passe avec uniquement des lettres n'est pas fort")
        void isStrong_onlyLetters_shouldReturnFalse() {
            assertFalse(PasswordPolicy.isStrong("Abcdefgh"));
        }

        @Test
        @DisplayName("Mot de passe avec uniquement des chiffres n'est pas fort")
        void isStrong_onlyDigits_shouldReturnFalse() {
            assertFalse(PasswordPolicy.isStrong("12345678"));
        }
    }

    @Nested
    @DisplayName("Tests aux limites")
    class BoundaryTests {

        @Test
        @DisplayName("Mot de passe de exactement 8 caractères avec tous les critères est fort")
        void isStrong_withExactly8CharsAndAllCriteria_shouldReturnTrue() {
            assertTrue(PasswordPolicy.isStrong("Abcdef1!"));
        }

        @Test
        @DisplayName("Mot de passe très long avec tous les critères est fort")
        void isStrong_veryLongPassword_shouldReturnTrue() {
            assertTrue(PasswordPolicy.isStrong("ThisIsAVeryLongP@ssw0rdThatShouldStillBeValid123!"));
        }
    }
}
