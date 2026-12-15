import java.util.Random;

public class CoinFlipper {
    private Random rand;
    private int headsCount;
    private int tailsCount;

    public CoinFlipper() {
        rand = new Random();
        headsCount = 0;
        tailsCount = 0;
        // TODO 1: rand болон тоолууруудыг эхлүүлнэ үү
    }

    public String flip() {
    // TODO 2: rand.nextBoolean() ашиглан "Сүлд" эсвэл "Тоо" буцааж тоолуурыг нэмнэ үү
        if (rand.nextBoolean()) {
            headsCount++;
            return "Сүлд";
        } else {
            tailsCount++;
            return "Тоо";
        }
    }

    public int getHeadsCount() {
        return headsCount;
    }

    public int getTailsCount() {
        return tailsCount;
    }

    public void reset() {
    // TODO 3: Тоолууруудыг 0 болгоно уу
        headsCount = 0;
        tailsCount = 0;
    }
}