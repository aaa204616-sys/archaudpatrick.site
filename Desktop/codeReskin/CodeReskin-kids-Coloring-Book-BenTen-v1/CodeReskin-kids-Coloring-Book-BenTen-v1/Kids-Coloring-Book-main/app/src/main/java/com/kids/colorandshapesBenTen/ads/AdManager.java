package com.kids.colorandshapesBenTen.ads;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

import androidx.browser.trusted.sharing.ShareTarget;

import com.example.multiads.MultiAds;
import com.kids.colorandshapesBenTen.MainActivity;
import com.kids.colorandshapesBenTen.tools.NetworkStats;
import com.kids.colorandshapesBenTen.util.SharedPreference;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class AdManager {
    public static String appStoreURI;
    public static String devStoreURI;
    public static String promoteAppName;
    public static int promoteCode;
    public static String promoteLink;
    public static Bitmap promoteMain;
    public  static MultiAds ads;
    MainActivity activity;
    ExecutorService executor = Executors.newSingleThreadExecutor();
    String fileNameEN = "f_colorsandshapes4.txt";
    Handler handler = new Handler(Looper.getMainLooper());
    String serverDialogURL = "https://gunjanappstudios.com/wp-content/uploads/AdManagerInterstitial/";

    public AdManager(MainActivity mainActivity) {
        this.activity = mainActivity;
        ads = new MultiAds(mainActivity);

        checkGooglePlayInstalled();
        if (Build.VERSION.SDK_INT <= 19) {
            this.serverDialogURL = "http://gunjanappstudios.com/wp-content/uploads/AdManagerInterstitial/";
        } else {
            this.serverDialogURL = "https://gunjanappstudios.com/wp-content/uploads/AdManagerInterstitial/";
        }
    }

    public void start() {
        final String jsonId = "19wSliy5z0Vbs6bkw3PaC9RCCIxHcOUY-";
        final String url = "https://drive.google.com/uc?export=download&id=" + jsonId;
//            final  String url = "https://com-own-freediamond-default-rtdb.firebaseio.com/.json";
        ads.initializeAds(url, () -> {
            Log.e(MultiAds.TAG, "FAILED TO INITIALIZE ADS");
        }, () -> {

        this.executor.execute(new Runnable() {
            public void run() {
                if (NetworkStats.isNetworkAvailable(AdManager.this.activity)) {
                    AdManager.this.readDialogGameFile();
                    AdManager.this.downloadDialogImages();
                }
                AdManager.this.handler.post(new Runnable() {
                    public void run() {
                        if (NetworkStats.isNetworkAvailable(AdManager.this.activity)) {
                            if (AdManager.promoteCode != SharedPreference.getPromoteCode(AdManager.this.activity)) {
                                MainActivity.sharedPreference_isShowNewApp.setDialogNoShow(false);
                            }
                            SharedPreference.setPromoteCode(AdManager.this.activity, AdManager.promoteCode);
                        }
                    }
                });

            }
        });
        });

    }


    public void readDialogGameFile() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new URL(this.serverDialogURL + this.fileNameEN).openStream()));
            Random random = new Random();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int parseInt = Integer.parseInt(bufferedReader.readLine());
            System.err.println("getDialogeNoShow reading flag:" + parseInt);
            if (parseInt == 0) {
                promoteCode = Integer.parseInt(bufferedReader.readLine());
                System.err.println("getDialogeNoShow reading:" + promoteCode);
                bufferedReader.readLine();
                int parseInt2 = Integer.parseInt(bufferedReader.readLine());
                int i = parseInt2;
                while (true) {
                    int i2 = i - 1;
                    if (i <= 0) {
                        break;
                    }
                    arrayList.add(bufferedReader.readLine());
                    i = i2;
                }
                int i3 = parseInt2;
                while (true) {
                    int i4 = i3 - 1;
                    if (i3 > 0) {
                        arrayList2.add(bufferedReader.readLine());
                        i3 = i4;
                    } else {
                        int nextInt = random.nextInt(parseInt2);
                        promoteAppName = (String) arrayList2.get(nextInt);
                        promoteLink = (String) arrayList.get(nextInt);
                        return;
                    }
                }
            } else {
                promoteCode = parseInt;
                System.err.println("getDialogeNoShow reading 2:" + promoteCode);
                String readLine = bufferedReader.readLine();
                promoteAppName = readLine;
                promoteLink = readLine;
            }
        } catch (Exception unused) {
        }
    }

    public void downloadDialogImages() {
        if (promoteAppName != "") {
            promoteMain = downloadImage(this.serverDialogURL + promoteAppName + ".png");
            PrintStream printStream = System.err;
            printStream.println("getDialogeNoShow png image:" + promoteMain);
            if (promoteMain == null) {
                MainActivity.sharedPreference_isShowNewApp.setDialogNoShow(true);
            }
        }
    }

    private InputStream openHttpConnection(String str) throws IOException {
        URLConnection openConnection = new URL(str).openConnection();
        if (openConnection instanceof HttpURLConnection) {
            try {
                HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
                httpURLConnection.setAllowUserInteraction(false);
                httpURLConnection.setInstanceFollowRedirects(true);
                httpURLConnection.setRequestMethod(ShareTarget.METHOD_GET);
                httpURLConnection.connect();
                if (httpURLConnection.getResponseCode() == 200) {
                    return httpURLConnection.getInputStream();
                }
                return null;
            } catch (Exception unused) {
                throw new IOException("Error connecting");
            }
        } else {
            throw new IOException("Not an HTTP connection");
        }
    }

    private Bitmap downloadImage(String str) {
        try {
            InputStream openHttpConnection = openHttpConnection(str);
            if (openHttpConnection == null) {
                return null;
            }
            Bitmap decodeStream = BitmapFactory.decodeStream(openHttpConnection);
            openHttpConnection.close();
            return decodeStream;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    private void checkGooglePlayInstalled() {
        try {
            this.activity.getPackageManager().getPackageInfo("com.android.vending", 0);
            appStoreURI = "market://details?id=";
            devStoreURI = "market://search?q=pub:GunjanApps Studios";
        } catch (Exception unused) {
            appStoreURI = "http://play.google.com/store/apps/details?id=";
            devStoreURI = "http://play.google.com/store/search?q=GunjanApps Studios";
        }
    }
}
