import java.util.Random;

/**
 * Simulation — цайны газрыг минут минутаар алхуулна.
 * Минут бүр: arrivalChance хувийн магадлалтай шинэ хүн ирнэ, лангуу нэг минут ажиллана.
 */
public class Simulation {
    private Cafe cafe;
    private Random random;
    private int arrivalChance;
    private int minute;
    private int arrived;
    private int served;
    private int longestLine;
    private Customer current;
    private int minutesLeft;

    /** seed-ээр санамсаргүй тоо үүсгэнэ; arrivalChance 0–100-аас гадуур бол IllegalArgumentException. */
    public Simulation(long seed, int arrivalChance) {
        if (arrivalChance < 0 || arrivalChance > 100) {
            throw new IllegalArgumentException("Магадлал 0–100 байна: " + arrivalChance);
        }
        cafe = new Cafe();
        random = new Random(seed);
        this.arrivalChance = arrivalChance;
    }

    /** Дараалал (тестэд хүн шууд нэмэхэд). */
    public Cafe getCafe() {
        return cafe;
    }

    /** Хэдэн минут өнгөрсөн. */
    public int getMinute() {
        return minute;
    }

    /** Хэдэн хүн ирсэн. */
    public int getArrived() {
        return arrived;
    }

    /** Хэдэн хүнд үйлчилж дууссан. */
    public int getServed() {
        return served;
    }

    /** Дарааллын хамгийн их урт. */
    public int getLongestLine() {
        return longestLine;
    }

    /** name нэртэй санамсаргүй төрлийн үйлчлүүлэгч: nextInt(4) нь 0 энгийн, 1 цай, 2 кофе, 3 хоол. */
    public Customer randomCustomer(String name) {
        int kind = random.nextInt(4);
        if (kind == 1) {
            return new TeaCustomer(name);
        }
        if (kind == 2) {
            return new CoffeeCustomer(name);
        }
        if (kind == 3) {
            return new LunchCustomer(name);
        }
        return new Customer(name);
    }

    /** Лангуу нэг минут ажиллана: хүнгүй бол дараагийнхыг авна, дуусвал served нэмэгдэнэ. */
    public void serveOneMinute() {
        if (current == null) {
            current = cafe.serveNext();
            if (current == null) {
                return;
            }
            minutesLeft = current.getServiceMinutes();
        }
        minutesLeft = minutesLeft - 1;
        if (minutesLeft == 0) {
            served = served + 1;
            current = null;
        }
    }

    /**
     * Нэг минут: хаагдаагүй бол магадлалаар хүн ирнэ, дарааллын уртыг тэмдэглэнэ, лангуу ажиллана.
     * TODO: хаалттай үед хүн ирүүлэхгүй (эс бөгөөс join шиднэ).
     */
    public void step() {
        if (!cafe.isClosed() && random.nextInt(100) < arrivalChance) {
            arrived = arrived + 1;
            cafe.join(randomCustomer("Үйлчлүүлэгч " + arrived));
        }
        if (cafe.getLineLength() > longestLine) {
            longestLine = cafe.getLineLength();
        }
        serveOneMinute();
        minute = minute + 1;
    }

    /** minutes удаа step хийнэ; сөрөг бол IllegalArgumentException. */
    public void run(int minutes) {
        if (minutes < 0) {
            throw new IllegalArgumentException("Минут сөрөг байж болохгүй: " + minutes);
        }
        for (int i = 0; i < minutes; i++) {
            step();
        }
    }

    /**
     * Цайны газрыг хааж, үлдсэн бүх хүнд үйлчилж дуустал алхана; хэдэн минут болсныг өгнө.
     * TODO: cafe.close(); дараалал ба лангуу хоосортол step хийж минутаа тоол.
     */
    public int closeAndFinish() {
        cafe.close();
        int minutes = 0;
        while (cafe.getLineLength() > 0 || current != null) {
            step();
            minutes++;
        }
        return minutes;
    }

    /** chance-тай симуляц үүсгэж чадвал "OK", үгүй бол "Алдаа: " ба exception-ий мессеж. */
    public static String tryCreate(int chance) {
        try {
            new Simulation(1, chance);
            return "OK";
        } catch (IllegalArgumentException e) {
            return "Алдаа: " + e.getMessage();
        }
    }
}
