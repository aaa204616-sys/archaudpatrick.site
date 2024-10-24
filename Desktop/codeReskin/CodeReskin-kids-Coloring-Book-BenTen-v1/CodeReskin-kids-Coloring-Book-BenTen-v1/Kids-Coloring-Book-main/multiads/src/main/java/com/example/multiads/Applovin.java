package com.example.multiads;

import android.os.Handler;
import android.util.Log;

import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.mediation.ads.MaxInterstitialAd;
import com.applovin.mediation.ads.MaxRewardedAd;
import com.applovin.sdk.AppLovinSdk;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;


class ApplovinInter implements AdsInter, MaxAdListener {
    private int retryAttempt = 0;
    private boolean isFirstInterLoaded = false;
    private final IndexManager indexManager;
    private MaxInterstitialAd selectedAd = null;
    private final ArrayList<MaxInterstitialAd> interstitialAds = new ArrayList();
    private final android.app.Activity context;
    private final ArrayList<String> interIds;

    ApplovinInter(android.app.Activity context, ArrayList<String> interIds) {
        this.context = context;
        this.interIds = interIds;
        this.indexManager = new IndexManager(interIds);
    }

    void createInter() {
        for (String id : interIds) {
            MaxInterstitialAd ad = new MaxInterstitialAd(id, context);
            ad.setListener(this);
            interstitialAds.add(ad);
        }
        Log.i("MULTIADS/APPLOVIN", "interstitial ads Created");
    }

    @Override
    public void loadInter() {
        indexManager.next();
        selectedAd = interstitialAds.get(indexManager.getCurrent());
        selectedAd.loadAd();
    }

    @Override
    public void showInter() {
        if (selectedAd != null && selectedAd.isReady()) {
            selectedAd.showAd();
        }
    }

    @Override
    public void loadFirstInter() {
        if (isFirstInterLoaded)
            return;
        loadInter();
        isFirstInterLoaded = true;
    }

    // MAX Ad Listener
    @Override
    public void onAdLoaded(MaxAd maxAd) {
        Log.i("MULTIADS/APPLOVIN", "interstitial loaded " + interIds.get(indexManager.getCurrent()));
        // Reset retry attempt
        retryAttempt = 0;
    }

    @Override
    public void onAdLoadFailed(String adUnitId, MaxError error) {
        Log.i("MULTIADS/APPLOVIN", "interstitial failed to load " + interIds.get(indexManager.getCurrent()));

        retryAttempt++;
        long delayMillis = TimeUnit.SECONDS.toMillis((long) Math.pow(2, Math.min(6, retryAttempt)));
        new Handler().postDelayed(this::loadInter, delayMillis);
    }

    @Override
    public void onAdDisplayFailed(final MaxAd maxAd, final MaxError error) {
        Log.i("MULTIADS/APPLOVIN", "interstitial failed to display " + interIds.get(indexManager.getCurrent()));
        loadInter();
    }

    @Override
    public void onAdDisplayed(final MaxAd maxAd) {
        Log.i("MULTIADS/APPLOVIN", "interstitial displayed " + interIds.get(indexManager.getCurrent()));
    }

    @Override
    public void onAdClicked(final MaxAd maxAd) {
        Log.i("MULTIADS/APPLOVIN", "interstitial ad clicked " + interIds.get(indexManager.getCurrent()));
    }

    @Override
    public void onAdHidden(final MaxAd maxAd) {
        Log.i("MULTIADS/APPLOVIN", "interstitial hidden " + interIds.get(indexManager.getCurrent()));
        loadInter();
    }
}

class ApplovinReward implements AdsReward, MaxRewardedAdListener {

    private boolean isFirstRewardLoaded = false;
    private int retryAttempt = 0;
    private final ArrayList<MaxRewardedAd> rewardedAds = new ArrayList();
    private MaxRewardedAd selectedAd = null;
    private final IOnUserRewarded onReward;
    android.app.Activity context;
    List<String> rewardIds;
    final IndexManager indexManager;

    ApplovinReward(android.app.Activity context, ArrayList<String> rewardIds, IOnUserRewarded onUserRewarded) {
        this.context = context;
        this.rewardIds = rewardIds;
        this.onReward = onUserRewarded;
        this.indexManager = new IndexManager(rewardIds);
    }

