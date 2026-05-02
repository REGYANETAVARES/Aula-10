package com.mycompany.adaptersgbd;

public class FirebirdAdapter implements ISGBDAdapter {
    private FirebirdDB firebird;

    public FirebirdAdapter() {
        this.firebird = new FirebirdDB();
    }

    @Override
    public void conectar() {
        firebird.iniciarConexao();
    }

    @Override
    public void executarOperacao(String operacao) {
        firebird.executarSQL(operacao);
    }

    @Override
    public void desconectar() {
        firebird.encerrarConexao();
    }
}