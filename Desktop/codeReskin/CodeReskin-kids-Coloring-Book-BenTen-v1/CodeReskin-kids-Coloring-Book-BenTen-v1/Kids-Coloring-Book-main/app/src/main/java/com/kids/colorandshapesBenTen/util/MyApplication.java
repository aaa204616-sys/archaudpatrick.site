package com.kids.colorandshapesBenTen.util;

import android.content.Context;
import androidx.multidex.MultiDexApplication;

public class MyApplication extends MultiDexApplication {
    private static Context context;

    public void onCreate() {
        super.onCreate();
        context = getApplicationContext();
    }

    public static Context getAppContext() {
        return context;
    }
}
