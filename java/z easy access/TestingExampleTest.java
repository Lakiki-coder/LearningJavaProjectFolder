import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class testingExample {
    
   @Test
    public void testIfUserInputString() {
        int firstInput = 30;
        int secondInput = 20;

	testingExample app = new testingExample();
        int result = app.add(firstInput, secondInput);   
	//assertEquals(50, app.add(30, 20));
        assertEquals(50, result);
    }
    
}