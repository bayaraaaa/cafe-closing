import java.util.ArrayList;

/**
 * Cafe — iCode-ийн цайны газрын дараалал.
 * Шинээр ирсэн нь араас зогсоно, урд байгаа нь эхэлж үйлчлүүлнэ (queue).
 * Хаагдсаны дараа шинэ хүн орохгүй; дараалалд байгаа хүмүүст үйлчилсээр байна.
 */
public class Cafe {
    private ArrayList<Customer> line;
    private boolean closed;

    /** Хоосон дараалалтай цайны газар. */
    public Cafe() {
        line = new ArrayList<>();
    }

    /**
     * customer дарааллын ард зогсоно; хаалттай бол IllegalStateException.
     * TODO: closed бол throw new IllegalStateException("Цайны газар хаалттай").
     */
    public void join(Customer customer) {
        if (closed) {
            throw new IllegalStateException("Цайны газар хаалттай");
        }
        line.add(customer);
    }

    /**
     * Цайны газрыг хаана (дахин хаавал юу ч болохгүй).
     * TODO: closed-ийг true болго.
     */
    public void close() {
        closed = true;
    }


    /** Хаалттай бол true. */
    public boolean isClosed() {
        return closed;
    }

    /** Дараалалд хэдэн хүн байна. */
    public int getLineLength() {
        return line.size();
    }

    /**
     * Дараалалд байгаа хүмүүс (хуулбар — жагсаалтаа өөрчлөхгүй).
     * TODO: шинэ ArrayList-д line-ийг хуулж буцаа (line-ийг өөрөө биш).
     */
    public ArrayList<Customer> getLine() {
        return new ArrayList<>(line);
    }

    /** Дараалал дахь бүх хүнд үйлчлэх нийт минут. */
    public int totalMinutes() {
        int total = 0;
        for (Customer customer : line) {
            total = total + customer.getServiceMinutes();
        }
        return total;
    }

    /** Урд байгаа хүнийг дарааллаас гаргаж буцаана; хоосон бол null. */
    public Customer serveNext() {
        if (line.isEmpty()) {
            return null;
        }
        return line.remove(0);
    }
}
