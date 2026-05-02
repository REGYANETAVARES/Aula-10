package com.mycompany.adaptersgbd;

public class MySQLDB {
    
    public void conectarServidor() {
        System.out.println("[MySQL] Conectando ao servidor multi-usuário...");
    }
    
    public void executarQuery(String query) {
        System.out.println("[MySQL] Executando query: " + query);
    }
    
    public void commit() {
        System.out.println("[MySQL] Commit da transação realizado.");
    }
    
    public void disconnect() {
        System.out.println("[MySQL] Desconectando do servidor.");
    }
}