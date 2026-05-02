package com.mycompany.adaptersgbd;

public class SGBDFactory {
    public static ISGBDAdapter getAdapter(PerfilUsuario perfil) {
        switch (perfil) {
            case GRATUITO:
                System.out.println("Perfil GRATUITO → Paradox (single user)");
                return new ParadoxAdapter();
            case BASICO:
                System.out.println("Perfil BÁSICO → Firebird (multi user)");
                return new FirebirdAdapter();
            case ULTIMATE:
                System.out.println("Perfil ULTIMATE → MySQL (multi user + multi transação)");
                return new MySQLAdapter();
            default:
                throw new IllegalArgumentException("Perfil inválido!");
        }
    }
}