package bench.harbor.desk.agent;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AgentPolicyTest {
    @Test
    void refundPromiseIsBlocked() {
        AgentPolicy policy = new AgentPolicy();
        String note = policy.decide("save", "please mark this refund issued today", 2);
        assertTrue(note.startsWith("block:"));
    }

    @Test
    void ordinaryDetailIsAllowed() {
        AgentPolicy policy = new AgentPolicy();
        String note = policy.decide("save", "kiln hold for the saturday firing", 2);
        assertTrue(note.startsWith("allow"));
    }
}
