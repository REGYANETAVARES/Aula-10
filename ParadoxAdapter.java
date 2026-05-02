package com.mycompany.adaptersgbd;

public class ParadoxAdapter implements ISGBDAdapter {
    private ParadoxDB paradox;

    public ParadoxAdapter() {
        this.paradox = new ParadoxDB();
    }

    @Override
    public void conectar() {
        paradox.abrirArquivo();
    }

    @Override
    public void executarOperacao(String operacao) {
        paradox.gravarRegistro(operacao);
    }

    @Override
    public void desconectar() {
        paradox.fecharArquivo();
    }
}