import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Хаах цагийн тест: хаалттай газарт хүн орохгүй, байгаа хүмүүст үйлчилнэ.
 */
public class ClosingTest {
    private Cafe cafe;

    @BeforeEach
    public void setUp() {
        cafe = new Cafe();
    }

    @Test
    public void newCafeIsOpen() {
        assertFalse(cafe.isClosed());
    }

    @Test
    public void closeClosesIt() {
        cafe.close();
        assertTrue(cafe.isClosed());
    }

    @Test
    public void joinAfterCloseThrows() {
        cafe.close();
        assertThrows(IllegalStateException.class, () -> cafe.join(new TeaCustomer("Сараа")));
    }

    @Test
    public void closedMessage() {
        cafe.close();
        IllegalStateException e = assertThrows(IllegalStateException.class,
                () -> cafe.join(new TeaCustomer("Сараа")));
        assertEquals("Цайны газар хаалттай", e.getMessage());
    }

    @Test
    public void peopleInLineAreStillServed() {
        cafe.join(new TeaCustomer("Сараа"));
        cafe.join(new CoffeeCustomer("Бат"));
        cafe.close();
        assertEquals("Сараа", cafe.serveNext().getName());
        assertEquals("Бат", cafe.serveNext().getName());
    }

    @Test
    public void noArrivalsAfterClose() {
        Simulation busy = new Simulation(42, 100);
        busy.run(3);
        busy.getCafe().close();
        busy.run(5);
        assertEquals(3, busy.getArrived());
    }

    @Test
    public void finishServesEveryone() {
        Simulation quiet = new Simulation(42, 0);
        quiet.getCafe().join(new TeaCustomer("Сараа"));
        quiet.getCafe().join(new CoffeeCustomer("Бат"));
        assertEquals(4, quiet.closeAndFinish());
        assertEquals(2, quiet.getServed());
        assertTrue(quiet.getCafe().isClosed());
    }
    
    @Test
    public void closeTwiceIsFine() {
        Cafe cafe = new Cafe();
        cafe.close();
        cafe.close();
        assertTrue(cafe.isClosed());
    }
    
    @Test
    public void finishOnAnEmptyCafeTakesNoTime() {
        Simulation sim = new Simulation(42, 0);
        assertEquals(0, sim.closeAndFinish());
    }
    
    @Test
    public void refusedCustomerIsNotAdded() {
        Cafe cafe = new Cafe();
        cafe.join(new TeaCustomer("Сараа"));
        cafe.close();
    
        assertThrows(IllegalStateException.class, () -> {
            cafe.join(new CoffeeCustomer("Бат"));
        });
        assertEquals(1, cafe.getLineLength());
    }
}
