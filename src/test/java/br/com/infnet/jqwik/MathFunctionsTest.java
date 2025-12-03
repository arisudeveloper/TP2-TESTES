package br.com.infnet.jqwik;

import br.com.infnet.ex02.MathFunctions;
import net.jqwik.api.*;
import net.jqwik.api.constraints.IntRange;
import net.jqwik.api.Assume;
import org.junit.jupiter.api.Assertions;

public class MathFunctionsTest {
// ex02
    @Property
    void testeDobroMaior(@ForAll @IntRange(min = 0, max = 1_000_000) int n) {
    int r = MathFunctions.multiplyByTwo(n);
    Assertions.assertTrue(r >= n);
    }

    @Property
    void testeParContinuaPar(@ForAll @IntRange(min = -1000, max = 1000) int n) {
        Assume.that(n % 2 == 0);
        int r = MathFunctions.multiplyByTwo(n);
        Assertions.assertEquals(0, r % 2);
    }
}