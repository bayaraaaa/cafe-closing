import static org.junit.jupiter.api.Assertions.*;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;

/**
 * Файлын тест: бичээд буцааж уншина; байхгүй файл IOException шиднэ;
 * гэмтсэн мөр IllegalArgumentException шиднэ.
 * Тест бүр өөрийн түр folder дотор ажиллана — нэг тестийн файл нөгөөд нь саад болохгүй.
 */
public class SalesFileTest {

    @Test
    public void savesThreeRowsThenReadsThemBack() throws IOException {
        Path file = Files.createTempDirectory("w11").resolve("sales.csv");
        Cafe cafe = new Cafe();
        cafe.join(new TeaCustomer("Сараа"));
        cafe.join(new CoffeeCustomer("Бат"));
        cafe.join(new LunchCustomer("Болд"));
        SalesFile.save(cafe, file.toString());
        assertEquals(3, SalesFile.count(file.toString()));
        assertEquals("TeaCustomer,Сараа,1", Files.readAllLines(file).get(0));
    }

    @Test
    public void missingFileThrowsIOException() {
        assertThrows(IOException.class, () -> SalesFile.count("байхгүй.csv"));
    }

    @Test
    public void brokenRowIsRejected() throws IOException {
        Path file = Files.createTempDirectory("w11").resolve("broken.csv");
        Files.write(file, "Сараа,цай\n".getBytes(StandardCharsets.UTF_8));
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> SalesFile.count(file.toString()));
        assertEquals("Мөр 1: гэмтсэн", e.getMessage());
    }
}
