package org.nosulkora.designPatterns.generatingPatterns.singleton;

public class programmRun {
    public static void main(String[] args) {
       PasswordManager.getPasswordManager().addPasswordManager("Roman password: ");
       PasswordManager.getPasswordManager().addPasswordManager("Eugen password: ");
       PasswordManager.getPasswordManager().addPasswordManager("Ivan password: ");

       PasswordManager.getPasswordManager().showPassword();
    }
}
