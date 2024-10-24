package com.kids.colorandshapesBenTen.drawing;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.kids.colorandshapesBenTen.MainActivity;
import com.kids.colorandshapesBenTen.R;
import com.kids.colorandshapesBenTen.ads.AdManager;
import com.kids.colorandshapesBenTen.constants.MyConstant;
import com.kids.colorandshapesBenTen.drawing.ImageAdapter;
import com.kids.colorandshapesBenTen.media.MediaPlayerSoundAndMusic;
import com.kids.colorandshapesBenTen.media.MyMediaPlayer;
import com.kids.colorandshapesBenTen.tools.DisplayManager;
import com.kids.colorandshapesBenTen.tools.RedirectManager;
import com.kids.colorandshapesBenTen.tools.RemoveBackButton;
import com.kids.colorandshapesBenTen.util.SharedPreference;

public class GridActivityColoringBook extends Activity implements View.OnClickListener {
    private ImageView back;
    private RecyclerView gridView;
    private Intent intent;
    private MediaPlayerSoundAndMusic mediaPlayerSoundAndMusic;
    /* access modifiers changed from: private */
    public MyMediaPlayer myMediaPlayer;
    private LinearLayout topll;

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        intialize();
        setContentView(R.layout.grid_layout);
        setRequestedOrientation(1);
        this.myMediaPlayer = new MyMediaPlayer(this);
        MediaPlayerSoundAndMusic mediaPlayerSoundAndMusic2 = new MediaPlayerSoundAndMusic();
        this.mediaPlayerSoundAndMusic = mediaPlayerSoundAndMusic2;
        mediaPlayerSoundAndMusic2.instializeMusic(this, R.raw.submenu);
        int i = MyConstant.widthInPixels / 20;
        this.topll = (LinearLayout) findViewById(R.id.topll);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.grid_view);
        this.gridView = recyclerView;
        recyclerView.setHasFixedSize(true);
        this.gridView.setLayoutManager(new GridLayoutManager(this, 2));
        ImageView imageView = (ImageView) findViewById(R.id.back);
        this.back = imageView;
        imageView.setOnClickListener(this);
        ImageAdapter imageAdapter = new ImageAdapter(this);
        this.gridView.setAdapter(imageAdapter);
        if (SharedPreference.getBuyChoise(this) > 0) {
            MainActivity.isBuy = true;
        }
        imageAdapter.setOnItemClickListener(new ImageAdapter.OnItemClickListener() {
            public void onItemClick(int i) {
                GridActivityColoringBook.this.myMediaPlayer.playClickSound();
                if (!MainActivity.isBuy.booleanValue()) {
                    if (i > 13) {
                        GridActivityColoringBook.this.myMediaPlayer.playSound(R.raw.no);
                    } else if (i == 0) {
                        GridActivityColoringBook.this.finishActivityOnItemSelect();
                    } else if (i == 4) {
                        GridActivityColoringBook.this.checkMoreAppsClick(i);
                    } else {
                        MyConstant.selectedImageFromBitmap = i;
                        MyConstant.fromGridActivityColoringBook = true;
                        MyConstant.selectedTool = 0;
                        GridActivityColoringBook.this.finishActivityOnItemSelect();
                    }
                } else if (i == 0) {
                    GridActivityColoringBook.this.finishActivityOnItemSelect();
                } else if (i == 4) {
                    GridActivityColoringBook.this.checkMoreAppsClick(i);
                } else {
                    MyConstant.selectedImageFromBitmap = i;
                    MyConstant.fromGridActivityColoringBook = true;
                    MyConstant.selectedTool = 0;
                    GridActivityColoringBook.this.finishActivityOnItemSelect();
                }
            }
        });
        imageAdapter.setOnItemLongClickListener(new ImageAdapter.OnItemLongClickListener() {
            public void onItemLongClick(int i) {
                GridActivityColoringBook.this.checkMoreAppsLongClick(i);
            }
        });
    }

    /* access modifiers changed from: private */
    public void checkMoreAppsLongClick(int i) {
        if (i == 4) {
            RedirectManager.showAppInStore(this, MyConstant.randomCorrectLink1);
        }
    }

    /* access modifiers changed from: private */
    public void checkMoreAppsClick(int i) {
        if (i == 4) {
            Toast.makeText(this, R.string.longpress, 1).show();
        }
    }

    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            RemoveBackButton.hideBackButtonBar(this);
        }
    }

    private void intialize() {
        MyConstant.selectedImageFromBitmap = -1;
        MyConstant.heightInPixels = DisplayManager.getScreenHeight(this);
        MyConstant.widthInPixels = DisplayManager.getScreenWidth(this);
        MyConstant.selectedBitmapIds = MyConstant.bitmapIds;
    }

    public void finishActivity() {
        if ( AdManager.ads == null){
            MyConstant.showNewApp = true;
            finish();
            Intent intent2 = new Intent(this, MainActivity.class);
            this.intent = intent2;
            startActivity(intent2);
        }
        else {
            AdManager.ads.showInter();
            MyConstant.showNewApp = true;
            finish();
            Intent intent2 = new Intent(this, MainActivity.class);
            this.intent = intent2;
            startActivity(intent2);
        }

    }

    public void finishActivityOnItemSelect() {
        if (AdManager.ads == null){
            if (DrawActivity.drawActivity != null) {
                DrawActivity.drawActivity.finish();
            }
            finish();
            startActivity(new Intent(this, DrawActivity.class));
        }
        else {
            AdManager.ads.showInter();
            if (DrawActivity.drawActivity != null) {
                DrawActivity.drawActivity.finish();
            }
            finish();
            startActivity(new Intent(this, DrawActivity.class));
        }

    }

    /* access modifiers changed from: protected */
    public void onStart() {
        super.onStart();
        this.mediaPlayerSoundAndMusic.startMainMusic();
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        RemoveBackButton.hideBackButtonBar(this);
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        super.onPause();
        this.mediaPlayerSoundAndMusic.pauseMainMusic();
    }

    /* access modifiers changed from: protected */
    public void onStop() {
        super.onStop();
        this.mediaPlayerSoundAndMusic.pauseMainMusic();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        this.mediaPlayerSoundAndMusic.destroyMusic();
    }

    private void animateClick(View view) {
        view.startAnimation(AnimationUtils.loadAnimation(this, R.anim.pop_in_low));
    }

    public void onClick(View view) {
        animateClick(view);
        this.myMediaPlayer.playClickSound();
        if (view.getId() == R.id.back) {
            finishActivity();
        }
    }

    public void onBackPressed() {
        super.onBackPressed();
        finishActivity();
    }
}
