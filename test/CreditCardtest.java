import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import org.junit.Test;

public class CreditCardTest {

    @Test
    public void testConstructorAndGetter() {
        CreditCard card = new CreditCard("1234-5678-9012-3456");

        assertNotNull(card);
        assertEquals("1234-5678-9012-3456", card.getNumber());
    }

    @Test(expected = NullPointerException.class)
    public void testNullCreditCardNumber() {
        new CreditCard(null);
    }
}
