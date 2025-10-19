import org.junit.Test;

public class MainClassTest {

    int class_number = 20;

    @Test
    public void testGetClassNumber() {
        int class_number = this.getClassNumber();
        if (class_number > 45) {
            System.out.println("Тест пройден, метод возвращает число больше 45");
        } else {
            System.out.println("Тест не пройден, метод возвращает число меньше 45");
        }
    }
    public int getClassNumber() {
        return 20;
    }
}