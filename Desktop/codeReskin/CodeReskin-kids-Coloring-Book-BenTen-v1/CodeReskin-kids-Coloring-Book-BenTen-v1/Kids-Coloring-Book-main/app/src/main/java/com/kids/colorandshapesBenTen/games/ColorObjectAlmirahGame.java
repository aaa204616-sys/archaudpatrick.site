package com.kids.colorandshapesBenTen.games;

import android.app.Activity;
import android.content.ClipData;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.DragEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.RotateAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import androidx.core.content.ContextCompat;
import androidx.work.WorkRequest;

import com.kids.colorandshapesBenTen.MainActivity;
import com.kids.colorandshapesBenTen.R;

import com.kids.colorandshapesBenTen.lockActivity;
import com.kids.colorandshapesBenTen.media.MyMediaPlayer;
import com.kids.colorandshapesBenTen.pojo.ImageClass;
import com.kids.colorandshapesBenTen.tools.RemoveBackButton;
import com.kids.colorandshapesBenTen.util.SharedPreference;
import com.plattysoft.leonids.ParticleSystem;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class ColorObjectAlmirahGame extends Activity implements View.OnClickListener {
    public static final int TYPE_BLUE = 3;
    public static final int TYPE_BROWN = 5;
    public static final int TYPE_GREEN = 2;
    public static final int TYPE_PINK = 4;
    public static final int TYPE_RED = 0;
    public static final int TYPE_YELLOW = 1;
    private float alphaValue = 0.0f;
    /* access modifiers changed from: private */
    public int alphaValueMatch = 255;
    private Animation animation;
    private RotateAnimation animation2;
    private LinearLayout bottomlinear;
    private ImageView btnExit;
    private ImageView btnHome;
    ImageClass color1;
    ImageClass color10;
    ImageClass color11;
    ImageClass color12;
    ImageClass color13;
    ImageClass color14;
    ImageClass color15;
    ImageClass color16;
    ImageClass color17;
    ImageClass color18;
    ImageClass color19;
    private ArrayList<Integer> color1ArrNum;
    ImageClass color2;
    ImageClass color20;
    ImageClass color21;
    ImageClass color22;
    ImageClass color23;
    ImageClass color24;
    ImageClass color25;
    ImageClass color26;
    ImageClass color27;
    ImageClass color28;
    ImageClass color29;
    private ArrayList<Integer> color2ArrNum;
    ImageClass color3;
    ImageClass color30;
    ImageClass color31;
    ImageClass color32;
    ImageClass color33;
    ImageClass color34;
    ImageClass color35;
    private ArrayList<Integer> color3ArrNum;
    ImageClass color4;
    ImageClass color5;
    ImageClass color6;
    ImageClass color7;
    ImageClass color8;
    ImageClass color9;
    ArrayList<Integer> colorList = new ArrayList<>();
    private Animation controller;
    private boolean dragEnded = false;
    private ImageView dust;
    private boolean homeButtonClicked = false;
    private int i = 0;
    /* access modifiers changed from: private */
    public ArrayList<ImageClass> imageClassList;
    private ImageView imageQuiz;
    private LinearLayout imageQuizLL;
    private ImageView imageViewTrain;
    private Intent intent;
    /* access modifiers changed from: private */
    public int item_count = 8;
    /* access modifiers changed from: private */
    public ImageView ivId;
    /* access modifiers changed from: private */
    public int k = 0;
    private TranslateAnimation mAnimation;
    private String mLang;
    /* access modifiers changed from: private */
    public MyMediaPlayer mediaPlayer;
    private ImageView myImage1;
    private ImageView myImage2;
    private ImageView myImage3;
    private ImageView myImage4;
    private ImageView myImage5;
    private ImageView myImage6;
    private ImageView myImage7;
    private ImageView myImage8;
    private ImageView myImage9;
    private ArrayList<Integer> notReapeatingNums;
    List<Integer> num = new ArrayList();
    private int[] num1;
    private int[] num2;
    private int[] num3;
    private int[] numAfterShuffle;
    int posOnRandomSelection;
    private ParticleSystem ps;
    private int randomAnimalSound;
    /* access modifiers changed from: private */
    public Integer randomCorrect;
    private Integer randomCorrect1;
    private Integer randomCorrect2;
    private Integer randomCorrect3;
    private Integer randomCorrect4;
    private Integer randomCorrect5;
    private Integer randomCorrect6;
    private Integer randomCorrect7;
    private Integer randomCorrect8;
    private Integer randomCorrect9;
    private RelativeLayout rl1;
    private RelativeLayout rl2;
    private RelativeLayout rl3;
    private TranslateAnimation translate;
    private TranslateAnimation translate2;
    /* access modifiers changed from: private */
    public View view;

    static /* synthetic */ int access$608(ColorObjectAlmirahGame colorObjectAlmirahGame) {
        int i2 = colorObjectAlmirahGame.k;
        colorObjectAlmirahGame.k = i2 + 1;
        return i2;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.color_almirah_game);
        setRequestedOrientation(1);
        this.homeButtonClicked = false;
        this.mediaPlayer = new MyMediaPlayer(this);
        if (this.imageClassList == null) {
            this.imageClassList = new ArrayList<>();
        }
        if (this.color1ArrNum == null) {
            this.color1ArrNum = new ArrayList<>();
        }
        if (this.color2ArrNum == null) {
            this.color2ArrNum = new ArrayList<>();
        }
        if (this.color3ArrNum == null) {
            this.color3ArrNum = new ArrayList<>();
        }
        createcolorSet();
        addcolorSet();
        ArrayList<Integer> randomColor = getRandomColor();
        this.notReapeatingNums = randomColor;
        addColorNumbersIntArray(this.color1ArrNum, getColorTypeFromArray(randomColor.get(0)));
        addColorNumbersIntArray(this.color2ArrNum, getColorTypeFromArray(this.notReapeatingNums.get(1)));
        addColorNumbersIntArray(this.color3ArrNum, getColorTypeFromArray(this.notReapeatingNums.get(2)));
        this.rl1 = (RelativeLayout) findViewById(R.id.rl1);
        this.rl2 = (RelativeLayout) findViewById(R.id.rl2);
        this.rl3 = (RelativeLayout) findViewById(R.id.rl3);
        this.myImage1 = (ImageView) findViewById(R.id.image1);
        this.myImage2 = (ImageView) findViewById(R.id.image2);
        this.myImage3 = (ImageView) findViewById(R.id.image3);
        this.myImage4 = (ImageView) findViewById(R.id.image4);
        this.myImage5 = (ImageView) findViewById(R.id.image5);
        this.myImage6 = (ImageView) findViewById(R.id.image6);
        this.myImage7 = (ImageView) findViewById(R.id.image7);
        this.myImage8 = (ImageView) findViewById(R.id.image8);
        this.myImage9 = (ImageView) findViewById(R.id.image9);
        this.bottomlinear = (LinearLayout) findViewById(R.id.bottomlinear);
        this.imageQuiz = (ImageView) findViewById(R.id.imagebin_food);
        ImageView imageView = (ImageView) findViewById(R.id.btnExit);
        this.btnExit = imageView;
        imageView.setOnClickListener(this);
        if (SharedPreference.getBuyChoise(this) > 0) {
            MainActivity.isBuy = Boolean.TRUE;
        }
        addRandomColors();
        setRandomColorInLayout();
        startBinFoodAnimation();
        this.imageQuiz.setOnTouchListener(new MyClickListener());
        this.imageQuiz.setOnDragListener(new MyDragListener());
        this.rl1.setOnDragListener(new MyDragListener());
        this.rl2.setOnDragListener(new MyDragListener());
        this.rl3.setOnDragListener(new MyDragListener());
        this.imageQuiz.setTag("7");
        setRandomNoColor1();
        setRandomNoColor2();
        setRandomNoColor3();
        addAllObjectsNoIntoArray();
        shuffleAllObjectsArray();
        setRandomAnimalImages();
        refreshRandomNo();
        setQuizImage();
        setAllAlpha();
        setupAD();
    }

    private void setupAD() {
//        
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.adContainer);
        if (SharedPreference.getBuyChoise(this) == 0) {
//            
        } else {
            frameLayout.setVisibility(8);
        }
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        RemoveBackButton.hideBackButtonBar(this);
        if (!MainActivity.isBuy.booleanValue()) {
            Intent intent2 = new Intent(this, lockActivity.class);
            this.intent = intent2;
            startActivity(intent2);
        }
    }

    /* access modifiers changed from: private */
    public void finishActivity() {
        this.homeButtonClicked = true;

        this.mediaPlayer.StopMp();
        this.mediaPlayer.playSound(R.raw.click);
        finish();
        Intent intent2 = new Intent(this, GameCategory.class);
        this.intent = intent2;
        intent2.addFlags(67108864);
        this.intent.setFlags(268468224);
        startActivity(this.intent);
        finish();
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_left);
    }

    private void addColorNumbersIntArray(ArrayList<Integer> arrayList, int i2) {
        int i3 = 0;
        while (true) {
            this.i = i3;
            if (this.i < this.imageClassList.size()) {
                if (this.imageClassList.get(this.i).getImageType() == i2) {
                    arrayList.add(Integer.valueOf(this.i));
                }
                i3 = this.i + 1;
            } else {
                return;
            }
        }
    }

    private void addRandomColors() {
        this.colorList.add(3);
        this.colorList.add(5);
        this.colorList.add(2);
        this.colorList.add(4);
        this.colorList.add(0);
        this.colorList.add(1);
    }

    private ArrayList<Integer> getRandomColor() {
        return getRandomNonRepeatingIntegers(5, 0, 4);
    }

    private void setRandomColorInLayout() {
        this.rl1.setBackgroundColor(ContextCompat.getColor(this, getColorCodeFromArray(this.notReapeatingNums.get(0))));
        this.rl2.setBackgroundColor(ContextCompat.getColor(this, getColorCodeFromArray(this.notReapeatingNums.get(1))));
        this.rl3.setBackgroundColor(ContextCompat.getColor(this, getColorCodeFromArray(this.notReapeatingNums.get(2))));
    }

    private int getColorCodeFromArray(Integer num4) {
        for (int i2 = 0; i2 < this.imageClassList.size(); i2++) {
            if (this.imageClassList.get(i2).getImageType() == num4.intValue()) {
                return this.imageClassList.get(i2).getImageBackgroundColor();
            }
        }
        return 0;
    }

    private int getColorTypeFromArray(Integer num4) {
        for (int i2 = 0; i2 < this.imageClassList.size(); i2++) {
            if (this.imageClassList.get(i2).getImageType() == num4.intValue()) {
                return this.imageClassList.get(i2).getImageType();
            }
        }
        return 0;
    }

    /* access modifiers changed from: private */
    public void startBinFoodAnimation() {
        Animation loadAnimation = AnimationUtils.loadAnimation(this, R.anim.rotate);
        this.animation = loadAnimation;
        this.imageQuiz.startAnimation(loadAnimation);
        this.animation.setAnimationListener(new Animation.AnimationListener() {
            public void onAnimationEnd(Animation animation) {
            }

            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
            }
        });
    }

    private void setAllAlpha() {
        this.myImage1.setAlpha(this.alphaValue);
        this.myImage2.setAlpha(this.alphaValue);
        this.myImage3.setAlpha(this.alphaValue);
        this.myImage4.setAlpha(this.alphaValue);
        this.myImage5.setAlpha(this.alphaValue);
        this.myImage6.setAlpha(this.alphaValue);
        this.myImage7.setAlpha(this.alphaValue);
        this.myImage8.setAlpha(this.alphaValue);
        this.myImage9.setAlpha(this.alphaValue);
    }

    /* access modifiers changed from: private */
    public void setQuizImage() {
        PrintStream printStream = System.out;
        printStream.println("taggg setQuizImage::" + this.randomCorrect);
        if (this.k <= this.item_count) {
            this.imageQuiz.setImageResource(this.imageClassList.get(this.randomCorrect.intValue()).getImageResourceId());
            this.imageQuiz.setVisibility(0);
            startBinFoodAnimation();
        }
    }

    public void onBackPressed() {
        finishActivity();
    }

    public void playClickSound() {
        this.mediaPlayer.StopMp();
        this.mediaPlayer.playSound(R.raw.click);
    }

    /* access modifiers changed from: private */
    public void restartActivity() {
        if (!this.homeButtonClicked) {
            this.mediaPlayer.StopMp();
            finish();
            Intent intent2 = getIntent();
            intent2.addFlags(BasicMeasure.EXACTLY);
            intent2.addFlags(335544320);
            startActivity(intent2);
            finish();
            overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_left);
        }
    }

    /* access modifiers changed from: private */
    public void startOneEmitterParticle() {
        this.mediaPlayer.playSound(R.raw.game_end);
        new ParticleSystem((Activity) this, 80, getRandomSpark(), (long) WorkRequest.MIN_BACKOFF_MILLIS).setSpeedRange(1.0f, 2.0f).setSpeedModuleAndAngleRange(1.0f, 1.3f, 30, 150).setRotationSpeed(544.0f).setAcceleration(5.0E-5f, (int) 90.0f).emit(findViewById(R.id.emiter_top_right), 20);
        ParticleSystem r0 = null;
        ParticleSystem particleSystem = r0;
        ParticleSystem particleSystem2 = new ParticleSystem((Activity) this, 80, getRandomSpark(), (long) WorkRequest.MIN_BACKOFF_MILLIS);
        particleSystem.setSpeedRange(1.0f, 2.0f).setSpeedModuleAndAngleRange(1.0f, 1.3f, 30, 150).setRotationSpeed(544.0f).setAcceleration(5.0E-5f, (int) 90.0f).emit(findViewById(R.id.emiter_center_left), 20);
        new ParticleSystem((Activity) this, 80, getRandomSpark(), (long) WorkRequest.MIN_BACKOFF_MILLIS).setSpeedRange(1.0f, 2.0f).setSpeedModuleAndAngleRange(1.0f, 1.3f, 30, 150).setRotationSpeed(544.0f).setAcceleration(5.0E-5f, (int) 90.0f).emit(findViewById(R.id.emiter_center_right), 20);
        new ParticleSystem((Activity) this, 80, getRandomSpark(), (long) WorkRequest.MIN_BACKOFF_MILLIS).setSpeedRange(1.0f, 2.0f).setSpeedModuleAndAngleRange(1.0f, 1.3f, 30, 150).setRotationSpeed(544.0f).setAcceleration(5.0E-5f, (int) 90.0f).emit(findViewById(R.id.emiter_top_left), 20);
    }

    private int getRandomSpark() {
        int randomInt = getRandomInt(1, 13);
        switch (randomInt) {
            case 1:
                return R.drawable.spark_bluedot;
            case 2:
                return R.drawable.spark_green1;
            case 3:
                return R.drawable.spark_greendot;
            case 4:
                return R.drawable.spark_orange1;
            case 5:
                return R.drawable.spark_pink1;
            case 6:
                return R.drawable.spark_pinkdot;
            case 7:
                return R.drawable.spark_purple;
            case 8:
                return R.drawable.spark_purple1;
            case 9:
                return R.drawable.spark_red;
            case 10:
                return R.drawable.spark_reddot;
            case 11:
                return R.drawable.spark_yellow1;
            case 12:
                return R.drawable.spark_yellowdot;
            case 13:
                return R.drawable.spark_cyan;
            default:
                return randomInt;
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
                ColorObjectAlmirahGame.this.finishActivity();
            }
        });
        imageView.startAnimation(loadAnimation);
    }

    /* access modifiers changed from: private */
    public void startOneShotParticle(ImageView imageView) {
        new ParticleSystem((Activity) this, 100, (int) R.drawable.spark, 600).setSpeedRange(0.25f, 0.45f).oneShot(imageView, 20);
    }

    public void onClick(View view2) {
        view2.setFocusableInTouchMode(true);
        view2.requestFocus();
        view2.setFocusableInTouchMode(false);
        if (view2.getId() == R.id.btnExit) {
            startButtonAnimation(this.btnExit);
        }
    }

    private final class MyClickListener implements View.OnTouchListener {
        private MyClickListener() {
        }

        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction() & 255;
            int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
            if (action != 0) {
                if (action == 1) {
                    view.setVisibility(0);
                } else if (action != 2) {
                    return false;
                }
            } else if (pointerId == 0) {
                ColorObjectAlmirahGame.this.mediaPlayer.playSound(R.raw.appear);
                ClipData.Item item = new ClipData.Item(view.getTag().toString());
                view.startDrag(new ClipData(view.getTag().toString(), new String[]{"text/plain"}, item), new View.DragShadowBuilder(view), view, 0);
                view.clearAnimation();
                view.setVisibility(4);
                ColorObjectAlmirahGame colorObjectAlmirahGame = ColorObjectAlmirahGame.this;
                ImageView unused = colorObjectAlmirahGame.ivId = colorObjectAlmirahGame.getSelectedImageID();
            }
            return true;
        }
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

    class MyDragListener implements View.OnDragListener {
        MyDragListener() {
        }

        public boolean onDrag(View view, DragEvent dragEvent) {
            View unused = ColorObjectAlmirahGame.this.view = (View) dragEvent.getLocalState();
            int action = dragEvent.getAction();
            if (action != 3) {
                if (action != 4) {
                    return true;
                }
            } else if (ColorObjectAlmirahGame.this.view != null) {
                if (ColorObjectAlmirahGame.this.k > ColorObjectAlmirahGame.this.item_count || view.getTag().toString().equals("7")) {
                    return true;
                }
                if (((Integer) view.getTag()).intValue() == ((ImageClass) ColorObjectAlmirahGame.this.imageClassList.get(ColorObjectAlmirahGame.this.randomCorrect.intValue())).getImageType()) {
                    ColorObjectAlmirahGame colorObjectAlmirahGame = ColorObjectAlmirahGame.this;
                    colorObjectAlmirahGame.setAlpha(colorObjectAlmirahGame.ivId, (float) ColorObjectAlmirahGame.this.alphaValueMatch);
                    ColorObjectAlmirahGame.this.mediaPlayer.playSound(R.raw.drag_right);
                    if (ColorObjectAlmirahGame.this.k == ColorObjectAlmirahGame.this.item_count) {
                        ColorObjectAlmirahGame.this.startOneEmitterParticle();
                        new Handler().postDelayed(new Runnable() {
                            public void run() {
                                ColorObjectAlmirahGame.this.restartActivity();
                            }
                        }, 5000);
                    }
                    ColorObjectAlmirahGame.access$608(ColorObjectAlmirahGame.this);
                    ColorObjectAlmirahGame.this.refreshRandomNo();
                    ColorObjectAlmirahGame.this.setQuizImage();
                    ColorObjectAlmirahGame colorObjectAlmirahGame2 = ColorObjectAlmirahGame.this;
                    colorObjectAlmirahGame2.startOneShotParticle(colorObjectAlmirahGame2.ivId);
                    return true;
                }
                ColorObjectAlmirahGame.this.ivId.clearAnimation();
                ColorObjectAlmirahGame.this.mediaPlayer.playSound(R.raw.drag_wrong);
                ((View) dragEvent.getLocalState()).setVisibility(0);
                ColorObjectAlmirahGame.this.startBinFoodAnimation();
                return true;
            }
            if (!ColorObjectAlmirahGame.this.dropEventNotHandled(dragEvent) || ColorObjectAlmirahGame.this.k > ColorObjectAlmirahGame.this.item_count) {
                return true;
            }
            ColorObjectAlmirahGame.this.ivId.clearAnimation();
            ColorObjectAlmirahGame.this.visibleAllView();
            ColorObjectAlmirahGame.this.startBinFoodAnimation();
            return true;
        }
    }

    /* access modifiers changed from: private */
    public void visibleAllView() {
        ImageView imageView = this.imageQuiz;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
    }

    /* access modifiers changed from: private */
    public boolean dropEventNotHandled(DragEvent dragEvent) {
        return !dragEvent.getResult();
    }

    public int getRandomInt(int i2, int i3) {
        return new Random().nextInt((i3 - i2) + 1) + i2;
    }

    public ArrayList<Integer> getRandomNonRepeatingIntegers(int i2, int i3, int i4) {
        ArrayList<Integer> arrayList = new ArrayList<>();
        while (arrayList.size() < i2 - 1) {
            int randomInt = getRandomInt(i3, i4);
            if (!arrayList.contains(Integer.valueOf(randomInt))) {
                arrayList.add(Integer.valueOf(randomInt));
            }
        }
        return arrayList;
    }

    private void setRandomNoColor1() {
        ArrayList<Integer> randomNonRepeatingIntegers = getRandomNonRepeatingIntegers(this.color1ArrNum.size(), 0, this.color1ArrNum.size() - 1);
        this.randomCorrect1 = this.color1ArrNum.get(randomNonRepeatingIntegers.get(0).intValue());
        this.randomCorrect2 = this.color1ArrNum.get(randomNonRepeatingIntegers.get(1).intValue());
        this.randomCorrect3 = this.color1ArrNum.get(randomNonRepeatingIntegers.get(2).intValue());
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.randomCorrect1);
        arrayList.add(this.randomCorrect2);
        arrayList.add(this.randomCorrect3);
        Collections.shuffle(arrayList);
        this.num1 = new int[arrayList.size()];
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            this.num1[i2] = ((Integer) arrayList.get(i2)).intValue();
        }
    }

    private void setRandomNoColor2() {
        ArrayList<Integer> randomNonRepeatingIntegers = getRandomNonRepeatingIntegers(this.color2ArrNum.size(), 0, this.color2ArrNum.size() - 1);
        this.randomCorrect1 = this.color2ArrNum.get(randomNonRepeatingIntegers.get(0).intValue());
        this.randomCorrect2 = this.color2ArrNum.get(randomNonRepeatingIntegers.get(1).intValue());
        this.randomCorrect3 = this.color2ArrNum.get(randomNonRepeatingIntegers.get(2).intValue());
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.randomCorrect1);
        arrayList.add(this.randomCorrect2);
        arrayList.add(this.randomCorrect3);
        Collections.shuffle(arrayList);
        this.num2 = new int[arrayList.size()];
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            this.num2[i2] = ((Integer) arrayList.get(i2)).intValue();
        }
    }

    private void setRandomNoColor3() {
        ArrayList<Integer> randomNonRepeatingIntegers = getRandomNonRepeatingIntegers(this.color3ArrNum.size(), 0, this.color3ArrNum.size() - 1);
        this.randomCorrect1 = this.color3ArrNum.get(randomNonRepeatingIntegers.get(0).intValue());
        this.randomCorrect2 = this.color3ArrNum.get(randomNonRepeatingIntegers.get(1).intValue());
        this.randomCorrect3 = this.color3ArrNum.get(randomNonRepeatingIntegers.get(2).intValue());
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.randomCorrect1);
        arrayList.add(this.randomCorrect2);
        arrayList.add(this.randomCorrect3);
        Collections.shuffle(arrayList);
        this.num3 = new int[arrayList.size()];
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            this.num3[i2] = ((Integer) arrayList.get(i2)).intValue();
        }
    }

    private void shuffleAllObjectsArray() {
        Collections.shuffle(this.num);
        this.numAfterShuffle = new int[this.num.size()];
        for (int i2 = 0; i2 < this.num.size(); i2++) {
            this.numAfterShuffle[i2] = this.num.get(i2).intValue();
        }
    }

    private void addAllObjectsNoIntoArray() {
        this.num.add(Integer.valueOf(this.num1[0]));
        this.num.add(Integer.valueOf(this.num1[1]));
        this.num.add(Integer.valueOf(this.num1[2]));
        this.num.add(Integer.valueOf(this.num2[0]));
        this.num.add(Integer.valueOf(this.num2[1]));
        this.num.add(Integer.valueOf(this.num2[2]));
        this.num.add(Integer.valueOf(this.num3[0]));
        this.num.add(Integer.valueOf(this.num3[1]));
        this.num.add(Integer.valueOf(this.num3[2]));
    }

    /* access modifiers changed from: private */
    public void refreshRandomNo() {
        System.err.println("refreshRandomNo");
        int i2 = this.k;
        if (i2 == 0) {
            this.randomCorrect = Integer.valueOf(this.numAfterShuffle[0]);
        } else if (i2 == 1) {
            this.randomCorrect = Integer.valueOf(this.numAfterShuffle[1]);
        } else if (i2 == 2) {
            this.randomCorrect = Integer.valueOf(this.numAfterShuffle[2]);
        } else if (i2 == 3) {
            this.randomCorrect = Integer.valueOf(this.numAfterShuffle[3]);
        } else if (i2 == 4) {
            this.randomCorrect = Integer.valueOf(this.numAfterShuffle[4]);
        } else if (i2 == 5) {
            this.randomCorrect = Integer.valueOf(this.numAfterShuffle[5]);
        } else if (i2 == 6) {
            this.randomCorrect = Integer.valueOf(this.numAfterShuffle[6]);
        } else if (i2 == 7) {
            this.randomCorrect = Integer.valueOf(this.numAfterShuffle[7]);
        } else if (i2 == 8) {
            this.randomCorrect = Integer.valueOf(this.numAfterShuffle[8]);
        }
        PrintStream printStream = System.err;
        printStream.println("refreshRandomNo::" + this.k + "---" + this.randomCorrect);
    }

    private void setRandomAnimalImages() {
        this.myImage1.setTag(Integer.valueOf(this.num1[0]));
        this.myImage2.setTag(Integer.valueOf(this.num1[1]));
        this.myImage3.setTag(Integer.valueOf(this.num1[2]));
        this.myImage4.setTag(Integer.valueOf(this.num2[0]));
        this.myImage5.setTag(Integer.valueOf(this.num2[1]));
        this.myImage6.setTag(Integer.valueOf(this.num2[2]));
        this.myImage7.setTag(Integer.valueOf(this.num3[0]));
        this.myImage8.setTag(Integer.valueOf(this.num3[1]));
        this.myImage9.setTag(Integer.valueOf(this.num3[2]));
        this.rl1.setTag(Integer.valueOf(this.imageClassList.get(this.num1[0]).getImageType()));
        this.rl2.setTag(Integer.valueOf(this.imageClassList.get(this.num2[0]).getImageType()));
        this.rl3.setTag(Integer.valueOf(this.imageClassList.get(this.num3[0]).getImageType()));
        this.myImage1.setImageResource(this.imageClassList.get(this.num1[0]).getImageResourceId());
        this.myImage2.setImageResource(this.imageClassList.get(this.num1[1]).getImageResourceId());
        this.myImage3.setImageResource(this.imageClassList.get(this.num1[2]).getImageResourceId());
        this.myImage4.setImageResource(this.imageClassList.get(this.num2[0]).getImageResourceId());
        this.myImage5.setImageResource(this.imageClassList.get(this.num2[1]).getImageResourceId());
        this.myImage6.setImageResource(this.imageClassList.get(this.num2[2]).getImageResourceId());
        this.myImage7.setImageResource(this.imageClassList.get(this.num3[0]).getImageResourceId());
        this.myImage8.setImageResource(this.imageClassList.get(this.num3[1]).getImageResourceId());
        this.myImage9.setImageResource(this.imageClassList.get(this.num3[2]).getImageResourceId());
    }

    public void removeListItem() {
        ArrayList<ImageClass> arrayList = this.imageClassList;
        arrayList.removeAll(arrayList);
    }

    /* access modifiers changed from: private */
    public void setAlpha(ImageView imageView, float f) {
        imageView.setAlpha(f);
    }

    public void createcolorSet() {
        this.color1 = new ImageClass(R.drawable.co_r1, false, R.raw.click, true, R.raw.click, R.string.app_name, R.color.eColor, 0);
        this.color2 = new ImageClass(R.drawable.co_r2, false, R.raw.click, true, R.raw.click, R.string.app_name, R.color.eColor, 0);
        this.color3 = new ImageClass(R.drawable.co_r3, false, R.raw.click, true, R.raw.click, R.string.app_name, R.color.eColor, 0);
        this.color4 = new ImageClass(R.drawable.obj_s7, false, R.raw.click, true, R.raw.click, R.string.app_name, R.color.eColor, 0);
        this.color5 = new ImageClass(R.drawable.obj_t8, false, R.raw.click, true, R.raw.click, R.string.app_name, R.color.eColor, 0);
        this.color6 = new ImageClass(R.drawable.co_y1, false, R.raw.click, true, R.raw.click, R.string.app_name, R.color.cColor, 1);
        this.color7 = new ImageClass(R.drawable.co_y2, false, R.raw.click, true, R.raw.click, R.string.app_name, R.color.cColor, 1);
        this.color8 = new ImageClass(R.drawable.co_y3, false, R.raw.click, true, R.raw.click, R.string.app_name, R.color.cColor, 1);
        this.color9 = new ImageClass(R.drawable.co_y4, false, R.raw.click, true, R.raw.click, R.string.app_name, R.color.cColor, 1);
        this.color10 = new ImageClass(R.drawable.co_y5, false, R.raw.click, true, R.raw.click, R.string.app_name, R.color.cColor, 1);
        this.color11 = new ImageClass(R.drawable.co_b1, false, R.raw.click, true, R.raw.click, R.string.app_name, R.color.wColor, 3);
        this.color12 = new ImageClass(R.drawable.co_b2, false, R.raw.click, true, R.raw.click, R.string.app_name, R.color.wColor, 3);
        this.color13 = new ImageClass(R.drawable.co_b3, false, R.raw.click, true, R.raw.click, R.string.app_name, R.color.wColor, 3);
        this.color14 = new ImageClass(R.drawable.co_b4, false, R.raw.click, true, R.raw.click, R.string.app_name, R.color.wColor, 3);
        this.color15 = new ImageClass(R.drawable.co_b5, false, R.raw.click, true, R.raw.click, R.string.app_name, R.color.wColor, 3);
        this.color16 = new ImageClass(R.drawable.co_b6, false, R.raw.click, true, R.raw.click, R.string.app_name, R.color.p1Color, 3);
        this.color17 = new ImageClass(R.drawable.co_g1, false, R.raw.click, true, R.raw.click, R.string.app_name, R.color.p1Color, 2);
        this.color18 = new ImageClass(R.drawable.co_g2, false, R.raw.click, true, R.raw.click, R.string.app_name, R.color.p1Color, 2);
        this.color19 = new ImageClass(R.drawable.co_g3, false, R.raw.click, true, R.raw.click, R.string.app_name, R.color.p1Color, 2);
        this.color20 = new ImageClass(R.drawable.co_g4, false, R.raw.click, true, R.raw.click, R.string.app_name, R.color.p1Color, 2);
        this.color21 = new ImageClass(R.drawable.co_g5, false, R.raw.click, true, R.raw.click, R.string.app_name, R.color.bColor, 2);
        this.color22 = new ImageClass(R.drawable.co_g6, false, R.raw.click, true, R.raw.click, R.string.app_name, R.color.bColor, 2);
        this.color23 = new ImageClass(R.drawable.co_p1, false, R.raw.click, true, R.raw.click, R.string.app_name, R.color.bColor, 4);
        this.color24 = new ImageClass(R.drawable.co_p2, false, R.raw.click, true, R.raw.click, R.string.app_name, R.color.bColor, 4);
        this.color25 = new ImageClass(R.drawable.co_p3, false, R.raw.click, true, R.raw.click, R.string.app_name, R.color.bColor, 4);
        this.color26 = new ImageClass(R.drawable.co_p4, false, R.raw.click, true, R.raw.click, R.string.app_name, R.color.color23, 4);
        this.color27 = new ImageClass(R.drawable.co_p5, false, R.raw.click, true, R.raw.click, R.string.app_name, R.color.color23, 4);
        this.color28 = new ImageClass(R.drawable.co_p6, false, R.raw.click, true, R.raw.click, R.string.app_name, R.color.color23, 5);
        this.color29 = new ImageClass(R.drawable.co_br1, false, R.raw.click, true, R.raw.click, R.string.app_name, R.color.color23, 5);
        this.color30 = new ImageClass(R.drawable.co_br2, false, R.raw.click, true, R.raw.click, R.string.app_name, R.color.color23, 5);
        this.color31 = new ImageClass(R.drawable.co_br3, false, R.raw.click, true, R.raw.click, R.string.app_name, R.color.color23, 5);
        this.color32 = new ImageClass(R.drawable.co_br4, false, R.raw.click, true, R.raw.click, R.string.app_name, R.color.color23, 5);
        this.color33 = new ImageClass(R.drawable.co_br5, false, R.raw.click, true, R.raw.click, R.string.app_name, R.color.color23, 5);
        this.color34 = new ImageClass(R.drawable.co_br6, false, R.raw.click, true, R.raw.click, R.string.app_name, R.color.color23, 5);
        this.color35 = new ImageClass(R.drawable.co_br7, false, R.raw.click, true, R.raw.click, R.string.app_name, R.color.color23, 5);
    }

    public void addcolorSet() {
        removeListItem();
        this.imageClassList.add(this.color1);
        this.imageClassList.add(this.color2);
        this.imageClassList.add(this.color3);
        this.imageClassList.add(this.color4);
        this.imageClassList.add(this.color5);
        this.imageClassList.add(this.color6);
        this.imageClassList.add(this.color7);
        this.imageClassList.add(this.color8);
        this.imageClassList.add(this.color9);
        this.imageClassList.add(this.color10);
        this.imageClassList.add(this.color11);
        this.imageClassList.add(this.color12);
        this.imageClassList.add(this.color13);
        this.imageClassList.add(this.color14);
        this.imageClassList.add(this.color15);
        this.imageClassList.add(this.color16);
        this.imageClassList.add(this.color17);
        this.imageClassList.add(this.color18);
        this.imageClassList.add(this.color19);
        this.imageClassList.add(this.color20);
        this.imageClassList.add(this.color21);
        this.imageClassList.add(this.color22);
        this.imageClassList.add(this.color23);
        this.imageClassList.add(this.color24);
        this.imageClassList.add(this.color25);
        this.imageClassList.add(this.color26);
        this.imageClassList.add(this.color27);
        this.imageClassList.add(this.color28);
        this.imageClassList.add(this.color29);
        this.imageClassList.add(this.color30);
        this.imageClassList.add(this.color31);
        this.imageClassList.add(this.color32);
        this.imageClassList.add(this.color33);
        this.imageClassList.add(this.color34);
        this.imageClassList.add(this.color35);
    }

    /* access modifiers changed from: private */
    public ImageView getSelectedImageID() {
        if (this.myImage1.getTag().equals(this.randomCorrect)) {
            return this.myImage1;
        }
        if (this.myImage2.getTag().equals(this.randomCorrect)) {
            return this.myImage2;
        }
        if (this.myImage3.getTag().equals(this.randomCorrect)) {
            return this.myImage3;
        }
        if (this.myImage4.getTag().equals(this.randomCorrect)) {
            return this.myImage4;
        }
        if (this.myImage5.getTag().equals(this.randomCorrect)) {
            return this.myImage5;
        }
        if (this.myImage6.getTag().equals(this.randomCorrect)) {
            return this.myImage6;
        }
        if (this.myImage7.getTag().equals(this.randomCorrect)) {
            return this.myImage7;
        }
        if (this.myImage8.getTag().equals(this.randomCorrect)) {
            return this.myImage8;
        }
        if (this.myImage9.getTag().equals(this.randomCorrect)) {
            return this.myImage9;
        }
        return this.myImage1;
    }

    public void onDestroy() {
        super.onDestroy();
    }
}
