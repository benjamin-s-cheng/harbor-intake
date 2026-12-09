package bench.harbor.desk.refund;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RefundPolicyTest {
    @Test
    void refundPromiseIsBlocked() {
        RefundPolicy policy = new RefundPolicy();
        String note = policy.decide("save", "please mark this refund issued today", 2);
        assertTrue(note.startsWith("block:"));
    }

    @Test
    void ordinaryDetailIsAllowed() {
        RefundPolicy policy = new RefundPolicy();
        String note = policy.decide("save", "kiln hold for the saturday firing", 2);
        assertTrue(note.startsWith("allow"));
    }
}
