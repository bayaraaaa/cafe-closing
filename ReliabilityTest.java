import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 * Буруу утгыг хүлээж авахгүй байх тест.
 * assertThrows(төрөл, () -> код): код тэр төрлийн exception шидэх ёстой.
 */
public class ReliabilityTest {

    @Test
    public void emptyNameIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Customer(""));
    }

    @Test
    public void nullNameIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Customer(null));
    }

    @Test
    public void subclassNameIsCheckedToo() {
        assertThrows(IllegalArgumentException.class, () -> new LunchCustomer(""));
    }

    @Test
    public void messageExplainsTheRule() {
        IllegalArgumentException e =
                assertThrows(IllegalArgumentException.class, () -> new Customer(""));
        assertEquals("Нэр хоосон байж болохгүй", e.getMessage());
    }

    @Test
    public void tryCreateReportsTheError() {
        assertEquals("Алдаа: Магадлал 0–100 байна: 150", Simulation.tryCreate(150));
    }

    @Test
    public void tryCreateAcceptsAGoodChance() {
        assertEquals("OK", Simulation.tryCreate(30));
    }

    @Test
    public void chanceAbove100IsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Simulation(1, 101));
    }

    @Test
    public void negativeChanceIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Simulation(1, -1));
    }

    @Test
    public void zeroAndHundredAreFine() {
        assertEquals(0, new Simulation(1, 0).getMinute());
        assertEquals(0, new Simulation(1, 100).getMinute());
    }

    @Test
    public void negativeRunIsRejected() {
        Simulation sim = new Simulation(1, 30);
        assertThrows(IllegalArgumentException.class, () -> sim.run(-5));
        assertEquals(0, sim.getMinute());
    }
}
