package com.abstraction.example.impl;

import com.abstraction.example.domain.NewConnection;

public class SamsungGalaxy implements NewConnection {

    @Override
    public boolean searchForNetwork() {
        return false; /// SAMSUNG SPECIFIC CODE
    }

    @Override
    public float getActiveFrequency() {
        return 0; /// SAMSUNG SPECIFIC CODE
    }

    @Override
    public boolean registerNetwork() {
        return false; /// SAMSUNG SPECIFIC CODE
    }

    @Override
    public boolean setSosMode() {
        return false;
    }
}
