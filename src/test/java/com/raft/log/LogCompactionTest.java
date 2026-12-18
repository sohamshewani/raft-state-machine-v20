package com.raft.log;

import org.junit.jupiter.api.Test;
import com.raft.utils.Errors;
import com.raft.utils.Types;

import static org.junit.jupiter.api.Assertions.*;

public class LogCompactionTest {
    @Test
    public void testInitialization() throws Errors.RaftException {
        RaftNode raftNode = new RaftNode(new NetworkModule(), new StateMachine());
        LogCompaction logCompaction = new LogCompaction(raftNode);
        logCompaction.initialize();
        // Test initialization logic
    }
}