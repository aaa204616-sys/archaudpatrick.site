package com.example.multiads;

import java.util.ArrayList;

class IndexManager {
    private int index = -1;
    private ArrayList<String> ids;

    IndexManager(ArrayList<String> ids) {
        this.ids = ids;
    }

    public int getCurrent() {
        return index % ids.size();
    }

    public  void next() {
        index++;
    }
}
