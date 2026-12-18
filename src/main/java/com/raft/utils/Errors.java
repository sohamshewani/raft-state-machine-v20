package com.raft.utils;

public class Errors {
    public static class RaftException extends RuntimeException {
        public RaftException(String message) {
            super(message);
        }
    }
}