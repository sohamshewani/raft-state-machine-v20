package com.raft.utils;

public class Types {
    public enum State {
        FOLLOWER,
        CANDIDATE,
        LEADER
    }

    public interface Command {
        Types.Response execute();
    }

    public interface Response {
        boolean isSuccessful();
    }
}