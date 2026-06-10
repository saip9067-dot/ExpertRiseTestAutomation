import org.testng.Assert;
import org.testng.annotations.Test;

public class MainTest {

    @Test
    public void testWelcomeMessage() {
        String message = "Hello and welcome!";
        Assert.assertEquals(message, "Hello and welcome!");
    }

    @Test
    public void testLoopOutput() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }
    }
}

