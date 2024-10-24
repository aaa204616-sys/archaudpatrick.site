package com.kids.colorandshapesBenTen.flashcards;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ToggleButton;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import com.kids.colorandshapesBenTen.Match;
import com.kids.colorandshapesBenTen.Quiz;
import com.kids.colorandshapesBenTen.R;

import com.kids.colorandshapesBenTen.fragment.MyImageFragmentShape;
import com.kids.colorandshapesBenTen.media.MyMediaPlayer;
import com.kids.colorandshapesBenTen.pojo.ImageClass;
import com.kids.colorandshapesBenTen.util.SharedPreference;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class FlashCardShape extends FragmentActivity implements View.OnClickListener {
    /* access modifiers changed from: private */
    public static int LIST_SIZE = 0;
    public static final int TYPE_SHAPE = 9;
    /* access modifiers changed from: private */
    public static List<ImageClass> imageClassList = null;
    public static FlashCardShape mContext = null;
    public static String name = null;
    public static int pos = 0;
    public static boolean ttsManagerIntiated = false;
    private MyPagerAdapter adapterViewPager;
    ImageView btnHome;
    /* access modifiers changed from: private */
    public ImageView btnLeft;
    ImageView btnMatch;
    private ImageView btnPlay;
    ImageView btnQuiz;
    /* access modifiers changed from: private */
    public ImageView btnRight;
    ToggleButton btnSound;
    private Intent intent;
    public MyMediaPlayer mediaPlayer;
    Random random;
    LinearLayout relativeLayoutControls;
    RelativeLayout relativeLayoutTop;
    RelativeLayout rlTopTexture;
    ImageClass shape1;
    ImageClass shape10;
    ImageClass shape2;
    ImageClass shape3;
    ImageClass shape4;
    ImageClass shape5;
    ImageClass shape6;
    ImageClass shape7;
    ImageClass shape8;
    ImageClass shape9;
    private ViewPager2 vpPager;

    /* access modifiers changed from: private */
    public static int getShapeImages(int i) {
        switch (i) {
            case 1:
                return R.drawable.black_blackboard;
            case 2:
                return R.drawable.shape_trianglepizza;
            case 3:
                return R.drawable.shape_squarechoco;
            case 4:
                return R.drawable.white_egg;
            case 5:
                return R.drawable.shape_diamonkite;
            case 6:
                return R.drawable.shape_heartballoon;
            case 7:
                return R.drawable.shape_starfish;
            case 8:
                return R.drawable.shape_hexagonbeehive;
            case 9:
                return R.drawable.shape_pentagondiamond;
            default:
                return R.drawable.white_clock;
        }
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        pos = 0;
        mContext = this;
        setRequestedOrientation(1);
        System.gc();
        this.mediaPlayer = new MyMediaPlayer(this);
        getList();
        setContentView((int) R.layout.view_pager);
        ImageView imageView = (ImageView) findViewById(R.id.btnLeft);
        this.btnLeft = imageView;
        imageView.setOnClickListener(mContext);
        ImageView imageView2 = (ImageView) findViewById(R.id.btnPlay);
        this.btnPlay = imageView2;
        imageView2.setOnClickListener(mContext);
        ImageView imageView3 = (ImageView) findViewById(R.id.btnRight);
        this.btnRight = imageView3;
        imageView3.setOnClickListener(mContext);
        ImageView imageView4 = (ImageView) findViewById(R.id.btnHome);
        this.btnHome = imageView4;
        imageView4.setOnClickListener(mContext);
        ImageView imageView5 = (ImageView) findViewById(R.id.btnQuiz);
        this.btnQuiz = imageView5;
        imageView5.setOnClickListener(mContext);
        ImageView imageView6 = (ImageView) findViewById(R.id.btnMatch);
        this.btnMatch = imageView6;
        imageView6.setOnClickListener(mContext);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.rlTop);
        this.relativeLayoutControls = linearLayout;
        linearLayout.setBackgroundResource(imageClassList.get(pos).getImageBackgroundColor());
        this.rlTopTexture = (RelativeLayout) findViewById(R.id.rlTopTexture);
        getRandomTexture();
        this.rlTopTexture.setBackgroundResource(getRandomTexture());
        LIST_SIZE = imageClassList.size();
        this.vpPager = (ViewPager2) findViewById(R.id.pager);
        MyPagerAdapter myPagerAdapter = new MyPagerAdapter(getSupportFragmentManager(), getLifecycle());
        this.adapterViewPager = myPagerAdapter;
        this.vpPager.setAdapter(myPagerAdapter);
        this.vpPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            public void onPageScrolled(int i, float f, int i2) {
                super.onPageScrolled(i, f, i2);
                if (i == 0) {
                    FlashCardShape.this.btnLeft.setVisibility(4);
                } else {
                    FlashCardShape.this.btnLeft.setVisibility(0);
                }
                if (i == FlashCardShape.LIST_SIZE - 1) {
                    FlashCardShape.this.btnRight.setVisibility(4);
                } else {
                    FlashCardShape.this.btnRight.setVisibility(0);
                }
            }

            public void onPageSelected(int i) {
                super.onPageSelected(i);
                FlashCardShape.this.mediaPlayer.StopMp();
                FlashCardShape.this.mediaPlayer.playSound(R.raw.swipe);
                FlashCardShape.pos = i;
                FlashCardShape.name = FlashCardShape.this.getResources().getString(((ImageClass) FlashCardShape.imageClassList.get(FlashCardShape.pos)).getImageName());
                FlashCardShape.this.relativeLayoutControls.setBackgroundResource(((ImageClass) FlashCardShape.imageClassList.get(FlashCardShape.pos)).getImageBackgroundColor());
                FlashCardShape.this.rlTopTexture.setBackgroundResource(FlashCardShape.this.getRandomTexture());
                FlashCardShape.this.playObjectSound(i);
            }
        });
        setupAD();
    }

    private void setupAD() {
//        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.adContainer);
        if (SharedPreference.getBuyChoise(this) == 0) {
//        } else {
//            frameLayout.setVisibility(8);
        }
    }

    public FlashCardShape() {
        if (imageClassList == null) {
            imageClassList = new ArrayList();
        }
    }

    private void getList() {
        imageClassList = getimageClassList();
        createShapeSet();
        addShapeSet();
    }

    public List<ImageClass> getimageClassList() {
        return imageClassList;
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        super.onPause();
        this.mediaPlayer.StopMp();
    }

    /* access modifiers changed from: protected */
    public void onStop() {
        super.onStop();
        this.mediaPlayer.StopMp();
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

    public void addShapeSet() {
        removeListItem();
        imageClassList.add(this.shape1);
        imageClassList.add(this.shape2);
        imageClassList.add(this.shape3);
        imageClassList.add(this.shape4);
        imageClassList.add(this.shape5);
        imageClassList.add(this.shape6);
        imageClassList.add(this.shape7);
        imageClassList.add(this.shape8);
        imageClassList.add(this.shape9);
        imageClassList.add(this.shape10);
    }

    public void removeListItem() {
        List<ImageClass> list = imageClassList;
        list.removeAll(list);
    }

    public void createShapeSet() {
        this.shape1 = new ImageClass(R.drawable.s_circle, true, R.raw.clock, true, R.raw.shape_circle, R.string.shape_circle, R.color.yellow, 9);
        this.shape2 = new ImageClass(R.drawable.s_rectangle, true, R.raw.blackboard, true, R.raw.shape_rectangle, R.string.shape_rectangle, R.color.yellow, 9);
        this.shape3 = new ImageClass(R.drawable.s_triangle, true, R.raw.pizza, true, R.raw.shape_triangle, R.string.shape_triangle, R.color.yellow, 9);
        this.shape4 = new ImageClass(R.drawable.s_square, true, R.raw.chocolate, true, R.raw.shape_square, R.string.shape_square, R.color.yellow, 9);
        this.shape5 = new ImageClass(R.drawable.s_oval, true, R.raw.egg, true, R.raw.shape_oval, R.string.shape_oval, R.color.yellow, 9);
        this.shape6 = new ImageClass(R.drawable.s_diamond, true, R.raw.kite, true, R.raw.shape_diamond, R.string.shape_diamond, R.color.yellow, 9);
        this.shape7 = new ImageClass(R.drawable.s_heart, true, R.raw.balloon, true, R.raw.shape_heart, R.string.shape_heart, R.color.yellow, 9);
        this.shape8 = new ImageClass(R.drawable.s_star, true, R.raw.starfish, true, R.raw.shape_star, R.string.shape_star, R.color.yellow, 9);
        this.shape9 = new ImageClass(R.drawable.s_hexagon, true, R.raw.honeycomb, true, R.raw.shape_hexagon, R.string.shape_hexagon, R.color.yellow, 9);
        this.shape10 = new ImageClass(R.drawable.s_pentagon, true, R.raw.diamond, true, R.raw.shape_pentagon, R.string.shape_pentagon, R.color.yellow, 9);
    }

    private void animateClick(View view) {
        view.startAnimation(AnimationUtils.loadAnimation(this, R.anim.pop_in_low));
    }

    public void onClick(View view) {
        animateClick(view);
        view.setFocusableInTouchMode(true);
        view.requestFocus();
        view.setFocusableInTouchMode(false);
        switch (view.getId()) {
            case R.id.btnHome /*2131230851*/:
                finishActivity();
                return;
            case R.id.btnLeft /*2131230852*/:
                playClickSound();
                this.vpPager.setCurrentItem(pos - 1);
                return;
            case R.id.btnMatch /*2131230853*/:
                playClickSound();
                startActivity(new Intent(this, Match.class));
                overridePendingTransition(R.anim.zoom_in, R.anim.zoom_in);
                return;
            case R.id.btnPlay /*2131230856*/:
                playClickSound();
                playObjectSound(pos);
                return;
            case R.id.btnQuiz /*2131230857*/:
                playClickSound();
                startActivity(new Intent(this, Quiz.class));
                overridePendingTransition(R.anim.zoom_in, R.anim.zoom_in);
                return;
            case R.id.btnRight /*2131230860*/:
                playClickSound();
                this.vpPager.setCurrentItem(pos + 1);
                return;
            default:
                return;
        }
    }

    public void onBackPressed() {
        finishActivity();
    }

    public static class MyPagerAdapter extends FragmentStateAdapter {
        public MyPagerAdapter(FragmentManager fragmentManager, Lifecycle lifecycle) {
            super(fragmentManager, lifecycle);
        }

        public Fragment createFragment(int i) {
            return MyImageFragmentShape.newInstance(FlashCardShape.getShapeImages(i), ((ImageClass) FlashCardShape.imageClassList.get(i)).getImageResourceId(), ((ImageClass) FlashCardShape.imageClassList.get(i)).isImageSoundIdFlag(), ((ImageClass) FlashCardShape.imageClassList.get(i)).getImageSoundId(), ((ImageClass) FlashCardShape.imageClassList.get(i)).isImageNameSoundIDFlag(), ((ImageClass) FlashCardShape.imageClassList.get(i)).getImageNameSoundID(), ((ImageClass) FlashCardShape.imageClassList.get(i)).getImageName(), ((ImageClass) FlashCardShape.imageClassList.get(i)).getImageBackgroundColor(), ((ImageClass) FlashCardShape.imageClassList.get(i)).getImageType());
        }

        public int getItemCount() {
            return FlashCardShape.LIST_SIZE;
        }
    }

    public void onDestroy() {
        super.onDestroy();
    }

    public void playObjectSound(int i) {
        this.mediaPlayer.StopMp();
        if (imageClassList.get(i).isImageNameSoundIDFlag()) {
            this.mediaPlayer.playSound(imageClassList.get(i).getImageNameSoundID());
        }
    }

    public void playClickSound() {
        this.mediaPlayer.StopMp();
        this.mediaPlayer.playSound(R.raw.click);
    }

    private void finishActivity() {

        this.mediaPlayer.StopMp();
        this.mediaPlayer.playSound(R.raw.click);
        finish();
    }
}
