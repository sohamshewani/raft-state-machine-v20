package com.raft.log;

import com.raft.utils.Errors;
import com.raft.utils.Types;
import com.raft.state.RaftNode;

public class LogCompaction extends RaftNode {
    private RaftNode raftNode;

    public LogCompaction(RaftNode raftNode) {
        this.raftNode = raftNode;
    }

    public void initialize() throws Errors.RaftException {
        if (raftNode.getCurrentState() != Types.State.FOLLOWER) {
            throw new Errors.RaftException("Invalid state to start log compaction.");
        }
        // Start log compaction logic
        compactLogs();
    }

    public void appendLog(Types.Command command) throws Errors.RaftException {
        // Append command to log
    }

    private void compactLogs() {
        // Implement log compaction logic
    }
}