import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CompteBancariTest {

    @Test
    public void testCrearCompteBancariValid() {
        CompteBancari cb = new CompteBancari("Pepe", "ES123456789", 1000);
        assertEquals("Pepe", cb.getTitular());
        assertEquals("ES123456789", cb.getIban());
        assertEquals(1000, cb.getSaldo());
    }

    @Test
    public void testIngressarValid() {
        CompteBancari cb = new CompteBancari("Pepe", "ES123456789", 1000);
        cb.ingressar(500);
        assertEquals(1500, cb.getSaldo());
    }

    @Test
    public void testRetirarValid() {
        CompteBancari cb = new CompteBancari("Pepe", "ES123456789", 1000);
        cb.retirar(500);
        assertEquals(500, cb.getSaldo());
    }

    @Test
    public void testIngressarInvalid() {
        CompteBancari cb = new CompteBancari("Pepe", "ES123456789", 1000);
        assertThrows(IllegalArgumentException.class, () -> cb.ingressar(-100));
    }

    @Test
    public void testRetirarInvalidAmount() {
        CompteBancari cb = new CompteBancari("Pepe", "ES123456789", 1000);
        assertThrows(IllegalArgumentException.class, () -> cb.retirar(-100));
    }

    @Test
    public void testRetirarInsufficientFunds() {
        CompteBancari cb = new CompteBancari("Pepe", "ES123456789", 1000);
        assertThrows(IllegalArgumentException.class, () -> cb.retirar(2000));
    }
}
