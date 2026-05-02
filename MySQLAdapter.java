package com.mycompany.adaptersgbd;

public class MySQLAdapter implements ISGBDAdapter {
    private MySQLDB mysql;

    public MySQLAdapter() {
        this.mysql = new MySQLDB();
    }

    @Override
    public void conectar() {
        mysql.conectarServidor();
    }

    @Override
    public void executarOperacao(String operacao) {
        mysql.executarQuery(operacao);
        mysql.commit();
    }

    @Override
    public void desconectar() {
        mysql.disconnect();
    }
}