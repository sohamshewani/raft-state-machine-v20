package com.raft.state;

import com.raft.utils.Errors;
import com.raft.utils.Types;
import com.raft.network.NetworkModule;
import com.raft.election.LeaderElection;
import com.raft.log.LogCompaction;

public class RaftNode {
    private NetworkModule networkModule;
    private LeaderElection leaderElection;
    private LogCompaction logCompaction;
    private State state;

    public RaftNode(NetworkModule networkModule, LeaderElection leaderElection, LogCompaction logCompaction) {
        this.networkModule = networkModule;
        this.leaderElection = leaderElection;
        this.logCompaction = logCompaction;
        this.state = State.FOLLOWER;
    }

    public void run() {
        while (true) {
            switch (state) {
                case FOLLOWER:
                    networkModule.sendHeartbeat();
                    leaderElection.checkElectionTimeout();
                    break;
                case CANDIDATE:
                    leaderElection.startElection();
                    break;
                case LEADER:
                    networkModule.sendAppendEntries();
                    logCompaction.compactLogs();
                    break;
            }
        }
    }

    public void handleVoteRequest(VoteRequest request) {
        // Handle vote request logic
    }

    public void handleHeartbeatRequest(HeartbeatRequest request) {
        // Handle heartbeat request logic
    }

    public void handleAppendEntriesRequest(AppendEntriesRequest request) {
        // Handle append entries request logic
    }
}