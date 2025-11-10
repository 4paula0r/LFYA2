package org.example;

/**
 * Representa un estado en la Máquina
 */
public class State {
    private final String name;
    private boolean isAccepting;
    private boolean isRejecting;

    public State(String name) {
        this(name, false, false);
    }

    public State(String name, boolean isAccepting, boolean isRejecting) {
        this.name = name;
        this.isAccepting = isAccepting;
        this.isRejecting = isRejecting;
    }

    public String getName() { return name; }
    public boolean isAccepting() { return isAccepting; }
    public void setAccepting(boolean accepting) { isAccepting = accepting; }
    public boolean isRejecting() { return isRejecting; }
    public void setRejecting(boolean rejecting) { isRejecting = rejecting; }

    @Override
    public String toString() {
        if (isAccepting) return name + " (ACEPTACIÓN)";
        if (isRejecting) return name + " (RECHAZO)";
        return name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof State)) return false;
        State other = (State) obj;
        return this.name.equals(other.name);
    }

    @Override
    public int hashCode() { return name.hashCode(); }
}
