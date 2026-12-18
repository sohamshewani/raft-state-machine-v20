package com.raft.election;

import com.raft.utils.Errors;
import com.raft.utils.Types;
import com.raft.state.RaftNode;

public class LeaderElection extends RaftNode {
    private RaftNode raftNode;

    public LeaderElection(RaftNode raftNode) {
        this.raftNode = raftNode;
    }

    public void initialize() throws Errors.RaftException {
        if (raftNode.getCurrentState() != Types.State.FOLLOWER) {
            throw new Errors.RaftException("Invalid state to start election.");
        }
        // Start election logic
        if (isLeader()) {
            raftNode.setLeader(true);
        } else {
            raftNode.setLeader(false);
        }
    }

    private boolean isLeader() {
        // Implement leader election logic
        return true;
    }
}