package com.example.multiads;

import java.util.ArrayList;

class ApplovinData {
    public ArrayList<String> interIds;
    public ArrayList<String> rewardIds;
}

class Settings {
    // TODO: add banner and native
    public String inters;
    public String rewards;

    private String[] _intersCache = null;
    private String[] _rewardsCache = null;

    public String[] getInters() {
        // work around spliting empty string -> array lenght 1
        if (inters.length() == 0)
            _intersCache = new String[0];
        if (_intersCache == null)
            _intersCache = inters.split(",");
        return _intersCache;
    }

    public String[] getRewards() {
        // work around spliting empty string -> array lenght 1
        if (rewards.length() == 0)
            _rewardsCache = new String[0];
        if (_rewardsCache == null)
            _rewardsCache = rewards.split(",");
        return _rewardsCache;
    }
}

class AdsData {
    public ApplovinData applovin;
    public Settings settings;

    AdsData(ApplovinData applovin, Settings settings) {
        this.applovin = applovin;
        this.settings = settings;
    }
}
