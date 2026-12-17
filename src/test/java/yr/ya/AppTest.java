package yr.ya;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class AppTest {

    private final App obj = new App();

    @Test
    public void testCircle() {
        assertEquals(Math.PI * 25, obj.circleArea(5), 0.001);
    }

    @Test
    public void testSquare() {
        assertEquals(16.0, obj.squareArea(4), 0.001);
    }
}
