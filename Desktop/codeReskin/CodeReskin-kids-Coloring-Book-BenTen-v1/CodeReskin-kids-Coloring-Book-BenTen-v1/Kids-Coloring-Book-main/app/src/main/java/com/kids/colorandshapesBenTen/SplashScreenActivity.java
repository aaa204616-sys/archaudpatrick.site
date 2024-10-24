package com.kids.colorandshapesBenTen;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import com.kids.colorandshapesBenTen.tools.RemoveBackButton;

public class SplashScreenActivity extends Activity implements Animation.AnimationListener {
    Animation fade_animation;
    ImageView logo;
    TextView tv_version;

    public void onAnimationRepeat(Animation animation) {
    }

    public void onAnimationStart(Animation animation) {
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {

        super.onCreate(bundle);

        requestWindowFeature(1);
        getWindow().setFlags(1024, 1024);
        setContentView(R.layout.activity_splash_screen);


        this.logo = (ImageView) findViewById(R.id.logo);
        Typeface createFromAsset = Typeface.createFromAsset(getAssets(), "english.ttf");
        TextView textView = (TextView) findViewById(R.id.version);
        this.tv_version = textView;
        textView.setTypeface(createFromAsset);
        this.tv_version.setText("v2.3");
        Animation loadAnimation = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.blink);
        this.fade_animation = loadAnimation;
        loadAnimation.setAnimationListener(this);
        this.logo.startAnimation(this.fade_animation);

    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        RemoveBackButton.hideBackButtonBar(this);
    }

    public void onAnimationEnd(Animation animation) {
        if (animation == this.fade_animation) {

            new Handler().postDelayed(new Runnable() {
                public void run() {
//                    if (ads != null) {
                        SplashScreenActivity.this.startActivity(new Intent(SplashScreenActivity.this, MainActivity.class));
                        SplashScreenActivity.this.finish();
//                    }
                }
            }, 1000);


        }
    }
}
