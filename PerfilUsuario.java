package com.mycompany.adaptersgbd;

public enum PerfilUsuario {
    GRATUITO,   // Paradox  - single user, transação única
    BASICO,     // Firebird - multi user, transação única
    ULTIMATE    // MySQL    - multi user, múltiplas transações
}