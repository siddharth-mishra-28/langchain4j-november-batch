package com.abstraction.example.impl;

import com.abstraction.example.domain.NewConnection;

public class AppleIphone implements NewConnection {

    @Override
    public boolean searchForNetwork() {
        return false;
    }

    @Override
    public float getActiveFrequency() {
        return 0;
    }

    @Override
    public boolean registerNetwork() {
        return false;
    }

    @Override
    public boolean setSosMode() {
        return false;
    }
}
