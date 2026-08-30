package it.its.preflight;

public class PreflightApp {

    /** Versione minima di Java richiesta dal corso. */
    private static final int JDK_MINIMO = 17;

    public static void main(String[] args) {
        verificaVersioneJava();

        Calculator calculator = new Calculator();

        check("sum(2, 3)", calculator.sum(2, 3), 5);
        check("lineTotal(10, 4)", calculator.lineTotal(10, 4), 40);

        System.out.println("OK: ambiente Java funzionante");
    }

    private static void verificaVersioneJava() {
        int versione = Runtime.version().feature();
        System.out.println("Java in uso: " + Runtime.version());

        if (versione < JDK_MINIMO) {
            System.out.println();
            System.out.println("PROBLEMA DI AMBIENTE: serve almeno il JDK " + JDK_MINIMO
                    + " (il corso usa il 21), ma qui gira il " + versione + ".");
            System.out.println("Con un JDK piu' vecchio questo esercizio funziona comunque,");
            System.out.println("ma da martedi' il codice del corso non compilera' piu'.");
            System.out.println("Segnalalo al docente prima di proseguire.");
            System.exit(1);
        }
    }

    private static void check(String label, int actual, int expected) {
        if (actual != expected) {
            throw new IllegalStateException(label + " atteso=" + expected + " ottenuto=" + actual);
        }
    }
}
