package com.raft.network;

import com.raft.utils.Errors;
import com.raft.utils.Types;

public class NetworkModule {
    private Map<Types.NodeId, RaftNode> nodes;

    public NetworkModule() {
        this.nodes = new HashMap<>();
    }

    public void registerNode(RaftNode node) {
        nodes.put(node.getNodeId(), node);
    }

    public void broadcastCommand(Types.Command command) throws Errors.RaftException {
        if (command == null) {
            throw new Errors.RaftException("Null command to broadcast.");
        }
        for (RaftNode node : nodes.values()) {
            node.handleCommand(command);
        }
    }
}