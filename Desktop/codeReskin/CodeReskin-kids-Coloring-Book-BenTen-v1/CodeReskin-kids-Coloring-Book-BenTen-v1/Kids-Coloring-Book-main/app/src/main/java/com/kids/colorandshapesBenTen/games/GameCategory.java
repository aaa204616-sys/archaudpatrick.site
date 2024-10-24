package com.kids.colorandshapesBenTen.games;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;

import com.facebook.ads.Ad;
import com.kids.colorandshapesBenTen.MainActivity;
import com.kids.colorandshapesBenTen.R;
import com.kids.colorandshapesBenTen.ads.AdManager;
import com.kids.colorandshapesBenTen.constants.MyConstant;
import com.kids.colorandshapesBenTen.media.MediaPlayerSoundAndMusic;
import com.kids.colorandshapesBenTen.media.MyMediaPlayer;
import com.kids.colorandshapesBenTen.tools.RemoveBackButton;
import com.kids.colorandshapesBenTen.util.SharedPreference;

public class GameCategory extends Activity implements View.OnClickListener {
    public static Activity context;
    private ImageView btnExit;
    private ImageView flashcardsColors;
    private ImageView flashcardsShapes;
    private Intent i;
    private Intent intent;
    private ImageView ivGame1;
    private ImageView ivGame2;
    private ImageView ivGame3;
    private ImageView ivGame4;
    private ImageView ivGame5;
    private ImageView ivGame6;
    private ImageView ivGame7;
    private ImageView ivGame8;
    private ImageView lock3;
    private ImageView lock4;
    private ImageView lock5;
    private ImageView lock6;
    private MyMediaPlayer mediaPlayer;
    private MediaPlayerSoundAndMusic mediaPlayerSoundAndMusic;

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.game_category);
        context = this;
        setRequestedOrientation(1);
        setMediaPlayer();
        getLayoutIds();
        setMenuResource();
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        RemoveBackButton.hideBackButtonBar(this);
        this.mediaPlayerSoundAndMusic.startMainMusic();
    }

    private void setMenuResource() {
        if (SharedPreference.getBuyChoise(this) == 0) {
            this.lock3.setVisibility(0);
            this.lock4.setVisibility(0);
            this.lock5.setVisibility(0);
            this.lock6.setVisibility(0);
            return;
        }
        this.lock3.setVisibility(4);
        this.lock4.setVisibility(4);
        this.lock5.setVisibility(4);
        this.lock6.setVisibility(4);
    }

    private void setMediaPlayer() {
        this.mediaPlayer = new MyMediaPlayer(this);
        MediaPlayerSoundAndMusic mediaPlayerSoundAndMusic2 = new MediaPlayerSoundAndMusic();
        this.mediaPlayerSoundAndMusic = mediaPlayerSoundAndMusic2;
        mediaPlayerSoundAndMusic2.instializeMusic(this, R.raw.welcome);
    }

    private void getLayoutIds() {
        this.lock3 = (ImageView) findViewById(R.id.lock3);
        this.lock4 = (ImageView) findViewById(R.id.lock4);
        this.lock5 = (ImageView) findViewById(R.id.lock5);
        this.lock6 = (ImageView) findViewById(R.id.lock6);
        ImageView imageView = (ImageView) findViewById(R.id.ivGame1);
        this.ivGame1 = imageView;
        imageView.setOnClickListener(this);
        ImageView imageView2 = (ImageView) findViewById(R.id.ivGame2);
        this.ivGame2 = imageView2;
        imageView2.setOnClickListener(this);
        ImageView imageView3 = (ImageView) findViewById(R.id.ivGame3);
        this.ivGame3 = imageView3;
        imageView3.setOnClickListener(this);
        ImageView imageView4 = (ImageView) findViewById(R.id.ivGame4);
        this.ivGame4 = imageView4;
        imageView4.setOnClickListener(this);
        ImageView imageView5 = (ImageView) findViewById(R.id.ivGame5);
        this.ivGame5 = imageView5;
        imageView5.setOnClickListener(this);
        ImageView imageView6 = (ImageView) findViewById(R.id.ivGame6);
        this.ivGame6 = imageView6;
        imageView6.setOnClickListener(this);
        ImageView imageView7 = (ImageView) findViewById(R.id.ivGame7);
        this.ivGame7 = imageView7;
        imageView7.setOnClickListener(this);
        ImageView imageView8 = (ImageView) findViewById(R.id.ivGame8);
        this.ivGame8 = imageView8;
        imageView8.setOnClickListener(this);
        ImageView imageView9 = (ImageView) findViewById(R.id.btnExit);
        this.btnExit = imageView9;
        imageView9.setOnClickListener(this);
    }

    /* access modifiers changed from: private */
    public void finishActivity() {
        MyConstant.showNewApp = true;
        Intent intent2 = new Intent(this, MainActivity.class);
        this.intent = intent2;
        intent2.addFlags(67108864);
        startActivity(this.intent);
        finish();
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_left);
    }

    private void animateClick(View view) {
        view.startAnimation(AnimationUtils.loadAnimation(this, R.anim.pop_in_low));
    }

    public void onClick(View view) {
        animateClick(view);
        view.setFocusableInTouchMode(true);
        view.requestFocus();
        view.setFocusableInTouchMode(false);
        this.mediaPlayer.StopMp();
        this.mediaPlayer.playSound(R.raw.click);
        int id = view.getId();
        if (id != R.id.btnExit) {
            switch (id) {
                case R.id.ivGame1 /*2131231046*/:
                    if (AdManager.ads == null) {
                        Intent intent2 = new Intent(this, ShapAutoActivity.class);
                        this.i = intent2;
                        startActivity(intent2);
                        return;
                    }
                    else {
                        AdManager.ads.showInter();
                        Intent intent2 = new Intent(this, ShapAutoActivity.class);
                        this.i = intent2;
                        startActivity(intent2);
                        return;
                    }


                case R.id.ivGame2 /*2131231047*/:
                    if (AdManager.ads == null) {
                        Intent intent3 = new Intent(this, ColorSelfActivity.class);
                        this.i = intent3;
                        startActivity(intent3);
                        return;
                    }
                    else {
                        AdManager.ads.showInter();
                        Intent intent3 = new Intent(this, ColorSelfActivity.class);
                        this.i = intent3;
                        startActivity(intent3);
                        return;
                    }


                case R.id.ivGame3 /*2131231048*/:
                    if ( AdManager.ads == null){
                        Intent intent4 = new Intent(this, ShapeMatch.class);
                        this.i = intent4;
                        startActivity(intent4);
                        return;
                    }
                    else {
                        AdManager.ads.showInter();

                        Intent intent4 = new Intent(this, ShapeMatch.class);
                        this.i = intent4;
                        startActivity(intent4);
                        return;
                    }

                case R.id.ivGame4 /*2131231049*/:
                    if (AdManager.ads == null) {
                        Intent intent5 = new Intent(this, ColorObjectAlmirahGame.class);
                        this.i = intent5;
                        startActivity(intent5);
                        return;
                    }
                    else {
                        AdManager.ads.showInter();
                        Intent intent5 = new Intent(this, ColorObjectAlmirahGame.class);
                        this.i = intent5;
                        startActivity(intent5);
                        return;
                    }


                case R.id.ivGame5 /*2131231050*/:
                    if (AdManager.ads == null) {
                        Intent intent6 = new Intent(this, Shape_Memory.class);
                        this.i = intent6;
                        startActivity(intent6);
                        return;
                    }
                    else {
                        AdManager.ads.showInter();
                        Intent intent6 = new Intent(this, Shape_Memory.class);
                        this.i = intent6;
                        startActivity(intent6);
                        return;
                    }

                case R.id.ivGame6 /*2131231051*/:
                    if (AdManager.ads == null) {
                        Intent intent7 = new Intent(this, ColorFishDragMatch.class);
                        this.i = intent7;
                        startActivity(intent7);
                        return;
                    }
                    else {
                        AdManager.ads.showInter();
                        Intent intent7 = new Intent(this, ColorFishDragMatch.class);
                        this.i = intent7;
                        startActivity(intent7);
                        return;
                    }

                case R.id.ivGame7 /*2131231052*/:
                    if (AdManager.ads == null) {
                        Intent intent8 = new Intent(this, ShapeMonsterGame.class);
                        this.i = intent8;
                        startActivity(intent8);
                        return;
                    }
                    else {
                        AdManager.ads.showInter();
                        Intent intent8 = new Intent(this, ShapeMonsterGame.class);
                        this.i = intent8;
                        startActivity(intent8);
                        return;
                    }

                case R.id.ivGame8 /*2131231053*/:
                    if (AdManager.ads == null) {
                        Intent intent9 = new Intent(this, ColorOctopusDragMatch.class);
                        this.i = intent9;
                        startActivity(intent9);
                        return;
                    }
                    else {
                        AdManager.ads.showInter();
                        Intent intent9 = new Intent(this, ColorOctopusDragMatch.class);
                        this.i = intent9;
                        startActivity(intent9);
                        return;
                    }

                default:
                    return;
            }
        } else {
            startButtonAnimation(this.btnExit);
        }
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
                GameCategory.this.finishActivity();
            }
        });
        imageView.startAnimation(loadAnimation);
    }

    public void playClickSound() {
        this.mediaPlayer.playSound(R.raw.click);
    }

    public void onBackPressed() {
        finishActivity();
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        super.onPause();
        this.mediaPlayerSoundAndMusic.pauseMainMusic();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        this.mediaPlayer.StopMp();
        this.mediaPlayerSoundAndMusic.pauseMainMusic();
    }
}
