package org.example;

import java.util.regex.Pattern;

/**
 * Configura 10 Máquinas de Turing distintas
 */
public class RegexValidator {
    public record RegexInfo(String pattern, String description, String[] examples) {}

    private static final RegexInfo[] REGEX_LIST = {
            new RegexInfo("(ab|ba)*", "Cadenas formadas por repeticiones de 'ab' o 'ba'",
                    new String[]{"", "ab", "ba", "abba", "baba"}),

            new RegexInfo("0(0|1)*0", "Cadenas binarias que empiezan y terminan en 0",
                    new String[]{"00", "010", "0110", "0010"}),

            new RegexInfo("(a|b)*b(a|b)*b(a|b)*", "Cadenas sobre {a,b} con al menos dos 'b'",
                    new String[]{"bb", "abb", "babab", "aaabb"}),

            new RegexInfo("1*01*", "Cadenas binarias con exactamente un '0' rodeado de unos",
                    new String[]{"0", "10", "01", "11011"}),

            new RegexInfo("(a|b|c)*ac(a|b|c)*", "Cadenas que contienen el patrón 'ac'",
                    new String[]{"ac", "bac", "aabc", "cbacb"}),

            new RegexInfo("(11|00)*", "Cadenas binarias con pares de bits iguales consecutivos",
                    new String[]{"", "11", "00", "1100", "0011"}),

            new RegexInfo("a*b*a*", "Cadenas con una sola 'b' en medio de a’s",
                    new String[]{"b", "ab", "ba", "aabaa"}),

            new RegexInfo("(a|b)*(aa|bb)(a|b)*", "Cadenas sobre {a,b} que contienen 'aa' o 'bb'",
                    new String[]{"aa", "bb", "abba", "baab"}),

            new RegexInfo("(0|1)*101(0|1)*", "Cadenas binarias que contienen la subcadena '101'",
                    new String[]{"101", "0101", "11010", "1011"}),

            new RegexInfo("[^0]*0[^0]*0[^0]*", "Cadenas con al menos dos ceros (alfabeto libre)",
                    new String[]{"00", "a0b0", "abc0xyz0", "0z0"})
    };

    public static RegexInfo[] getRegexList() { return REGEX_LIST; }


    public static void configureMachine(TuringMachine tm, int index) {

        State q0 = new State("q0");
        State q1 = new State("q1");
        State q2 = new State("q2");
        State qAccept = new State("qAccept", true, false);
        State qReject = new State("qReject", false, true);
        tm.setInitialState(q0);

        switch (index) {
            case 0: // (ab|ba)*
                tm.addTransition(new Transition(q0,'a',q1,'a', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q1,'b',q0,'b', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q0,'b',q1,'b', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q1,'a',q0,'a', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q0,'_',qAccept,'_', Transition.Direction.STAY));
                break;

            case 1:
                // q0: esperamos el primer '0'
                tm.addTransition(new Transition(q0,'0',q2,'0', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q0,'1',qReject,'1', Transition.Direction.STAY));
                tm.addTransition(new Transition(q0,'_',qReject,'_', Transition.Direction.STAY));
                // q1: último símbolo visto fue '1'
                tm.addTransition(new Transition(q1,'1',q1,'1', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q1,'0',q2,'0', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q1,'_',qReject,'_', Transition.Direction.STAY));
                // q2: último símbolo visto fue '0'
                tm.addTransition(new Transition(q2,'0',q2,'0', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q2,'1',q1,'1', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q2,'_',qAccept,'_', Transition.Direction.STAY));
                break;

            case 2: // (a|b)*b(a|b)*b(a|b)*  (al menos dos 'b')
                tm.addTransition(new Transition(q0,'b',q1,'b', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q1,'b',qAccept,'b', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q0,'a',q0,'a', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q1,'a',q1,'a', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q0,'_',qReject,'_', Transition.Direction.STAY));
                tm.addTransition(new Transition(q1,'_',qReject,'_', Transition.Direction.STAY));
                break;

            case 3: // 1*01*
                tm.addTransition(new Transition(q0,'1',q0,'1', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q0,'0',q1,'0', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q1,'1',q1,'1', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q1,'_',qAccept,'_', Transition.Direction.STAY));
                break;

            case 4: // (a|b|c)*ac(a|b|c)*
                tm.addTransition(new Transition(q0,'a',q1,'a', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q1,'c',qAccept,'c', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q1,'a',q1,'a', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q1,'b',q1,'b', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q1,'_',qReject,'_', Transition.Direction.STAY));
                tm.addTransition(new Transition(q0,'b',q0,'b', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q0,'c',q0,'c', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q0,'_',qReject,'_', Transition.Direction.STAY));
                break;

            case 5: // (11|00)*
                tm.addTransition(new Transition(q0,'1',q1,'1', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q1,'1',q0,'1', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q0,'0',q1,'0', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q1,'0',q0,'0', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q0,'_',qAccept,'_', Transition.Direction.STAY));
                tm.addTransition(new Transition(q1,'_',qReject,'_', Transition.Direction.STAY));
                break;

            case 6: // a*b*a*
                tm.addTransition(new Transition(q0,'a',q0,'a', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q0,'b',q1,'b', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q1,'a',q1,'a', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q1,'b',qReject,'b', Transition.Direction.STAY));
                tm.addTransition(new Transition(q0,'_',qReject,'_', Transition.Direction.STAY));
                tm.addTransition(new Transition(q1,'_',qAccept,'_', Transition.Direction.STAY));
                break;

            case 7: // (a|b)*(aa|bb)(a|b)*
                tm.addTransition(new Transition(q0,'a',q1,'a', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q1,'a',qAccept,'a', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q0,'b',q1,'b', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q1,'b',qAccept,'b', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q0,'_',qReject,'_', Transition.Direction.STAY));
                tm.addTransition(new Transition(q1,'_',qReject,'_', Transition.Direction.STAY));
                break;

            case 8: // (0|1)*101(0|1)*
                tm.addTransition(new Transition(q0,'1',q1,'1', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q1,'0',q2,'0', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q2,'1',qAccept,'1', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q0,'0',q0,'0', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q1,'1',q1,'1', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q2,'0',q0,'0', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q0,'_',qReject,'_', Transition.Direction.STAY));
                tm.addTransition(new Transition(q1,'_',qReject,'_', Transition.Direction.STAY));
                tm.addTransition(new Transition(q2,'_',qReject,'_', Transition.Direction.STAY));
                break;

            case 9: // [^0]*0[^0]*0[^0]*
                // aquí simulamos con 'a' como "no-cero" para la demo
                tm.addTransition(new Transition(q0,'0',q1,'0', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q1,'0',qAccept,'0', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q0,'a',q0,'a', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q1,'a',q1,'a', Transition.Direction.RIGHT));
                tm.addTransition(new Transition(q0,'_',qReject,'_', Transition.Direction.STAY));
                tm.addTransition(new Transition(q1,'_',qReject,'_', Transition.Direction.STAY));
                break;
        }
    }

    public static boolean validateWithJavaRegex(String pattern, String input) {
        return Pattern.matches(pattern, input);
    }
}
