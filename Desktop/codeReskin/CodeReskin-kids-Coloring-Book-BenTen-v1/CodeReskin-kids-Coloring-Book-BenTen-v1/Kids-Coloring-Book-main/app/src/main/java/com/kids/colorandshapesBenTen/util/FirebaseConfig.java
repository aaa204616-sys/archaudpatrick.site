package com.kids.colorandshapesBenTen.util;

import android.app.Activity;
import android.content.Context;
import android.util.Log;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings;
import com.kids.colorandshapesBenTen.R;
import com.kids.colorandshapesBenTen.constants.MyConstant;

public class FirebaseConfig {
    private final String TAG = "FirebaseConfig";
    private Context con;
    private FirebaseRemoteConfig mFirebaseRemoteConfig;

    public FirebaseConfig(Context context) {
        this.con = context;
        if (!FirebaseApp.getApps(context).isEmpty()) {
            this.mFirebaseRemoteConfig = FirebaseRemoteConfig.getInstance();
        }
        try {
            this.mFirebaseRemoteConfig.setConfigSettingsAsync(new FirebaseRemoteConfigSettings.Builder().setMinimumFetchIntervalInSeconds(3600).build());
            this.mFirebaseRemoteConfig.setDefaultsAsync((int) R.xml.remote_config_defaults);
            fetchConfigData();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void fetchConfigData() {
        try {
            this.mFirebaseRemoteConfig.fetchAndActivate().addOnCompleteListener((Activity) this.con, new OnCompleteListener<Boolean>() {
                public void onComplete(Task<Boolean> task) {
                    if (task.isSuccessful()) {
                        boolean booleanValue = task.getResult().booleanValue();
                        Log.d("FirebaseConfig", "Config params updated: " + booleanValue);
                    }
//                    FirebaseConfig.this.getConfigData();
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void getConfigData() {
        try {
//            MyConstant.moreAppLink = this.mFirebaseRemoteConfig.getString("moreapps_link");
            Log.d("FirebaseConfig", "getConfigData: moreApp " + MyConstant.moreAppLink);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
