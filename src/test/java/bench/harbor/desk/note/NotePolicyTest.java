package bench.harbor.desk.note;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NotePolicyTest {
    @Test
    void refundPromiseIsBlocked() {
        NotePolicy policy = new NotePolicy();
        String note = policy.decide("save", "please mark this refund issued today", 2);
        assertTrue(note.startsWith("block:"));
    }

    @Test
    void ordinaryDetailIsAllowed() {
        NotePolicy policy = new NotePolicy();
        String note = policy.decide("save", "kiln hold for the saturday firing", 2);
        assertTrue(note.startsWith("allow"));
    }
}
