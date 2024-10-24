package com.example.multiads;

interface Ads {
    public interface IOnAdsInitialized {
        public void operation();
    }
    void initializeAds(IOnAdsInitialized onAdsInitialized);
}

interface AdsInter {
    void loadInter();
    void showInter();
    void loadFirstInter();
}

interface AdsReward {
    void loadReward();
    void showReward();
    void loadFirstReward();
}
