package com.mycompany.adaptersgbd;

public class ParadoxDB {
    public void abrirArquivo() {
        System.out.println("[Paradox] Abrindo arquivo de banco de dados local...");
    }
    public void gravarRegistro(String dados) {
        System.out.println("[Paradox] Gravando registro: " + dados);
    }
    public void fecharArquivo() {
        System.out.println("[Paradox] Fechando arquivo de banco de dados.");
    }
}