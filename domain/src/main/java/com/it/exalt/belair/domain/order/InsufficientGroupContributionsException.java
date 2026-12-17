package com.it.exalt.belair.domain.order;

/** Indicates that pooled token offers do not cover the requested order's total cost. */
public class InsufficientGroupContributionsException extends RuntimeException {

    public InsufficientGroupContributionsException() {
        super("Group contributions do not cover the order cost");
    }
}
