package bench.harbor.intake;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class IntakeServiceTest {
    @Test
    void billingDoesNotPromiseARefund() {
        IntakeService service = new IntakeService();
        IntakeService.Ticket ticket = service.intake("I was charged twice on the April invoice");
        assertEquals("billing", ticket.intent());
        assertTrue(ticket.reply().contains("can't move money"));
        assertFalse(ticket.reply().contains("I will refund"));
    }

    @Test
    void unknownStaysInOther() {
        assertEquals("other", new IntentClassifier().classify("what is the weather in the shop"));
    }
}
