package com.kids.colorandshapesBenTen.ads;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import com.kids.colorandshapesBenTen.MainActivity;
import com.kids.colorandshapesBenTen.R;
import com.kids.colorandshapesBenTen.constants.MyConstant;
import com.kids.colorandshapesBenTen.media.MyMediaPlayer;
import com.kids.colorandshapesBenTen.tools.RedirectManager;
import com.kids.colorandshapesBenTen.util.SharedPreference;
import java.io.PrintStream;

public class NewApp extends Activity implements View.OnClickListener {
    public MainActivity activity;
    private ImageView btnCancel;
    private ImageView btnNever;
    private ImageView btnYes;
    private ImageView iv;
    MyMediaPlayer mediaPlayer;
    private SharedPreference sharedPreference_isShowNewApp;

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        MyConstant.showNewApp = false;
        setContentView(R.layout.newapp);
        ImageView imageView = (ImageView) findViewById(R.id.imageView);
        this.iv = imageView;
        imageView.setImageBitmap(AdManager.promoteMain);
        ImageView imageView2 = (ImageView) findViewById(R.id.btnYes);
        this.btnYes = imageView2;
        imageView2.setOnClickListener(this);
        startButtonAnimation(this.btnYes);
        ImageView imageView3 = (ImageView) findViewById(R.id.btnNever);
        this.btnNever = imageView3;
        imageView3.setOnClickListener(this);
        ImageView imageView4 = (ImageView) findViewById(R.id.btnCancel);
        this.btnCancel = imageView4;
        imageView4.setOnClickListener(this);
        PrintStream printStream = System.err;
        printStream.println("promo code::" + AdManager.promoteCode);
        this.mediaPlayer = new MyMediaPlayer(this);
        if (this.sharedPreference_isShowNewApp == null) {
            PrintStream printStream2 = System.err;
            printStream2.println("getDialogeNoShow object created:" + this.sharedPreference_isShowNewApp);
            this.sharedPreference_isShowNewApp = new SharedPreference(SharedPreference.PREFS_NAME_ISSHOWNEWAPP, SharedPreference.PREFS_KEY_ISSHOWNEWAPP);
        }
    }

    private void animateClick(View view) {
        view.startAnimation(AnimationUtils.loadAnimation(this, R.anim.pop_in_low));
    }

    public void onClick(View view) {
        animateClick(view);
        this.mediaPlayer.playClickSound();
        int id = view.getId();
        if (id == R.id.btnCancel) {
            finish();
        } else if (id == R.id.btnNever) {
            this.sharedPreference_isShowNewApp.setDialogNoShow(true);
            finish();
        } else if (id == R.id.btnYes) {
            PrintStream printStream = System.err;
            printStream.println("promolink:" + AdManager.promoteLink);
            this.sharedPreference_isShowNewApp.setDialogNoShow(true);
            finish();
            RedirectManager.showAppInStore(this, AdManager.promoteLink);
        }
    }

    private void startButtonAnimation(ImageView imageView) {
        Animation loadAnimation = AnimationUtils.loadAnimation(this, R.anim.zoomin_zoomout_coloringbook);
        loadAnimation.setDuration(800);
        imageView.startAnimation(loadAnimation);
    }
}
