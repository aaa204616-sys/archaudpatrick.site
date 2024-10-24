package com.kids.colorandshapesBenTen;


import static com.kids.colorandshapesBenTen.ads.AdManager.ads;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.localbroadcastmanager.content.LocalBroadcastManager;

import com.android.billingclient.api.SkuDetails;
import com.google.android.play.core.appupdate.AppUpdateInfo;
import com.google.android.play.core.appupdate.AppUpdateManager;
import com.google.android.play.core.appupdate.AppUpdateManagerFactory;
import com.google.android.play.core.tasks.OnFailureListener;
import com.google.android.play.core.tasks.OnSuccessListener;
import com.google.firebase.messaging.FirebaseMessaging;
import com.kids.colorandshapesBenTen.ads.AdManager;
import com.kids.colorandshapesBenTen.ads.NewApp;
import com.kids.colorandshapesBenTen.constants.Config;
import com.kids.colorandshapesBenTen.constants.MyConstant;
import com.kids.colorandshapesBenTen.drawing.GridActivityColoringBook;
import com.kids.colorandshapesBenTen.flashcards.FlashCardCategory;
import com.kids.colorandshapesBenTen.games.GameCategory;
import com.kids.colorandshapesBenTen.media.MediaPlayerSoundAndMusic;
import com.kids.colorandshapesBenTen.media.MyMediaPlayer;
import com.kids.colorandshapesBenTen.tools.NetworkStats;
import com.kids.colorandshapesBenTen.tools.RedirectManager;
import com.kids.colorandshapesBenTen.tools.RemoveBackButton;
import com.kids.colorandshapesBenTen.util.FirebaseConfig;
import com.kids.colorandshapesBenTen.util.NotificationUtils;
import com.kids.colorandshapesBenTen.util.SharedPreference;
import com.onesignal.Continue;
import com.onesignal.OneSignal;
import com.onesignal.debug.LogLevel;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.net.URL;

public class MainActivity extends Activity implements View.OnClickListener, View.OnLongClickListener {
    /* access modifiers changed from: private */
    public static final String TAG = "MainActivity";
    public static Boolean isBuy = Boolean.FALSE;
    public static SharedPreference sharedPreference;
    public static SharedPreference sharedPreference_isShowNewApp;
    public static SharedPreference sharedPreference_never;
    /* access modifiers changed from: private */
    public int REQUEST_UPDATE = 1111;
    private final String SERVER_FILE = "youtube.txt";
    private final String SERVER_URL = "https://gunjanappstudios.com/wp-content/uploads/MoreappsAds/";
    AlertDialog alert;
    AppUpdateManager appUpdateManager = null;
    private ImageView back;
    BillingManager billingManager;
    private ImageView btnMoreApps;
    private ImageView btnRateUs;
    private ImageView btnShare;
    ImageView btnUnloack;
    ImageView buyButton;
    private ImageView coloringBook;
    private ImageView facebook;
    private ImageView flashCards;
    private ImageView games;
    private Intent i;
    Intent intent;
    public Boolean isProblem = Boolean.FALSE;
    public boolean isRateDialogeShow = false;
    private int length = 0;
    private BroadcastReceiver mRegistrationBroadcastReceiver;
    MediaPlayerSoundAndMusic mediaPlayerSoundAndMusic;
    private MediaPlayer mp;
    private MediaPlayer mp_welcome;
    MyMediaPlayer myMediaPlayer;
    Resources res;
    /* access modifiers changed from: private */
    public SharedPreference settingSp;
    SharedPreferences sharedPref;
    public boolean showAppsRelative = false;
    ImageView youtube;
    private static final String ONESIGNAL_APP_ID = "59317dad-c64a-450e-8aba-2560c264ea02";

