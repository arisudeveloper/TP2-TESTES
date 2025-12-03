package br.com.infnet.junit;

import br.com.infnet.ex03.OrderService;
import br.com.infnet.ex03.PaymentProcessor;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class OrderServiceTest {
//ex03
    @Test
    void testePagamentoAprovado() {
        PaymentProcessor proc = Mockito.mock(PaymentProcessor.class);

        Mockito.when(proc.processPayment(100.0)).thenReturn(true);

        OrderService service = new OrderService(proc);

        boolean r = service.processOrder(100.0);

        Assertions.assertTrue(r);

        Mockito.verify(proc).processPayment(100.0);
    }

    @Test
    void testePagamentoRecusado() {
        PaymentProcessor proc = Mockito.mock(PaymentProcessor.class);

        Mockito.when(proc.processPayment(50.0)).thenReturn(false);

        OrderService service = new OrderService(proc);

        boolean r = service.processOrder(50.0);

        Assertions.assertFalse(r);

        Mockito.verify(proc).processPayment(50.0);
    }
}