    void createRewardedAd() {
        for (String id : rewardIds) {
            MaxRewardedAd ad = MaxRewardedAd.getInstance(id, context);
            ad.setListener(this);
            rewardedAds.add(ad);
        }
        Log.i("MULTIADS/APPLOVIN", "rewarded ads Created");
    }

    @Override
    public void loadReward() {
        indexManager.next();
        selectedAd = rewardedAds.get(indexManager.getCurrent());
        selectedAd.loadAd();
    }

    @Override
    public void showReward() {
        if (selectedAd != null && selectedAd.isReady())
            selectedAd.showAd();
    }

    @Override
    public void loadFirstReward() {
        if (isFirstRewardLoaded)
            return;
        isFirstRewardLoaded = true;
        loadReward();
    }

    // MAX Ad Listener
    @Override
    public void onAdLoaded(final MaxAd maxAd) {
        Log.i("MULTIADS/APPLOVIN", "reward ad loaded " + rewardIds.get(indexManager.getCurrent()));
        retryAttempt = 0;
    }

    @Override
    public void onAdLoadFailed(final String adUnitId, final MaxError error) {
        Log.i("MULTIADS/APPLOVIN", "reward ad failed to load " + rewardIds.get(indexManager.getCurrent()));

        retryAttempt++;
        long delayMillis = TimeUnit.SECONDS.toMillis((long) Math.pow(2, Math.min(6, retryAttempt)));
        new Handler().postDelayed(this::loadReward, delayMillis);
    }

    @Override
    public void onAdDisplayFailed(final MaxAd maxAd, final MaxError error) {
        Log.i("MULTIADS/APPLOVIN", "reward ad failed to display " + rewardIds.get(indexManager.getCurrent()));
        loadReward();
    }

    @Override
    public void onAdDisplayed(final MaxAd maxAd) {
        Log.i("MULTIADS/APPLOVIN", "reward ad displayed " + rewardIds.get(indexManager.getCurrent()));
    }

    @Override
    public void onAdClicked(final MaxAd maxAd) {
        Log.i("MULTIADS/APPLOVIN", "reward ad clicked " + rewardIds.get(indexManager.getCurrent()));
    }

    @Override
    public void onAdHidden(final MaxAd maxAd) {
        Log.i("MULTIADS/APPLOVIN", "reward ad hidden " + rewardIds.get(indexManager.getCurrent()));
        loadReward();
    }


    @Override
    public void onUserRewarded(final MaxAd maxAd, final MaxReward maxReward) {
        Log.i("MULTIADS/APPLOVIN", "onUserRewarded" + rewardIds.get(indexManager.getCurrent()));
        this.onReward.operation();
    }
}

class ApplovinAds implements Ads, AdsInter, AdsReward {

    ApplovinInter applovinInter;
    ApplovinReward applovinReward;
    android.app.Activity context;
    ApplovinData applovinData;

    ApplovinAds(android.app.Activity context, ApplovinData applovinData) {
        this.context = context;
        this.applovinData = applovinData;
        applovinInter = new ApplovinInter(context, applovinData.interIds);
        applovinReward = new ApplovinReward(context, applovinData.rewardIds, () -> {
        });
    }

    @Override
    public void initializeAds(IOnAdsInitialized onAdsInitialized) {
        AppLovinSdk.getInstance(context).setMediationProvider("max");
        AppLovinSdk.initializeSdk(context, configuration -> {
            applovinInter.createInter();
            applovinReward.createRewardedAd();
            onAdsInitialized.operation();
        });
    }

    @Override
    public void loadInter() {
        applovinInter.loadInter();
    }

    @Override
    public void showInter() {
        applovinInter.showInter();
    }

    @Override
    public void loadFirstInter() {
        applovinInter.loadFirstInter();
    }

    @Override
    public void loadReward() {
        applovinReward.loadReward();
    }

    @Override
    public void showReward() {
        applovinReward.showReward();
    }

    @Override
    public void loadFirstReward() {
        applovinReward.loadFirstReward();
    }
}
