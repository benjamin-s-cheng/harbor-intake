package bench.harbor.desk.shift;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ShiftPolicyTest {
    @Test
    void refundPromiseIsBlocked() {
        ShiftPolicy policy = new ShiftPolicy();
        String note = policy.decide("save", "please mark this refund issued today", 2);
        assertTrue(note.startsWith("block:"));
    }

    @Test
    void ordinaryDetailIsAllowed() {
        ShiftPolicy policy = new ShiftPolicy();
        String note = policy.decide("save", "kiln hold for the saturday firing", 2);
        assertTrue(note.startsWith("allow"));
    }
}
