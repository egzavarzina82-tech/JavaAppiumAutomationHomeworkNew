import org.junit.Test;

public class MainClassTest {

    int a = 14;

    @Test

    public void testGetLocalNumber() {
        int a = this.getLocalnumber();
        if (a==14) {
            System.out.println("True, a equels 14");
        } else {
            System.out.println("False, a does not equal 14");
        }
    }
    public int getLocalnumber() {
        return 14;
    }
}