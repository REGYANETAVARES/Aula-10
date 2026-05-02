package com.mycompany.adaptersgbd;

public class AdapterSGBD {
    public static void main(String[] args) {

        System.out.println("==============================");
        System.out.println("  SISTEMA DE BANCO DE DADOS  ");
        System.out.println("==============================\n");

        PerfilUsuario[] perfis = {
            PerfilUsuario.GRATUITO,
            PerfilUsuario.BASICO,
            PerfilUsuario.ULTIMATE
        };

        for (PerfilUsuario perfil : perfis) {
            System.out.println("------ Usuário: " + perfil + " ------");
            ISGBDAdapter sgbd = SGBDFactory.getAdapter(perfil);
            sgbd.conectar();
            sgbd.executarOperacao("INSERT INTO dados VALUES ('teste')");
            sgbd.desconectar();
            System.out.println();
        }
    }
}