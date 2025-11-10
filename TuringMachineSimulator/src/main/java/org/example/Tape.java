package org.example;

import java.util.ArrayList;
import java.util.List;


public class Tape {
    private static final char BLANK = '_';

    private final List<Character> cells;
    private int head;


    public Tape(String input) {
        cells = new ArrayList<>();
        if (input == null || input.isEmpty()) {
            cells.add(BLANK);
            head = 0;
        } else {
            for (char c : input.toCharArray()) {
                cells.add(c);
            }
            head = 0;
        }
    }

    public char read() {
        ensureIndex(head);
        return cells.get(head);
    }

    public void write(char symbol) {
        ensureIndex(head);
        cells.set(head, symbol);
    }

    public void moveLeft() {
        head--;
        if (head < 0) {
            cells.add(0, BLANK);
            head = 0;
        }
    }

    public void moveRight() {
        head++;
        ensureIndex(head);
    }


    public int length() {
        return cells.size();
    }

    public String getVisualRepresentation() {

        int window = 30;
        int from = Math.max(0, head - window);
        int to   = Math.min(cells.size() - 1, head + window);

        StringBuilder sb = new StringBuilder();
        sb.append("Índice : ");
        for (int i = from; i <= to; i++) {
            sb.append(String.format("%3d", i));
        }
        sb.append("\nCinta  : ");
        for (int i = from; i <= to; i++) {
            sb.append(String.format("  %c", cells.get(i)));
        }
        sb.append("\nCabezal: ");
        for (int i = from; i <= to; i++) {
            sb.append(i == head ? "  ^" : "   ");
        }
        sb.append("\n");


        sb.append("Posición del cabezal: ").append(head)
                .append("   Símbolo actual: ").append(read()).append("\n");

        return sb.toString();
    }

    private void ensureIndex(int idx) {
        while (idx >= cells.size()) {
            cells.add(BLANK);
        }
        if (idx < 0) {

            cells.add(0, BLANK);
            head = 0;
        }
    }
}
