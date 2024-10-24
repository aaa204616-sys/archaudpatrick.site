package com.example.multiads;

import android.util.Log;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.google.gson.Gson;

import org.json.JSONException;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

interface IOnUserRewarded {
    void operation();
}

public class MultiAds {
    android.app.Activity context;

    AdsData adsData;
    ApplovinAds applovinAds;
    NoAds noAds;
    Set<String> networks = new HashSet();

    // TODO: add banner and native indexes
    IndexManager interIndex;
    IndexManager rewardIndex;

    public static final String TAG = "MULTIADS";

    public MultiAds(android.app.Activity context) {
        this.context = context;
    }

    public interface IOnSuccess {
        void operation();
    }

    public interface IOnError {
        void operation();
    }

    public void initializeAds(String url, IOnError onError, IOnSuccess onSuccess) {
        RequestQueue queue = Volley.newRequestQueue(context);

        JsonObjectRequest request = new JsonObjectRequest(Request.Method.GET,
                url,
                null,
                (response) -> {
                    try {
                        String jsonString = response.getJSONObject("ads").toString();
                        Gson gson = new Gson();

                        adsData = gson.fromJson(jsonString, AdsData.class);

                        // available networks in json config
                        // TODO: add banner and native
                        String[] inters = adsData.settings.inters.split(",");
                        String[] rewards = adsData.settings.rewards.split(",");
                        networks.addAll(Arrays.asList(inters));
                        networks.addAll(Arrays.asList(rewards));

                        // initialize indexes
                        // TODO: add banner and native indexes
                        interIndex = new IndexManager(new ArrayList(Arrays.asList(inters)));
                        rewardIndex = new IndexManager(new ArrayList(Arrays.asList(rewards)));

                        // ads instances
                        noAds = new NoAds();
                        applovinAds = new ApplovinAds(context, adsData.applovin);
                        // TODO: add other networks here

                        // initialize all networks
                        // TODO: add other networks here
                        if (networks.contains(Networks.APPLOVIN.toString().toLowerCase()))
                            applovinAds.initializeAds(() -> {
                                // loading first ads
                                loadAds();
                            });


                        onSuccess.operation();
                        Log.i(TAG, TAG + " initialized successfully");
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                },
                (_error) -> {
                    onError.operation();
                    Log.e(TAG, _error.toString());
                }
        );

        queue.add(request);
    }

    private void loadAds() {
        // load inters
        for (int i = 0; i < adsData.settings.getInters().length; i++) {
            interInstance().loadFirstInter();
        }
        // load rewards
        for (int i = 0; i < adsData.settings.getRewards().length; i++) {
            rewardInstance().loadFirstReward();
        }
        // TODO: load banner or native if needed
    }

    // TODO: add banner and native get instances

    private AdsInter interInstance() {
        interIndex.next();
        if (adsData.settings.getInters().length <= 0) {
            return noAds;
        }
        String currentNetwork = adsData.settings.getInters()[interIndex.getCurrent()];

        if (currentNetwork.compareTo(Networks.APPLOVIN.toString().toLowerCase()) == 0)
            return applovinAds;
        // TODO: add other networks here
        return noAds;
    }

    private AdsReward rewardInstance() {
        rewardIndex.next();
        if (adsData.settings.getRewards().length <= 0) {
            return noAds;
        }
        String currentNetwork = adsData.settings.getRewards()[rewardIndex.getCurrent()];
        if (currentNetwork.compareTo(Networks.APPLOVIN.toString().toLowerCase()) == 0)
            return applovinAds;
        // TODO: add other networks here
        return noAds;
    }

    public void showInter() {
        interInstance().showInter();
    }

    public void showReward() {
        rewardInstance().showReward();
    }
}