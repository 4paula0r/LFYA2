package org.example;

/**
 * Representa una transición en la Máquina de Turing
 * δ(estadoActual, símboloLeído)
 * (estadoSiguiente, símboloEscribir, dirección)
 */
public class Transition {
    private final State currentState;
    private final char readSymbol;
    private final State nextState;
    private final char writeSymbol;
    private final Direction direction;

    public enum Direction { LEFT, RIGHT, STAY }

    public Transition(State currentState, char readSymbol,
                      State nextState, char writeSymbol, Direction direction) {
        this.currentState = currentState;
        this.readSymbol = readSymbol;
        this.nextState = nextState;
        this.writeSymbol = writeSymbol;
        this.direction = direction;
    }

    public boolean matches(State state, char symbol) {
        return currentState.equals(state) && readSymbol == symbol;
    }

    public State getCurrentState() { return currentState; }
    public char getReadSymbol() { return readSymbol; }
    public State getNextState() { return nextState; }
    public char getWriteSymbol() { return writeSymbol; }
    public Direction getDirection() { return direction; }

    @Override
    public String toString() {
        String dir = (direction == Direction.LEFT ? "L" :
                (direction == Direction.RIGHT ? "R" : "S"));
        return String.format("δ(%s, %c) = (%s, %c, %s)",
                currentState.getName(), readSymbol,
                nextState.getName(), writeSymbol, dir);
    }
}
