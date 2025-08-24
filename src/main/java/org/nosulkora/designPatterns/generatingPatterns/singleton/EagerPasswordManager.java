package org.nosulkora.designPatterns.generatingPatterns.singleton;

public class EagerPasswordManager {
    private static final EagerPasswordManager eagerPasswordManager = new EagerPasswordManager();
    private static String password = "This is eager password manager! \n\n";

    public EagerPasswordManager() {
    }

    public static EagerPasswordManager getEagerPasswordManager() {
        return eagerPasswordManager;
    }

    public void addPasswordManager(String line) {
        password += line + "\n";
    }

    public void showPassword()  {
        System.out.println(password);
    }
}
