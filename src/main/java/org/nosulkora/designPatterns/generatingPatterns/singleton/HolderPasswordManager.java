package org.nosulkora.designPatterns.generatingPatterns.singleton;

public class HolderPasswordManager {
    private static String password = "This is Holder password manager! \n\n";

    public HolderPasswordManager() {
    }

    private static class PasswordManagerHolder{
        private final static  HolderPasswordManager holderPasswordManager = new HolderPasswordManager();
    }

    public static HolderPasswordManager getHolderPasswordManager() {
        return PasswordManagerHolder.holderPasswordManager;
    }

    public void addPasswordManager(String line) {
        password += line + "\n";
    }

    public void showPassword()  {
        System.out.println(password);
    }
}
