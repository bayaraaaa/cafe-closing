import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * SalesFile — өдрийн борлуулалтыг CSV файлд хадгалаад буцааж уншина.
 *
 * Файлыг try-with-resources-оор нээ: хэвийн дуусах, return, throw — аль ч тохиолдолд
 * close() автоматаар дуудагдана. IOException нь checked exception тул method-ийн
 * толгойд throws IOException гэж зарласан (эсвэл дуудагч нь өөрөө барьж болно).
 *
 * Файл нь database биш: дүрэм (constraint), transaction, зэрэг бичилт, index байхгүй.
 */
public class SalesFile {

    /**
     * cafe-ийн дараалалд байгаа хүмүүсийг "төрөл,нэр,минут" мөр болгон fileName-д бичнэ.
     * TODO: try (BufferedWriter writer = Files.newBufferedWriter(Paths.get(fileName), StandardCharsets.UTF_8))
     * дотор cafe.getLine()-ийг тойрч, мөр бүрийг writer.write(...) + writer.newLine()-оор бич.
     */
    public static void save(Cafe cafe, String fileName) throws IOException {
        // TODO: энд бич. Файлыг өөрөө хаах шаардлагагүй — try-ийн хаалт хаана.
        Path path = Paths.get(fileName);
        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
            for (Customer customer : cafe.getLine()) {
                writer.write(customer.getClass().getSimpleName() + ","
                        + customer.getName() + "," + customer.getServiceMinutes());
                writer.newLine();
            }
        }
    }

    /**
     * Файлын мөрүүдийн тоог буцаана; байхгүй файл бол IOException өөрөө гарна.
     * TODO: try (BufferedReader reader = Files.newBufferedReader(...)) дотор мөр бүрийг уншиж тоол.
     * Талбар нь 3 биш мөр гарвал: throw new IllegalArgumentException("Мөр " + lineNo + ": гэмтсэн");
     */
    public static int count(String fileName) throws IOException {
        int lineNo = 0;
        try (BufferedReader reader = Files.newBufferedReader(Paths.get(fileName), StandardCharsets.UTF_8)) {
            String line = reader.readLine();
            while (line != null) {
                lineNo = lineNo + 1;
                if (line.split(",").length != 3) {
                    throw new IllegalArgumentException("Мөр " + lineNo + ": гэмтсэн");
                }
                line = reader.readLine();
            }
        }
        return lineNo;
    }
}
