package org.example;

import java.util.ArrayList;
import java.util.List;

/**
 * Esta clase simula el comportamiento de una MT determinística
 */
public class TuringMachine {
    private Tape tape;
    private State currentState;
    private State initialState;
    private List<Transition> transitions;
    private List<State> states;
    private boolean isRunning;
    private boolean isAccepted;
    private int stepCount;

    /**
     * Constructor de la Máquina de Turing
     */
    public TuringMachine() {
        transitions = new ArrayList<>();
        states = new ArrayList<>();
        isRunning = false;
        isAccepted = false;
        stepCount = 0;
    }

    /**
     * Agrega un estado a la máquina
     * @param state Estado a agregar
     */
    public void addState(State state) {
        if (!states.contains(state)) {
            states.add(state);
        }
    }

    /**
     * Agrega una transición a la máquina
     * @param transition Transición a agregar
     */
    public void addTransition(Transition transition) {
        transitions.add(transition);
    }

    /**
     * Establece el estado inicial
     * @param state Estado inicial
     */
    public void setInitialState(State state) {
        this.initialState = state;
        this.currentState = state;
        addState(state);
    }

    /**
     * Inicializa la máquina con una cadena de entrada
     * @param input Cadena de entrada
     */
    public void initialize(String input) {
        tape = new Tape(input);
        currentState = initialState;
        isRunning = true;
        isAccepted = false;
        stepCount = 0;
    }

    /**
     * Ejecuta un solo paso de la máquina
     * @return True si puede continuar, False si terminó
     */
    public boolean step() {
        if (!isRunning) {
            return false;
        }

        // Leer símbolo actual
        char currentSymbol = tape.read();

        // Buscar transición aplicable
        Transition applicableTransition = null;
        for (Transition t : transitions) {
            if (t.matches(currentState, currentSymbol)) {
                applicableTransition = t;
                break;
            }
        }


        if (applicableTransition == null) {
            isRunning = false;
            isAccepted = false;
            return false;
        }

        tape.write(applicableTransition.getWriteSymbol());
        currentState = applicableTransition.getNextState();

        switch (applicableTransition.getDirection()) {
            case LEFT:
                tape.moveLeft();
                break;
            case RIGHT:
                tape.moveRight();
                break;
            case STAY:
                // No hacer nada
                break;
        }

        stepCount++;

        if (currentState.isAccepting()) {
            isRunning = false;
            isAccepted = true;
            return false;
        }

        if (currentState.isRejecting()) {
            isRunning = false;
            isAccepted = false;
            return false;
        }

        return true;
    }

    /**
     * Ejecuta la máquina
     * @param maxSteps Máximo número de pasos
     * @return
     */
    public boolean run(int maxSteps) {
        int steps = 0;
        while (isRunning && steps < maxSteps) {
            step();
            steps++;
        }

        if (steps >= maxSteps && isRunning) {
            isRunning = false;
            isAccepted = false;
        }

        return isAccepted;
    }

    /**
     * Reinicia la máquina con nueva entrada
     * @param input Nueva cadena de entrada
     */
    public void reset(String input) {
        initialize(input);
    }

    // Getters
    public Tape getTape() {
        return tape;
    }

    public State getCurrentState() {
        return currentState;
    }

    public boolean isRunning() {
        return isRunning;
    }

    public boolean isAccepted() {
        return isAccepted;
    }

    public int getStepCount() {
        return stepCount;
    }

    public List<Transition> getTransitions() {
        return transitions;
    }

    /**
     * @return String con información detallada
     */
    public String getStatusInfo() {
        StringBuilder info = new StringBuilder();
        info.append("Estado actual: ").append(currentState.toString()).append("\n");
        info.append("Pasos ejecutados: ").append(stepCount).append("\n");
        info.append("Símbolo bajo el cabezal: ").append(tape.read()).append("\n");

        if (!isRunning) {
            if (isAccepted) {
                info.append("Resultado: ✓ CADENA ACEPTADA");
            } else {
                info.append("Resultado: ✗ CADENA RECHAZADA");
            }
        }

        return info.toString();
    }
}