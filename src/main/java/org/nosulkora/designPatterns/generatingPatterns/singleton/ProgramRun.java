package org.nosulkora.designPatterns.generatingPatterns.singleton;

public class ProgramRun {
    public static void main(String[] args) {
//        synchronized Singleton
       PasswordManager.getPasswordManager().addPasswordManager("Roman synchronized password!");
       PasswordManager.getPasswordManager().addPasswordManager("Eugen synchronized password!");
       PasswordManager.getPasswordManager().addPasswordManager("Ivan synchronized password!");
       PasswordManager.getPasswordManager().showPassword();

//        eager singleton
        EagerPasswordManager.getEagerPasswordManager().addPasswordManager("Anton eager password!");
        EagerPasswordManager.getEagerPasswordManager().addPasswordManager("Maxim eager password!");
        EagerPasswordManager.getEagerPasswordManager().addPasswordManager("Oleg eager password!");
        EagerPasswordManager.getEagerPasswordManager().showPassword();

//        Double-Checked Locking singleton
        DCLPasswordManager.getPasswordManager().addPasswordManager("Irina DCL password!");
        DCLPasswordManager.getPasswordManager().addPasswordManager("Anna DCL password!");
        DCLPasswordManager.getPasswordManager().addPasswordManager("Alina DCL password!");
        DCLPasswordManager.getPasswordManager().showPassword();

//        Holder singleton
        HolderPasswordManager.getHolderPasswordManager().addPasswordManager("Kiril holder password!");
        HolderPasswordManager.getHolderPasswordManager().addPasswordManager("Marat holder password!");
        HolderPasswordManager.getHolderPasswordManager().addPasswordManager("Ruslan holder password!");
        HolderPasswordManager.getHolderPasswordManager().showPassword();

//        ENUM singleton
        EnumPasswordManager.ENUM_PASSWORD_MANAGER.addPasswordManager("Nikolay enum password!");
        EnumPasswordManager.ENUM_PASSWORD_MANAGER.addPasswordManager("Aleksandr enum password!");
        EnumPasswordManager.ENUM_PASSWORD_MANAGER.addPasswordManager("Petr enum password!");
        EnumPasswordManager.ENUM_PASSWORD_MANAGER.showPassword();
    }

}
