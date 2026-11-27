package com.abstraction.example.domain;

/**
 * NewTel
 * Implements a new connection contract
 */
public interface NewConnection {

    boolean searchForNetwork();

    float getActiveFrequency();

    boolean registerNetwork();

    boolean setSosMode();
}
