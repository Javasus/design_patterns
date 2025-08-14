package org.nosulkora.designPatterns.generatingPatterns.singleton;

public class PasswordManager {
    private static PasswordManager passwordManager;
    private static String password = "This is password manager! \n\n";

    public static synchronized PasswordManager getPasswordManager() {
        if (passwordManager == null) {
            passwordManager = new PasswordManager();
        }
        return passwordManager;
    }

    public PasswordManager() {
    }

    public void addPasswordManager(String line) {
        password += line + "\n";
    }

    public void showPassword()  {
        System.out.println(password);
    }
}