    public void onCreate(Bundle bundle) {

        super.onCreate(bundle);
        // Verbose Logging set to help debug issues, remove before releasing your app.
        OneSignal.getDebug().setLogLevel(LogLevel.VERBOSE);

        // OneSignal Initialization
        OneSignal.initWithContext(this, ONESIGNAL_APP_ID);

        // requestPermission will show the native Android notification permission prompt.
        // NOTE: It's recommended to use a OneSignal In-App Message to prompt instead.
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
            OneSignal.getNotifications().requestPermission(true, Continue.with(r -> {
                if (r.isSuccess()) {
                    if (r.getData()) {
                        // `requestPermission` completed successfully and the user has accepted permission
                    }
                    else {
                        // `requestPermission` completed successfully but the user has rejected permission
                    }
                }
                else {
                    // `requestPermission` completed unsuccessfully, check `r.getThrowable()` for more info on the failure reason
                }
            }));
        }

        this.isRateDialogeShow = false;
        this.res = getResources();
        this.myMediaPlayer = new MyMediaPlayer(this);
        seReciverForPushNotification();
        if (sharedPreference_isShowNewApp == null) {
            PrintStream printStream = System.err;
            printStream.println("getDialogeNoShow object created:" + sharedPreference_isShowNewApp);
            sharedPreference_isShowNewApp = new SharedPreference(SharedPreference.PREFS_NAME_ISSHOWNEWAPP, SharedPreference.PREFS_KEY_ISSHOWNEWAPP);
        }
        if (this.settingSp == null) {
            this.settingSp = new SharedPreference(SharedPreference.PREFS_NAME_FIRST_TIME, SharedPreference.PREFS_KEY_FIRST_TIME);
        }
        new AdManager(this).start();

        if (sharedPreference_never == null) {
            PrintStream printStream2 = System.err;
            printStream2.println("getDialogeNoShow object created never:" + sharedPreference_never);
            sharedPreference_never = new SharedPreference(SharedPreference.PREFS_NAME_NS, SharedPreference.PREFS_KEY_NS);
        }
        if (sharedPreference == null) {
            sharedPreference = new SharedPreference("pref_name", "pref_key");
        }
        int value = sharedPreference.getValue(this);
        sharedPreference.save(this, value + 1);
        PrintStream printStream3 = System.out;
        printStream3.println("getDialogeNoShow::" + sharedPreference_isShowNewApp.getDialogNoShow());
        int value2 = sharedPreference_never.getValue(this);
        PrintStream printStream4 = System.out;
        printStream4.println("intValue never_show ::" + value2);
        if (value2 == 0 && value % 3 == 0 && value != 0) {
            showRateAppDialog();
        }
        setContentView(R.layout.activity_main);
        setRequestedOrientation(1);
        if (NetworkStats.isNetworkAvailable(this) && !this.isRateDialogeShow && MyConstant.showNewApp && !sharedPreference_isShowNewApp.getDialogNoShow() && AdManager.promoteMain != null) {
            Intent intent2 = new Intent(this, NewApp.class);
            this.intent = intent2;
            startActivity(intent2);
        }
        ImageView imageView = (ImageView) findViewById(R.id.back);
        this.back = imageView;
        imageView.setOnClickListener(this);
        ImageView imageView2 = (ImageView) findViewById(R.id.facebook);
        this.facebook = imageView2;
        imageView2.setOnClickListener(this);
        this.facebook.setOnLongClickListener(this);
        ImageView imageView3 = (ImageView) findViewById(R.id.btnShare);
        this.btnShare = imageView3;
        imageView3.setOnClickListener(this);
        this.btnShare.setOnLongClickListener(this);
        ImageView imageView4 = (ImageView) findViewById(R.id.btnRateUs);
        this.btnRateUs = imageView4;
        imageView4.setOnClickListener(this);
        this.btnRateUs.setOnLongClickListener(this);
        ImageView imageView5 = (ImageView) findViewById(R.id.flashcards);
        this.flashCards = imageView5;
        imageView5.setOnClickListener(this);
        ImageView imageView6 = (ImageView) findViewById(R.id.games);
        this.games = imageView6;
        imageView6.setOnClickListener(this);
        ImageView imageView7 = (ImageView) findViewById(R.id.coloringBook);
        this.coloringBook = imageView7;
        imageView7.setOnClickListener(this);
        ImageView imageView8 = (ImageView) findViewById(R.id.btnMoreApps);
        this.btnMoreApps = imageView8;
        imageView8.setOnClickListener(this);
        this.btnMoreApps.setOnLongClickListener(this);
        startButtonAnimation(this.btnMoreApps);
        this.mp = MediaPlayer.create(getBaseContext(), R.raw.click);
        ((InputMethodManager) getApplicationContext().getSystemService("input_method")).hideSoftInputFromWindow(getWindow().getDecorView().getWindowToken(), 2);
        this.billingManager = new BillingManager(this);
        ImageView imageView9 = (ImageView) findViewById(R.id.youtube);
        this.youtube = imageView9;
        imageView9.setOnClickListener(this);
        this.youtube.setOnLongClickListener(this);
        ImageView imageView10 = (ImageView) findViewById(R.id.btnRemoveAds);
        this.buyButton = imageView10;
        imageView10.setOnClickListener(this);
        this.buyButton.setOnLongClickListener(this);
        ImageView imageView11 = (ImageView) findViewById(R.id.btnUnlock);
        this.btnUnloack = imageView11;
        imageView11.setOnClickListener(this);
        this.btnUnloack.setOnLongClickListener(this);
        if (SharedPreference.getBuyChoise(this) > 0) {
            this.buyButton.setVisibility(8);
            this.btnUnloack.setVisibility(8);
        } else {
            this.buyButton.setVisibility(0);
            this.btnUnloack.setVisibility(0);
        }

