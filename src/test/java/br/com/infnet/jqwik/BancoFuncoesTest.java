package br.com.infnet.jqwik;

import br.com.infnet.ex01.BancoFuncoes;
import net.jqwik.api.*;
import net.jqwik.api.constraints.Negative;
import net.jqwik.api.constraints.Positive;
import org.junit.jupiter.api.Assertions;

public class BancoFuncoesTest {

    @Property
    void depositoNuncaDiminuiSaldo(@ForAll double saldo, @ForAll @Positive double valor) {
        double novoSaldo = BancoFuncoes.depositar(saldo, valor);

        Assertions.assertTrue(novoSaldo >= saldo);
    }

    @Property
    void depositoSomaCorretamente(@ForAll double saldo, @ForAll @Positive double valor) {
        double novoSaldo = BancoFuncoes.depositar(saldo, valor);

        Assertions.assertEquals(saldo + valor, novoSaldo);
    }

    @Property
    void depositoNegativoNaoPermitido(@ForAll @Negative double valorNegativo) {
        Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> BancoFuncoes.depositar(100, valorNegativo)
        );
    }
}