
package sin.CAL;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class AppTest {

    @Test
    public void testAddition() {
        App app = new App();
        assertEquals(30, app.addition(20, 10));
    }

    @Test
    public void testSubtraction() {
        App app = new App();
        assertEquals(10, app.subtraction(20, 10));
    }
}
