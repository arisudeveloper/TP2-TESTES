package br.com.infnet.junit;

import br.com.infnet.ex04.Customer;
import br.com.infnet.ex04.CustomerService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class CustomerServiceTest {

    CustomerService service = new CustomerService();

    @Test
    void testeCadastroIdadeMinimaInvalida() {
        Customer c = new Customer(1, "Alice", "alice@gmail.com", 17, true);
        Assertions.assertFalse(service.registerCustomer(c));
    }

    @Test
    void testeCadastroIdadeMinimaValida() {
        Customer c = new Customer(1, "Alexia", "alexia@gmail.com", 18, true);
        Assertions.assertTrue(service.registerCustomer(c));
    }

    @Test
    void testeCadastroIdadeMaximaValida() {
        Customer c = new Customer(1, "Aline", "aline@gmail.com", 99, true);
        Assertions.assertTrue(service.registerCustomer(c));
    }

    @Test
    void testeCadastroIdadeMaximaInvalida() {
        Customer c = new Customer(1, "Henrique", "henrique@gmail.com", 100, true);
        Assertions.assertFalse(service.registerCustomer(c));
    }


    @Test
    void testeEmailValido() {
        Customer c = new Customer(1, "Alice", "alice@gmail.com", 23, true);
        Assertions.assertTrue(service.registerCustomer(c));
    }

    @Test
    void testeEmailSemArroba() {
        Customer c = new Customer(1, "Alice", "alicegmail.com", 23, true);
        Assertions.assertFalse(service.registerCustomer(c));
    }

    @Test
    void testeEmailSemDominio() {
        Customer c = new Customer(1, "Alice", "alice@", 23, true);
        Assertions.assertFalse(service.registerCustomer(c));
    }

    @Test
    void testeAtualizarClienteAtivo() {
        Customer c = new Customer(1, "Alice", "alice@gmail.com", 23, true);
        boolean r = service.updateCustomer(c, "Alexia", "alexia@gmail.com", 32);

        Assertions.assertTrue(r);
        Assertions.assertEquals("Alexia", c.getName());
        Assertions.assertEquals("alexia@gmail.com", c.getEmail());
        Assertions.assertEquals(32, c.getAge());
    }

    @Test
    void testeAtualizarClienteInativo() {
        Customer c = new Customer(1, "Alice", "alice@gmail.com", 23, false);
        boolean r = service.updateCustomer(c, "Alexia", "alexia@gmail.com", 32);

        Assertions.assertFalse(r);
    }

    @Test
    void testeExcluirClienteAtivo() {
        Customer c = new Customer(1, "Alice", "alice@gmail.com", 23, true);
        Assertions.assertTrue(service.deleteCustomer(c));
    }

    @Test
    void testeExcluirClienteInativo() {
        Customer c = new Customer(1, "Alice", "alice@gmail.com", 23, false);
        Assertions.assertFalse(service.deleteCustomer(c));
    }

    @Test
    void testeCadastroCompletoValido() {
        Customer c = new Customer(2, "Aline", "aline@gmail.com", 29, true);
        Assertions.assertTrue(service.registerCustomer(c));
    }
}
