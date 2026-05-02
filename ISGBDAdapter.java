package com.mycompany.adaptersgbd;

public interface ISGBDAdapter {
    void conectar();
    void executarOperacao(String operacao);
    void desconectar();
}