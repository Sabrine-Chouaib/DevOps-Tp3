package com.eniso.hello_world.enumeration;

/**
 * Enum représentant les différentes opérations mathématiques utilisées
 * dans le projet (addition, soustraction, multiplication, division).
 * Chaque opération possède un libellé lisible.
 */
public enum MathematicalOperations {

    /** Addition. */
    ADDITION("Addition"),

    /** Soustraction. */
    SUBTRACTION("Subtraction"),

    /** Multiplication. */
    MULTIPLICATION("Multiplication"),

    /** Division. */
    DIVISION("Division");

    /** Libellé lisible de l'opération. */
    private final String label;

    /**
     * Constructeur de l'enum.
     *
     * @param lbl le libellé associé à l'opération
     */
    MathematicalOperations(final String lbl) {
        this.label = lbl;
    }

    /**
     * Retourne le libellé de l'opération.
     *
     * @return le label
     */
    public String getLabel() {
        return label;
    }
}
