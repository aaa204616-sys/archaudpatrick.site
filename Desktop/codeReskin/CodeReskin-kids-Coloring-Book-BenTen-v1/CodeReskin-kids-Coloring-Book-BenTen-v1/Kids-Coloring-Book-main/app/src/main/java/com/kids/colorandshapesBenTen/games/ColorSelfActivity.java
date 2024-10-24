package com.kids.colorandshapesBenTen.games;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;

import com.kids.colorandshapesBenTen.R;

import com.kids.colorandshapesBenTen.media.MyMediaPlayer;
import com.kids.colorandshapesBenTen.tools.RemoveBackButton;
import com.kids.colorandshapesBenTen.util.SharedPreference;
import java.util.Random;

public class ColorSelfActivity extends Activity implements View.OnClickListener {
    private Animation anim;
    private ImageView btnExit;
    private ImageView btnHome;
    private Button button_black;
    private Button button_blue;
    private Button button_brown;
    private Button button_green;
    private Button button_orange;
    private Button button_pink;
    private Button button_purple;
    private Button button_red;
    private Button button_white;
    private Button button_yellow;
    private Typeface font;
    private Intent i;
    private Intent intent;
    protected int length;
    private LinearLayout llTop;
    /* access modifiers changed from: private */
    public LinearLayout llTop2;
    private LinearLayout llTopOuter;
    MyMediaPlayer mediaPlayer;
    private MediaPlayer mp;
    private Random random;
    Resources res;
    float speechRateValue;

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.length = 0;
        setRequestedOrientation(1);
        setContentView(R.layout.color_self);
        this.mediaPlayer = new MyMediaPlayer(this);
        speakWords("learn_colors");
        this.res = getResources();
        this.speechRateValue = getFloatvalue();
        this.llTopOuter = (LinearLayout) findViewById(R.id.llTopOuter);
        this.llTop = (LinearLayout) findViewById(R.id.llTop);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.llTop2);
        this.llTop2 = linearLayout;
        linearLayout.setBackgroundResource(R.drawable.transparent);
        this.button_black = (Button) findViewById(R.id.button_black);
        this.button_blue = (Button) findViewById(R.id.button_blue);
        this.button_brown = (Button) findViewById(R.id.button_brown);
        this.button_green = (Button) findViewById(R.id.button_green);
        this.button_orange = (Button) findViewById(R.id.button_orange);
        this.button_pink = (Button) findViewById(R.id.button_pink);
        this.button_purple = (Button) findViewById(R.id.button_purple);
        this.button_red = (Button) findViewById(R.id.button_red);
        this.button_yellow = (Button) findViewById(R.id.button_yellow);
        this.button_white = (Button) findViewById(R.id.button_white);
        this.button_black.setOnClickListener(this);
        this.button_blue.setOnClickListener(this);
        this.button_brown.setOnClickListener(this);
        this.button_green.setOnClickListener(this);
        this.button_orange.setOnClickListener(this);
        this.button_pink.setOnClickListener(this);
        this.button_purple.setOnClickListener(this);
        this.button_red.setOnClickListener(this);
        this.button_yellow.setOnClickListener(this);
        this.button_white.setOnClickListener(this);
        ImageView imageView = (ImageView) findViewById(R.id.btnExit);
        this.btnExit = imageView;
        imageView.setOnClickListener(this);
        this.llTopOuter.setOnClickListener(this);
        this.font = Typeface.createFromAsset(getAssets(), "english.ttf");
        Animation loadAnimation = AnimationUtils.loadAnimation(this, R.anim.shake_shapes);
        this.anim = loadAnimation;
        loadAnimation.setDuration(320);
        setupAD();
    }

    private void setupAD() {

        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.adContainer);
        if (SharedPreference.getBuyChoise(this) == 0) {
            
        } else {
            frameLayout.setVisibility(8);
        }
    }

    /* access modifiers changed from: private */
    public void finishActivity() {

        this.mediaPlayer.StopMp();
        finish();
    }

    public void onClick(View view) {
        view.setFocusableInTouchMode(true);
        view.requestFocus();
        view.setFocusableInTouchMode(false);
        this.mediaPlayer.StopMp();
        this.mediaPlayer.playSound(R.raw.appear);
        int id = view.getId();
        if (id == R.id.btnExit) {
            this.mediaPlayer.StopMp();
            this.mediaPlayer.playSound(R.raw.click);
            startButtonAnimation(this.btnExit);
        } else if (id != R.id.llTopOuter) {
            switch (id) {
                case R.id.button_black /*2131230865*/:
                    this.button_black.startAnimation(this.anim);
                    this.llTop.setBackgroundColor(getResources().getColor(R.color.black1));
                    speakWords("color_black");
                    return;
                case R.id.button_blue /*2131230866*/:
                    this.button_blue.startAnimation(this.anim);
                    this.llTop.setBackgroundColor(getResources().getColor(R.color.blue1));
                    speakWords("color_blue");
                    return;
                case R.id.button_brown /*2131230867*/:
                    this.button_brown.startAnimation(this.anim);
                    this.llTop.setBackgroundColor(getResources().getColor(R.color.brown1));
                    speakWords("color_brown");
                    return;
                case R.id.button_green /*2131230868*/:
                    this.button_green.startAnimation(this.anim);
                    this.llTop.setBackgroundColor(getResources().getColor(R.color.green1));
                    speakWords("color_green");
                    return;
                case R.id.button_orange /*2131230869*/:
                    this.button_orange.startAnimation(this.anim);
                    this.llTop.setBackgroundColor(getResources().getColor(R.color.orange1));
                    speakWords("color_orange");
                    return;
                case R.id.button_pink /*2131230870*/:
                    this.button_pink.startAnimation(this.anim);
                    this.llTop.setBackgroundColor(getResources().getColor(R.color.pink1));
                    speakWords("color_pink");
                    return;
                case R.id.button_purple /*2131230871*/:
                    this.button_purple.startAnimation(this.anim);
                    this.llTop.setBackgroundColor(getResources().getColor(R.color.purple1));
                    speakWords("color_purple");
                    return;
                case R.id.button_red /*2131230872*/:
                    this.button_red.startAnimation(this.anim);
                    this.llTop.setBackgroundColor(getResources().getColor(R.color.red1));
                    speakWords("color_red");
                    return;
                case R.id.button_white /*2131230873*/:
                    this.button_white.startAnimation(this.anim);
                    this.llTop.setBackgroundColor(getResources().getColor(R.color.white1));
                    speakWords("color_white");
                    return;
                case R.id.button_yellow /*2131230874*/:
                    this.button_yellow.startAnimation(this.anim);
                    this.llTop.setBackgroundColor(getResources().getColor(R.color.yellow1));
                    speakWords("color_yellow");
                    return;
                default:
                    return;
            }
        } else {
            this.llTop2.setBackgroundResource(getRandomTexture());
            new Handler().postDelayed(new Runnable() {
                public void run() {
                    ColorSelfActivity.this.llTop2.setBackgroundResource(R.drawable.transparent);
                }
            }, 500);
            this.mediaPlayer.playMonsterRandomSound();
        }
    }

    public int getRandomTexture() {
        Random random2 = new Random();
        this.random = random2;
        int nextInt = random2.nextInt(5) + 1;
        if (nextInt == 1) {
            return R.drawable.patterncircle;
        }
        if (nextInt == 2) {
            return R.drawable.patternlines;
        }
        if (nextInt != 4) {
            return nextInt != 5 ? R.drawable.patternzigzag : R.drawable.patternzigzag2;
        }
        return R.drawable.patternlines2;
    }

    private void startButtonAnimation(ImageView imageView) {
        Animation loadAnimation = AnimationUtils.loadAnimation(this, R.anim.bounce);
        loadAnimation.setDuration(320);
        loadAnimation.setAnimationListener(new Animation.AnimationListener() {
            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
            }

            public void onAnimationEnd(Animation animation) {
                ColorSelfActivity.this.finishActivity();
            }
        });
        imageView.startAnimation(loadAnimation);
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        RemoveBackButton.hideBackButtonBar(this);
    }

    public void onBackPressed() {
        finishActivity();
    }

    public void playClickSound() {
        this.mediaPlayer.StopMp();
        this.mediaPlayer.playSound(R.raw.click);
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        super.onPause();
    }

    /* access modifiers changed from: protected */
    public void onStop() {
        super.onStop();
        this.mediaPlayer.StopMp();
    }

    public float getFloatvalue() {
        TypedValue typedValue = new TypedValue();
        this.res.getValue(R.dimen.speech_rate, typedValue, true);
        return typedValue.getFloat();
    }

    private void speakWords(String str) {
        int identifier = getBaseContext().getResources().getIdentifier(str, "raw", getBaseContext().getPackageName());
        if (identifier != 0) {
            this.mediaPlayer.StopMp();
            this.mediaPlayer.playSound(identifier);
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (isXLargeScreen(this)) {
            setRequestedOrientation(1);
        } else {
            setRequestedOrientation(1);
        }
    }

    public static boolean isXLargeScreen(Context context) {
        return (context.getResources().getConfiguration().screenLayout & 15) >= 3;
    }
}
