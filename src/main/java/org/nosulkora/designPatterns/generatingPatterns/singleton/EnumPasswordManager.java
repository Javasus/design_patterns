package org.nosulkora.designPatterns.generatingPatterns.singleton;

public enum EnumPasswordManager {
    ENUM_PASSWORD_MANAGER;

    private static String password = "This is eager password manager! \n\n";

    public void addPasswordManager(String line) {
        password += line + "\n";
    }

    public void showPassword()  {
        System.out.println(password);
    }
}
