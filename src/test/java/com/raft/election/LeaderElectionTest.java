package com.raft.election;

import org.junit.jupiter.api.Test;
import com.raft.utils.Errors;
import com.raft.utils.Types;

import static org.junit.jupiter.api.Assertions.*;

public class LeaderElectionTest {
    @Test
    public void testInitialization() throws Errors.RaftException {
        RaftNode raftNode = new RaftNode(new NetworkModule(), new StateMachine());
        LeaderElection leaderElection = new LeaderElection(raftNode);
        leaderElection.initialize();
        // Test initialization logic
    }
}