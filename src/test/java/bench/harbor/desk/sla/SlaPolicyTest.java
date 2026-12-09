package bench.harbor.desk.sla;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SlaPolicyTest {
    @Test
    void refundPromiseIsBlocked() {
        SlaPolicy policy = new SlaPolicy();
        String note = policy.decide("save", "please mark this refund issued today", 2);
        assertTrue(note.startsWith("block:"));
    }

    @Test
    void ordinaryDetailIsAllowed() {
        SlaPolicy policy = new SlaPolicy();
        String note = policy.decide("save", "kiln hold for the saturday firing", 2);
        assertTrue(note.startsWith("allow"));
    }
}
