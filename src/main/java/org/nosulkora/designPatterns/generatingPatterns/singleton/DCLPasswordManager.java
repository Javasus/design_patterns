package org.nosulkora.designPatterns.generatingPatterns.singleton;

public class DCLPasswordManager {
    private static DCLPasswordManager dclPasswordManager;
    private static String password = "This is Double-Checked Locking password manager! \n\n";

    public DCLPasswordManager() {
    }

    public static DCLPasswordManager getPasswordManager() {
        if (dclPasswordManager == null) {
            synchronized (DCLPasswordManager.class) {
                if (dclPasswordManager == null) {
                    dclPasswordManager = new DCLPasswordManager();
                }
            }
        }
        return dclPasswordManager;
    }

    public void addPasswordManager(String line) {
        password += line + "\n";
    }

    public void showPassword()  {
        System.out.println(password);
    }
}
