package com.raft.state;

public class StateMachine {
    private State state;
    private CommandProcessor commandProcessor;

    public StateMachine(State state, CommandProcessor commandProcessor) {
        this.state = state;
        this.commandProcessor = commandProcessor;
    }

    public void processCommand(Command command) {
        commandProcessor.processCommand(command);
    }
}