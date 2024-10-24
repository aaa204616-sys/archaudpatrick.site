package com.kids.colorandshapesBenTen;

import android.app.Activity;
import android.util.Log;
import com.android.billingclient.api.AcknowledgePurchaseParams;
import com.android.billingclient.api.AcknowledgePurchaseResponseListener;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingClientStateListener;
import com.android.billingclient.api.BillingFlowParams;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesResponseListener;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.android.billingclient.api.SkuDetails;
import com.android.billingclient.api.SkuDetailsParams;
import com.android.billingclient.api.SkuDetailsResponseListener;
import com.kids.colorandshapesBenTen.util.SharedPreference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class BillingManager implements PurchasesUpdatedListener {
    public static String ITEM_SKU_ADREMOVAL = "remove_ads";
    static final int RC_REQUEST = 10001;
    static final String TAG = "BillingManager";
    String SKU_NOAD = "remove_ads";
    MainActivity activity;
    BillingClient billingClient;
    int billingClientResponseCode;
    boolean isServiceConnected = false;
    public List<SkuDetails> mskuDetailsList = new ArrayList();

    public BillingManager(Activity activity2) {
        this.activity = (MainActivity) activity2;
        this.billingClient = BillingClient.newBuilder(activity2).enablePendingPurchases().setListener(this).build();
        startServiceConnection(new Runnable() {
            public void run() {
                BillingManager.this.queryPurchage();
            }
        });
    }

    public void startServiceConnection(final Runnable runnable) {
        this.billingClient.startConnection(new BillingClientStateListener() {
            public void onBillingSetupFinished(BillingResult billingResult) {
                if (billingResult.getResponseCode() == 0) {
                    BillingManager.this.isServiceConnected = true;
                    Runnable runnable = new Runnable() {
                        @Override
                        public void run() {
                            // Your implementation here
                        }
                    };
                    if (runnable != null) {
                        runnable.run();
                    }
                    BillingManager.this.querySkuDetailsAsync(BillingClient.SkuType.INAPP, GameSku.inapp());
                    Log.d(BillingManager.TAG, "onBillingSetupFinished: connected");
                }
                BillingManager.this.billingClientResponseCode = billingResult.getResponseCode();
            }

            public void onBillingServiceDisconnected() {
                BillingManager.this.isServiceConnected = false;
                Log.d(BillingManager.TAG, "onBillingServiceDisconnected: Connection Failed");
            }
        });
    }

    public void onPurchasesUpdated(BillingResult billingResult, List<Purchase> list) {
        if (billingResult.getResponseCode() == 0 && list != null) {
            for (Purchase next : list) {
                Iterator<String> it = next.getSkus().iterator();
                while (it.hasNext()) {
                    if (it.next().equals(ITEM_SKU_ADREMOVAL)) {
                        SharedPreference.setBuyChoise(this.activity);
                        this.activity.buyButton.setVisibility(8);
                        this.activity.btnUnloack.setVisibility(8);
                        if (!next.isAcknowledged()) {
                            AcknowledgePurchase(next.getPurchaseToken(), next.getDeveloperPayload());
                        }
                    }
                }
            }
        } else if (billingResult.getResponseCode() == 1) {
            Log.d(TAG, "onPurchasesUpdated: Purchage Canceled" + billingResult.getResponseCode());
        } else if (billingResult.getResponseCode() != 7) {
            Log.d(TAG, "onPurchasesUpdated: error" + billingResult.getResponseCode());
        } else if (list != null) {
            for (Purchase skus : list) {
                Iterator<String> it2 = skus.getSkus().iterator();
                while (it2.hasNext()) {
                    if (it2.next().equals(ITEM_SKU_ADREMOVAL)) {
                        Log.d(TAG, "onPurchasesUpdated: Item Already bought");
                    }
                }
            }
        }
    }

    private void executeServiceRequest(Runnable runnable) {
        if (this.isServiceConnected) {
            runnable.run();
        } else {
            startServiceConnection(runnable);
        }
    }

    public void queryPurchage() {
        executeServiceRequest(new Runnable() {
            public void run() {
                BillingManager.this.billingClient.queryPurchasesAsync(BillingClient.SkuType.INAPP, new PurchasesResponseListener() {
                    public void onQueryPurchasesResponse(BillingResult billingResult, List<Purchase> list) {
                        if (!list.isEmpty()) {
                            for (Purchase next : list) {
                                Iterator<String> it = next.getSkus().iterator();
                                while (it.hasNext()) {
                                    if (it.next().equals(BillingManager.ITEM_SKU_ADREMOVAL) && next.getPurchaseState() == 1) {
                                        SharedPreference.setBuyChoise(BillingManager.this.activity);
                                        BillingManager.this.activity.buyButton.setVisibility(8);
                                        BillingManager.this.activity.btnUnloack.setVisibility(8);
                                    }
                                }
                            }
                        }
                    }
                });
            }
        });
    }

    public void initiatePurchageFlow(SkuDetails skuDetails) {
        this.billingClient.launchBillingFlow(this.activity, BillingFlowParams.newBuilder().setSkuDetails(skuDetails).build());
    }

    public void querySkuDetailsAsync(final String str, final List<String> list) {
        executeServiceRequest(new Runnable() {
            public void run() {
                BillingManager.this.billingClient.querySkuDetailsAsync(SkuDetailsParams.newBuilder().setSkusList(list).setType(str).build(), new SkuDetailsResponseListener() {
                    public void onSkuDetailsResponse(BillingResult billingResult, List<SkuDetails> list) {
                        try {
                            BillingManager.this.mskuDetailsList.addAll(list);
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                });
            }
        });
        Log.d(TAG, "querySkuDetailsAsync: getting data ");
    }

    public void AcknowledgePurchase(final String str, String str2) {
//        final AnonymousClass5 r3 = new AcknowledgePurchaseResponseListener() {
//            public void onAcknowledgePurchaseResponse(BillingResult billingResult) {
//            }
//        };
        final AcknowledgePurchaseResponseListener r3 = new AcknowledgePurchaseResponseListener() {
            @Override
            public void onAcknowledgePurchaseResponse(BillingResult billingResult) {
                // Your implementation here
            }
        };
        executeServiceRequest(new Runnable() {
            public void run() {
                AcknowledgePurchaseResponseListener r3;
                r3 = null;
                BillingManager.this.billingClient.acknowledgePurchase(AcknowledgePurchaseParams.newBuilder().setPurchaseToken(str).build(), r3);
            }
        });
    }

    public static class GameSku {
        public static List<String> inapp() {
            ArrayList arrayList = new ArrayList();
            arrayList.add("remove_ads");
            return arrayList;
        }
    }
}
