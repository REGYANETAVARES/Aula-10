package com.mycompany.adaptersgbd;

public class FirebirdDB {
    public void iniciarConexao() {
        System.out.println("[Firebird] Iniciando conexão multi-usuário...");
    }
    public void executarSQL(String sql) {
        System.out.println("[Firebird] Executando SQL: " + sql);
    }
    public void encerrarConexao() {
        System.out.println("[Firebird] Encerrando conexão.");
    }
}