        ShowDialog_first_time();
        new FirebaseConfig(this);
        readYoutubeLink();
        checkforUpdate();
        initialiseMainMusic();
    }

    private void initialiseMainMusic() {
        MediaPlayerSoundAndMusic mediaPlayerSoundAndMusic2 = new MediaPlayerSoundAndMusic();
        this.mediaPlayerSoundAndMusic = mediaPlayerSoundAndMusic2;
        mediaPlayerSoundAndMusic2.instializeMusic(this, R.raw.welcome);
    }

    private void readYoutubeLink() {
        new Thread(new Runnable() {
            public void run() {
                try {
                    URL url = new URL("https://gunjanappstudios.com/wp-content/uploads/MoreappsAds/youtube.txt");
                    Log.d(MainActivity.TAG, "url: https://gunjanappstudios.com/wp-content/uploads/MoreappsAds/youtube.txt");
                    StringBuilder sb = new StringBuilder();
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(url.openStream()));
                    while (true) {
                        String readLine = bufferedReader.readLine();
                        if (readLine != null) {
                            sb.append(readLine);
                        } else {
                            MyConstant.youtubeLink = sb.toString();
                            String access$000 = MainActivity.TAG;
                            Log.d(access$000, "run: " + sb);
                            return;
                        }
                    }
                } catch (Exception e) {
                    Log.d("AD_JSON", "json error: " + e);
                }
            }
        }).start();
    }

    private void ShowDialog_first_time() {
        Typeface createFromAsset = Typeface.createFromAsset(getAssets(), "english.ttf");
        if (this.settingSp.getFirstTime(this)) {
            final Dialog dialog = new Dialog(this);
            dialog.requestWindowFeature(1);
            dialog.setCancelable(false);
            dialog.setContentView(R.layout.first_time_dialog);
            ((TextView) dialog.findViewById(R.id.title)).setTypeface(createFromAsset);
            ((TextView) dialog.findViewById(R.id.desc)).setTypeface(createFromAsset);
            ((TextView) dialog.findViewById(R.id.link)).setTypeface(createFromAsset);
            TextView textView = (TextView) dialog.findViewById(R.id.link1);
            textView.setTypeface(createFromAsset);
            ((TextView) dialog.findViewById(R.id.desc1)).setTypeface(createFromAsset);
            textView.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse("http://gunjanappstudios.com/privacy-policy/"));
                    if (intent.resolveActivity(MainActivity.this.getPackageManager()) != null) {
                        MainActivity.this.startActivity(intent);
                    }
                }
            });
            ((ImageView) dialog.findViewById(R.id.dialogbtn_yes)).setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    dialog.dismiss();
                    MainActivity.this.settingSp.saveFirstTime(MainActivity.this, false);
                }
            });
            dialog.show();
        }
    }

    private void checkforUpdate() {
        if (NetworkStats.isNetworkAvailable(this) && !MyConstant.updateChecked) {
            MyConstant.updateChecked = true;
            AppUpdateManager create = AppUpdateManagerFactory.create(this);
            this.appUpdateManager = create;
            create.getAppUpdateInfo().addOnSuccessListener(new OnSuccessListener<AppUpdateInfo>() {
                public void onSuccess(AppUpdateInfo appUpdateInfo) {
                    if (appUpdateInfo.updateAvailability() == 2) {
                        Log.d(MainActivity.TAG, "checkforUpdate: Update Available");
                        if (appUpdateInfo.isUpdateTypeAllowed(0)) {
                            Log.d(MainActivity.TAG, "checkforUpdate:Flexible Update Allowed");
                            try {
                                AppUpdateManager appUpdateManager = MainActivity.this.appUpdateManager;
                                MainActivity mainActivity = MainActivity.this;
                                appUpdateManager.startUpdateFlowForResult(appUpdateInfo, 0, (Activity) mainActivity, mainActivity.REQUEST_UPDATE);
                                MainActivity.this.setUpUpdateProgressListner();
                            } catch (IntentSender.SendIntentException e) {
                                e.printStackTrace();
                            }
                        } else {
                            Log.d(MainActivity.TAG, "checkforUpdate: Update Not Available");
                        }
                    } else if (appUpdateInfo.installStatus() != 11) {
                        Log.d(MainActivity.TAG, "checkforUpdate: Update Not Available");
                    } else if (MainActivity.this.appUpdateManager != null) {
                        MainActivity.this.appUpdateManager.completeUpdate();
                    }
                }
            }).addOnFailureListener(new OnFailureListener() {
                public void onFailure(Exception exc) {
                    String access$000 = MainActivity.TAG;
                    Log.d(access$000, "onFailure: " + exc);
                }
            });
        }
    }

    /* access modifiers changed from: private */
    public void setUpUpdateProgressListner() {
//        AnonymousClass6 r0 = new InstallStateUpdatedListener() {
//            public void onStateUpdate(InstallState installState) {
//                if (installState.installStatus() == 11) {
//                    if (MainActivity.this.appUpdateManager != null) {
//                        MainActivity.this.appUpdateManager.completeUpdate();
//                    }
//                } else if (installState.installStatus() == 4 && MainActivity.this.appUpdateManager != null) {
//                    MainActivity.this.appUpdateManager.unregisterListener(MainActivity.this.installStateUpdatedListener);
//                }
//            }
//        };
//        this.installStateUpdatedListener = r0;
//        this.appUpdateManager.registerListener(r0);
    }

    /* access modifiers changed from: protected */
    public void onActivityResult(int i2, int i3, Intent intent2) {
        super.onActivityResult(i2, i3, intent2);
        if (i2 == this.REQUEST_UPDATE && i3 != -1) {
            Log.d("TAG", "Update flow failed! Result code: " + i3);
            Toast.makeText(this, "Cancelled!!", 0).show();
        }
    }

    private void seReciverForPushNotification() {
        this.mRegistrationBroadcastReceiver = new BroadcastReceiver() {
            public void onReceive(Context context, Intent intent) {
                if (intent.getAction().equals(Config.REGISTRATION_COMPLETE)) {
                    FirebaseMessaging.getInstance().subscribeToTopic(Config.TOPIC_GLOBAL);
                } else if (intent.getAction().equals(Config.PUSH_NOTIFICATION)) {
                    intent.getStringExtra("message");
                }
            }
        };
    }

    private void animateClick(View view) {
        view.startAnimation(AnimationUtils.loadAnimation(this, R.anim.pop_in_low));
    }

    /* access modifiers changed from: protected */
    public void onStart() {
        super.onStart();
    }

    public void onBackPressed() {
        this.myMediaPlayer.StopMp();
        showQuitAppDialog();
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        LocalBroadcastManager.getInstance(this).unregisterReceiver(this.mRegistrationBroadcastReceiver);
        super.onPause();
        this.mediaPlayerSoundAndMusic.pauseMainMusic();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        this.mediaPlayerSoundAndMusic.destroyMusic();
        this.myMediaPlayer.StopMp();
        super.onDestroy();
    }

    public boolean onLongClick(View view) {
        this.myMediaPlayer.playClickSound();
        switch (view.getId()) {
            case R.id.btnMoreApps /*2131230854*/:
                if ( ads == null) {
                    RedirectManager.moreApps(this);
                    break;
                }
                else {
                    // ads.showInter();
                    RedirectManager.moreApps(this);
                    break;
                }

            case R.id.btnRateUs /*2131230858*/:
                if (ads == null) {
                    sharedPreference_never.save(this, 1);
                    RedirectManager.rateUs(this);
                    break;
                }
                else {
                    // ads.showInter();
                    sharedPreference_never.save(this, 1);
                    RedirectManager.rateUs(this);
                    break;
                }

            case R.id.btnRemoveAds /*2131230859*/:
            case R.id.btnUnlock /*2131230862*/:
                if (ads != null) {
                    AdManager.ads.showReward();
                    if (!NetworkStats.isNetworkAvailable(this)) {
                        Toast.makeText(this, R.string.noInternet, 1).show();
                        break;
                    } else {
                        for (SkuDetails next : this.billingManager.mskuDetailsList) {
                            if (next.getSku().equals(BillingManager.ITEM_SKU_ADREMOVAL)) {
                                this.billingManager.initiatePurchageFlow(next);
                            }
                        }
                        break;
                    }
                }

            case R.id.btnShare /*2131230861*/:
                if (ads == null) {
                    shareApp(this);
                    break;
                }
                else {
                    // ads.showInter();
                    shareApp(this);
                    break;
                }

            case R.id.facebook /*2131230957*/:
                if (ads == null) {
                    RedirectManager.openFacebookURl(this);
                    break;
                }
                else {
                    // ads.showInter();
                    RedirectManager.openFacebookURl(this);
                    break;
                }

            case R.id.youtube /*2131231282*/:
                if (ads == null) {
                    RedirectManager.openYoutube(this);
                    break;
                }
                else {
                    // ads.showInter();
                    RedirectManager.openYoutube(this);
                    break;
                }

        }
        return true;
    }

    public void onClick(View view) {
        view.setFocusableInTouchMode(true);
        view.requestFocus();
        view.setFocusableInTouchMode(false);
        animateClick(view);
        this.myMediaPlayer.StopMp();
        this.myMediaPlayer.playSound(R.raw.click);
        switch (view.getId()) {
            case R.id.back /*2131230829*/:
                if ( ads == null) {
                    showQuitAppDialog();
                    return;
                }
                else {
                    // ads.showInter();
                    return;
                }

            case R.id.btnMoreApps /*2131230854*/:
            case R.id.btnRateUs /*2131230858*/:
            case R.id.btnRemoveAds /*2131230859*/:
            case R.id.btnShare /*2131230861*/:
            case R.id.btnUnlock /*2131230862*/:
            case R.id.facebook /*2131230957*/:
                if ( ads == null) {
                    Toast.makeText(this, R.string.longpress, 1).show();
                    return;
                }
                else {
                    ads.showReward();
                    Toast.makeText(this, R.string.longpress, 1).show();
                    return;
                }

            case R.id.coloringBook /*2131230898*/:
                if (ads == null) {
                    finish();
                    Intent intent2 = new Intent(this, GridActivityColoringBook.class);
                    this.intent = intent2;
                    startActivity(intent2);
                    return;
                }
                else {
                    // ads.showInter();
                    finish();
                    Intent intent2 = new Intent(this, GridActivityColoringBook.class);
                    this.intent = intent2;
                    startActivity(intent2);
                    return;
                }

            case R.id.flashcards /*2131230965*/:
                if ( ads == null){
                    finish();
                    Intent intent3 = new Intent(this, FlashCardCategory.class);
                    this.intent = intent3;
                    startActivity(intent3);
                    return;
                }
                else {
                    // ads.showInter();
                    finish();
                    Intent intent3 = new Intent(this, FlashCardCategory.class);
                    this.intent = intent3;
                    startActivity(intent3);
                    return;
                }

            case R.id.games /*2131230970*/:
                if (ads == null) {
                    finish();
                    Intent intent4 = new Intent(this, GameCategory.class);
                    this.intent = intent4;
                    startActivity(intent4);
                    return;
                }
                else {
                    // ads.showInter();
                    finish();
                    Intent intent4 = new Intent(this, GameCategory.class);
                    this.intent = intent4;
                    startActivity(intent4);
                    return;
                }

            case R.id.youtube /*2131231282*/:
                if ( ads == null) {
                    Toast.makeText(this, getString(R.string.long_press), 0).show();
                    return;
                }
                else {
                    // ads.showInter();
                    Toast.makeText(this, getString(R.string.long_press), 0).show();
                    return;
                }

            default:
                return;
        }
    }

    public void playClickSound() {
        this.myMediaPlayer.playSound(R.raw.click);
    }

    public static void shareApp(Context context) {
        String packageName = context.getPackageName();
        Intent intent2 = new Intent();
        intent2.setAction("android.intent.action.SEND");
        intent2.putExtra("android.intent.extra.SUBJECT", "Kids Color and Shapes With Coloring Book");
        intent2.putExtra("android.intent.extra.TEXT", "Try this awesome kids game: https://play.google.com/store/apps/details?id=" + packageName);
        intent2.setType("text/plain");
        ads.showReward();
        context.startActivity(intent2);
    }

    private void showQuitAppDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this, R.style.NoTitleDialog);
        builder.setMessage(R.string.message).setPositiveButton(R.string.yes, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialogInterface, int i) {
                MainActivity.this.myMediaPlayer.playClickSound();
                MainActivity.this.finishAffinity();
                Process.killProcess(Process.myPid());
                System.exit(0);
            }
        }).setNegativeButton(R.string.no, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialogInterface, int i) {
                MainActivity.this.myMediaPlayer.playClickSound();
                dialogInterface.dismiss();
            }
        }).setNeutralButton(R.string.moreapp, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialogInterface, int i) {
                MainActivity.this.myMediaPlayer.playClickSound();
                dialogInterface.dismiss();
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://search?q=pub:GunjanApps Studios"));
                if (intent.resolveActivity(MainActivity.this.getPackageManager()) != null) {
                    // ads.showInter();
                    MainActivity.this.startActivity(intent);
                }
            }
        });
        builder.create().show();
    }

    private void startButtonAnimation(ImageView imageView) {
        Animation loadAnimation = AnimationUtils.loadAnimation(this, R.anim.zoomin_zoomout_coloringbook);
        loadAnimation.setDuration(500);
        imageView.startAnimation(loadAnimation);
    }

    private void showRateAppDialog() {
        this.isRateDialogeShow = true;
        AlertDialog.Builder builder = new AlertDialog.Builder(this, R.style.NoTitleDialog);
        builder.setTitle(R.string.rate_title);
        builder.setMessage(R.string.rate_app_str).setPositiveButton(R.string.yes_rate, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialogInterface, int i) {
                MainActivity.sharedPreference_never.save(MainActivity.this, 1);
                dialogInterface.dismiss();
                RedirectManager.rateUs(MainActivity.this);
            }
        }).setNegativeButton(R.string.later, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).setNeutralButton(R.string.never, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialogInterface, int i) {
                MainActivity.sharedPreference_never.save(MainActivity.this, 1);
                dialogInterface.dismiss();
            }
        });
        builder.create().show();
    }

    public void onStop() {
        super.onStop();
        this.myMediaPlayer.StopMp();
        this.mediaPlayerSoundAndMusic.pauseMainMusic();
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        this.mediaPlayerSoundAndMusic.startMainMusic();
        RemoveBackButton.hideBackButtonBar(this);
        if (SharedPreference.getBuyChoise(this) > 0) {
            isBuy = Boolean.TRUE;
        }
        LocalBroadcastManager.getInstance(this).registerReceiver(this.mRegistrationBroadcastReceiver, new IntentFilter(Config.REGISTRATION_COMPLETE));
        LocalBroadcastManager.getInstance(this).registerReceiver(this.mRegistrationBroadcastReceiver, new IntentFilter(Config.PUSH_NOTIFICATION));
        NotificationUtils.clearNotifications(getApplicationContext());
    }
}
