package com.kids.colorandshapesBenTen.games;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TableLayout;
import android.widget.TableRow;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import androidx.work.WorkRequest;


import com.kids.colorandshapesBenTen.MainActivity;
import com.kids.colorandshapesBenTen.R;

import com.kids.colorandshapesBenTen.lockActivity;
import com.kids.colorandshapesBenTen.media.MyMediaPlayer;
import com.kids.colorandshapesBenTen.pojo.Card;
import com.kids.colorandshapesBenTen.tools.DisplayManager;
import com.kids.colorandshapesBenTen.tools.RemoveBackButton;
import com.kids.colorandshapesBenTen.util.SharedPreference;
import com.plattysoft.leonids.ParticleSystem;
import java.io.PrintStream;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

public class Shape_Memory extends Activity implements View.OnClickListener {
    private static int COL_COUNT = -1;
    private static int ROW_COUNT = -1;
    /* access modifiers changed from: private */
    public static Object lock = new Object();
    private Animation animation;
    /* access modifiers changed from: private */
    public Integer backImage;
    private ImageView btnExit;
    private ImageView btnHome;
    private ButtonListener buttonListener;
    /* access modifiers changed from: private */
    public int[][] cards;
    /* access modifiers changed from: private */
    public boolean checking = false;
    private Context context;
    private int customMargin;
    /* access modifiers changed from: private */
    public Card firstCard;
    /* access modifiers changed from: private */
    public UpdateCardsHandler handler;
    private int height;
    private boolean homeButtonClicked = false;
    private Intent i;
    /* access modifiers changed from: private */
    public List<Integer> images;
    private Intent intent;
    private TableLayout mainTable;
    /* access modifiers changed from: private */
    public boolean matched = false;
    /* access modifiers changed from: private */
    public MyMediaPlayer mediaPlayer;
    
    /* access modifiers changed from: private */
    public boolean poppingAnimationStart = false;
    /* access modifiers changed from: private */
    public Card seconedCard;
    int turns = 0;
    private int width;

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        loadImages();
        setContentView(R.layout.memory_shape);
        this.homeButtonClicked = false;
        this.handler = new UpdateCardsHandler();
        setRequestedOrientation(1);
        setMediaPlyer();
        measureDisplay();
        ImageView imageView = (ImageView) findViewById(R.id.btnExit);
        this.btnExit = imageView;
        imageView.setOnClickListener(this);
        if (SharedPreference.getBuyChoise(this) > 0) {
            MainActivity.isBuy = Boolean.TRUE;
        }
        this.backImage = Integer.valueOf(R.drawable.back1);
        this.buttonListener = new ButtonListener();
        this.mainTable = (TableLayout) findViewById(R.id.TableLayout03);
        this.mainTable.setLayoutParams(new TableRow.LayoutParams(-1, -1));
        this.context = this.mainTable.getContext();
        newGame(2, 3);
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
        this.homeButtonClicked = true;

        this.mediaPlayer.StopMp();
        this.mediaPlayer.playSound(R.raw.click);
        finish();
    }

    /* access modifiers changed from: private */
    public void startCardFlipAnimation(ImageView imageView) {
        this.mediaPlayer.playSound(R.raw.pop);
        Animation loadAnimation = AnimationUtils.loadAnimation(this, R.anim.flip);
        this.animation = loadAnimation;
        imageView.startAnimation(loadAnimation);
        this.animation.setAnimationListener(new Animation.AnimationListener() {
            public void onAnimationEnd(Animation animation) {
            }

            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
            }
        });
    }

    /* access modifiers changed from: private */
    public void startCardFlipAnimation1(final ImageView imageView) {
        this.mediaPlayer.playSound(R.raw.pop);
        Animation loadAnimation = AnimationUtils.loadAnimation(this, R.anim.flip);
        this.animation = loadAnimation;
        loadAnimation.setDuration(100);
        imageView.startAnimation(this.animation);
        this.animation.setAnimationListener(new Animation.AnimationListener() {
            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
            }

            public void onAnimationEnd(Animation animation) {
                imageView.setImageResource(R.color.trans);
                imageView.setImageResource(R.color.trans);
            }
        });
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
    public void startShapePopAnimation(final ImageView imageView) {
        System.err.println("chekingg ::startShapePopAnimation");
        this.mediaPlayer.playSound(R.raw.memory_correct);
        Animation loadAnimation = AnimationUtils.loadAnimation(this, R.anim.pop_in);
        this.animation = loadAnimation;
        loadAnimation.setDuration(100);
        imageView.startAnimation(this.animation);
        this.animation.setAnimationListener(new Animation.AnimationListener() {
            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
                imageView.setClickable(false);
            }

            public void onAnimationEnd(Animation animation) {
                System.err.println("chekingg ::onAnimationEnd");
                imageView.setVisibility(4);
                boolean unused = Shape_Memory.this.matched = true;
                boolean unused2 = Shape_Memory.this.checking = false;
                if (Shape_Memory.this.turns < 2) {
                    if (Shape_Memory.this.matched) {
                        Shape_Memory.this.turns++;
                    }
                    boolean unused3 = Shape_Memory.this.poppingAnimationStart = false;
                    return;
                }
                Shape_Memory.this.mediaPlayer.playSound(R.raw.yupi);
                Shape_Memory.this.startOneEmitterParticle();
                new Handler().postDelayed(new Runnable() {
                    public void run() {
                        Shape_Memory.this.restartActivity();
                    }
                }, 5000);
            }
        });
    }

    /* access modifiers changed from: private */
    public void startShapePopAnimation1(final ImageView imageView) {
        this.mediaPlayer.playSound(R.raw.memory_correct);
        Animation loadAnimation = AnimationUtils.loadAnimation(this, R.anim.pop_in);
        this.animation = loadAnimation;
        loadAnimation.setDuration(100);
        imageView.startAnimation(this.animation);
        this.animation.setAnimationListener(new Animation.AnimationListener() {
            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
                imageView.setClickable(false);
                boolean unused = Shape_Memory.this.poppingAnimationStart = true;
            }

            public void onAnimationEnd(Animation animation) {
                imageView.setVisibility(4);
                boolean unused = Shape_Memory.this.matched = true;
                boolean unused2 = Shape_Memory.this.checking = false;
            }
        });
    }

    private void measureDisplay() {
        this.width = DisplayManager.getScreenWidth(this);
        this.height = DisplayManager.getScreenHeight(this);
    }

    private void newGame(int i2, int i3) {
        ROW_COUNT = i3;
        COL_COUNT = i2;
        int[] iArr = new int[2];
        iArr[1] = i3;
        iArr[0] = i2;
        this.cards = (int[][]) Array.newInstance(int.class, iArr);
        TableRow tableRow = (TableRow) findViewById(R.id.TableRow03);
        tableRow.removeAllViews();
        TableLayout tableLayout = new TableLayout(this.context);
        this.mainTable = tableLayout;
        tableRow.addView(tableLayout);
        for (int i4 = 0; i4 < ROW_COUNT; i4++) {
            this.mainTable.addView(createRow(i4));
        }
        this.firstCard = null;
        loadCards();
    }

    private void loadImages() {
        ArrayList arrayList = new ArrayList();
        this.images = arrayList;
        arrayList.add(Integer.valueOf(R.drawable.obj_c1));
        this.images.add(Integer.valueOf(R.drawable.obj_c2));
        this.images.add(Integer.valueOf(R.drawable.obj_c3));
        this.images.add(Integer.valueOf(R.drawable.obj_c4));
        this.images.add(Integer.valueOf(R.drawable.obj_c5));
        this.images.add(Integer.valueOf(R.drawable.obj_c6));
        this.images.add(Integer.valueOf(R.drawable.obj_c7));
        this.images.add(Integer.valueOf(R.drawable.obj_c8));
        this.images.add(Integer.valueOf(R.drawable.obj_c9));
        this.images.add(Integer.valueOf(R.drawable.obj_c10));
        this.images.add(Integer.valueOf(R.drawable.obj_c11));
        this.images.add(Integer.valueOf(R.drawable.obj_c12));
        this.images.add(Integer.valueOf(R.drawable.obj_o1));
        this.images.add(Integer.valueOf(R.drawable.obj_o2));
        this.images.add(Integer.valueOf(R.drawable.obj_o3));
        this.images.add(Integer.valueOf(R.drawable.obj_o4));
        this.images.add(Integer.valueOf(R.drawable.obj_o5));
        this.images.add(Integer.valueOf(R.drawable.obj_o6));
        this.images.add(Integer.valueOf(R.drawable.obj_o7));
        this.images.add(Integer.valueOf(R.drawable.obj_o8));
        this.images.add(Integer.valueOf(R.drawable.obj_o9));
        this.images.add(Integer.valueOf(R.drawable.obj_r1));
        this.images.add(Integer.valueOf(R.drawable.obj_r2));
        this.images.add(Integer.valueOf(R.drawable.obj_r3));
        this.images.add(Integer.valueOf(R.drawable.obj_r4));
        this.images.add(Integer.valueOf(R.drawable.obj_r5));
        this.images.add(Integer.valueOf(R.drawable.obj_r6));
        this.images.add(Integer.valueOf(R.drawable.obj_r7));
        this.images.add(Integer.valueOf(R.drawable.obj_r8));
        this.images.add(Integer.valueOf(R.drawable.obj_r9));
        this.images.add(Integer.valueOf(R.drawable.obj_s1));
        this.images.add(Integer.valueOf(R.drawable.obj_s2));
        this.images.add(Integer.valueOf(R.drawable.obj_s3));
        this.images.add(Integer.valueOf(R.drawable.obj_s4));
        this.images.add(Integer.valueOf(R.drawable.obj_s5));
        this.images.add(Integer.valueOf(R.drawable.obj_s6));
        this.images.add(Integer.valueOf(R.drawable.obj_s7));
        this.images.add(Integer.valueOf(R.drawable.obj_s8));
        this.images.add(Integer.valueOf(R.drawable.obj_s9));
        this.images.add(Integer.valueOf(R.drawable.obj_t1));
        this.images.add(Integer.valueOf(R.drawable.obj_t2));
        this.images.add(Integer.valueOf(R.drawable.obj_t3));
        this.images.add(Integer.valueOf(R.drawable.obj_t4));
        this.images.add(Integer.valueOf(R.drawable.obj_t5));
        this.images.add(Integer.valueOf(R.drawable.obj_t6));
        this.images.add(Integer.valueOf(R.drawable.obj_t7));
        this.images.add(Integer.valueOf(R.drawable.obj_t8));
        shuffleArray(this.images);
    }

    private void shuffleArray(List<Integer> list) {
        Collections.shuffle(list);
    }

    private void loadCards() {
        try {
            int i2 = ROW_COUNT * COL_COUNT;
            Log.i("loadCards()", "size=" + i2);
            ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 < i2; i3++) {
                arrayList.add(new Integer(i3));
            }
            Random random = new Random();
            int i4 = i2 - 1;
            while (i4 >= 0) {
                int intValue = ((Integer) arrayList.remove(i4 > 0 ? random.nextInt(i4) : 0)).intValue();
                int[][] iArr = this.cards;
                int i5 = COL_COUNT;
                iArr[i4 % i5][i4 / i5] = intValue % (i2 / 2);
                StringBuilder sb = new StringBuilder();
                sb.append("card[");
                sb.append(i4 % COL_COUNT);
                sb.append("][");
                sb.append(i4 / COL_COUNT);
                sb.append("]=");
                int[][] iArr2 = this.cards;
                int i6 = COL_COUNT;
                sb.append(iArr2[i4 % i6][i4 / i6]);
                Log.i("loadCards()", sb.toString());
                i4--;
            }
        } catch (Exception e) {
            Log.e("loadCards()", e + "");
        }
    }

    private TableRow createRow(int i2) {
        TableRow tableRow = new TableRow(this.context);
        tableRow.setHorizontalGravity(17);
        tableRow.setVerticalGravity(17);
        tableRow.setGravity(17);
        for (int i3 = 0; i3 < COL_COUNT; i3++) {
            tableRow.addView(createImageButton(i3, i2));
        }
        return tableRow;
    }

    private View createImageButton(int i2, int i3) {
        ImageView imageView = new ImageView(this.context);
        imageView.setBackgroundResource(this.backImage.intValue());
        imageView.setId((i2 * 100) + i3);
        imageView.setLayoutParams(new TableRow.LayoutParams((this.width / COL_COUNT) - getMarginCheckScreenSize(), this.height / (ROW_COUNT + 1)));
        imageView.setOnClickListener(this.buttonListener);
        return imageView;
    }

    private int getMarginCheckScreenSize() {
        if ((getResources().getConfiguration().screenLayout & 15) == 3) {
            Log.d("Screen Size: ", "LARGE");
            this.customMargin = 50;
            return 50;
        } else if ((getResources().getConfiguration().screenLayout & 15) == 2) {
            Log.d("Screen Size: ", "NORMAL");
            this.customMargin = 100;
            return 100;
        } else if ((getResources().getConfiguration().screenLayout & 15) == 1) {
            Log.d("Screen Size: ", "SMALL");
            this.customMargin = 100;
            return 100;
        } else if ((getResources().getConfiguration().screenLayout & 15) == 4) {
            Log.d("Screen Size: ", "XLARGE");
            this.customMargin = 30;
            return 30;
        } else {
            Log.d("Screen Size: ", "UNKNOWN_CATEGORY_SCREEN_SIZE");
            this.customMargin = 100;
            return 100;
        }
    }

    public void onClick(View view) {
        view.setFocusableInTouchMode(true);
        view.requestFocus();
        view.setFocusableInTouchMode(false);
        if (view.getId() == R.id.btnExit) {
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
                Shape_Memory.this.finishActivity();
            }
        });
        imageView.startAnimation(loadAnimation);
    }

    public void playClickSound() {
        this.mediaPlayer.StopMp();
        this.mediaPlayer.playSound(R.raw.click);
    }

    class ButtonListener implements View.OnClickListener {
        ButtonListener() {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:13:0x002d, code lost:
            return;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void onClick(View r4) {
            /*
                r3 = this;
                java.lang.Object r0 = com.kids.colorandshapesBenTen.games.Shape_Memory.lock
                monitor-enter(r0)
                com.kids.colorandshapesBenTen.games.Shape_Memory r1 = com.kids.colorandshapesBenTen.games.Shape_Memory.this     // Catch:{ all -> 0x002e }
                boolean r1 = r1.poppingAnimationStart     // Catch:{ all -> 0x002e }
                if (r1 != 0) goto L_0x002c
                com.kids.colorandshapesBenTen.games.Shape_Memory r1 = com.kids.colorandshapesBenTen.games.Shape_Memory.this     // Catch:{ all -> 0x002e }
                com.kids.colorandshapesBenTen.pojo.Card r1 = r1.firstCard     // Catch:{ all -> 0x002e }
                if (r1 == 0) goto L_0x001f
                com.kids.colorandshapesBenTen.games.Shape_Memory r1 = com.kids.colorandshapesBenTen.games.Shape_Memory.this     // Catch:{ all -> 0x002e }
                com.kids.colorandshapesBenTen.pojo.Card r1 = r1.seconedCard     // Catch:{ all -> 0x002e }
                if (r1 == 0) goto L_0x001f
                monitor-exit(r0)     // Catch:{ all -> 0x002e }
                return
            L_0x001f:
                int r1 = r4.getId()     // Catch:{ all -> 0x002e }
                int r2 = r1 / 100
                int r1 = r1 % 100
                android.widget.ImageView r4 = (android.widget.ImageView) r4     // Catch:{ all -> 0x002e }
                r3.turnCard(r4, r2, r1)     // Catch:{ all -> 0x002e }
            L_0x002c:
                monitor-exit(r0)     // Catch:{ all -> 0x002e }
                return
            L_0x002e:
                r4 = move-exception
                monitor-exit(r0)     // Catch:{ all -> 0x002e }
                throw r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kids.colorandshapesBenTen.games.Shape_Memory.ButtonListener.onClick(android.view.View):void");
        }

        private void turnCard(ImageView imageView, int i, int i2) {
            Shape_Memory.this.startCardFlipAnimation(imageView);
            imageView.setBackgroundResource(R.color.trans);
            imageView.setImageResource(((Integer) Shape_Memory.this.images.get(Shape_Memory.this.cards[i][i2])).intValue());
            if (Shape_Memory.this.firstCard == null) {
                Card unused = Shape_Memory.this.firstCard = new Card(imageView, i, i2);
            } else if (Shape_Memory.this.firstCard.x != i || Shape_Memory.this.firstCard.y != i2) {
                Card unused2 = Shape_Memory.this.seconedCard = new Card(imageView, i, i2);
                new Timer(false).schedule(new TimerTask() {
                    public void run() {
                        try {
                            synchronized (Shape_Memory.lock) {
                                Shape_Memory.this.handler.sendEmptyMessage(0);
                            }
                        } catch (Exception e) {
                            Log.e("E1", e.getMessage());
                        }
                    }
                }, 1300);
            }
        }
    }

    class UpdateCardsHandler extends Handler {
        UpdateCardsHandler() {
        }

        public void handleMessage(Message message) {
            synchronized (Shape_Memory.lock) {
                PrintStream printStream = System.err;
                printStream.println("chekinggggggggg ::" + Shape_Memory.this.poppingAnimationStart);
                if (!Shape_Memory.this.poppingAnimationStart && Shape_Memory.this.turns < 3) {
                    checkCards();
                }
            }
        }

        public void checkCards() {
            PrintStream printStream = System.err;
            printStream.println("chekingg turns::" + Shape_Memory.this.turns);
            if (Shape_Memory.this.cards[Shape_Memory.this.seconedCard.x][Shape_Memory.this.seconedCard.y] == Shape_Memory.this.cards[Shape_Memory.this.firstCard.x][Shape_Memory.this.firstCard.y]) {
                boolean unused = Shape_Memory.this.checking = true;
                Shape_Memory shape_Memory = Shape_Memory.this;
                shape_Memory.startShapePopAnimation1(shape_Memory.firstCard.button);
                Shape_Memory shape_Memory2 = Shape_Memory.this;
                shape_Memory2.startShapePopAnimation(shape_Memory2.seconedCard.button);
            } else {
                boolean unused2 = Shape_Memory.this.matched = false;
                Shape_Memory.this.seconedCard.button.setImageResource(R.drawable.transparent);
                Shape_Memory.this.firstCard.button.setImageResource(R.drawable.transparent);
                Shape_Memory.this.seconedCard.button.setBackgroundResource(Shape_Memory.this.backImage.intValue());
                Shape_Memory.this.firstCard.button.setBackgroundResource(Shape_Memory.this.backImage.intValue());
                Shape_Memory shape_Memory3 = Shape_Memory.this;
                shape_Memory3.startCardFlipAnimation1(shape_Memory3.seconedCard.button);
                Shape_Memory shape_Memory4 = Shape_Memory.this;
                shape_Memory4.startCardFlipAnimation1(shape_Memory4.firstCard.button);
            }
            Card unused3 = Shape_Memory.this.firstCard = null;
            Card unused4 = Shape_Memory.this.seconedCard = null;
        }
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

    /* access modifiers changed from: protected */
    public void onPause() {
        super.onPause();
    }

    /* access modifiers changed from: protected */
    public void onStop() {
        super.onStop();
        this.mediaPlayer.StopMp();
    }

    public void onBackPressed() {
        finishActivity();
    }

    private void setMediaPlyer() {
        this.mediaPlayer = new MyMediaPlayer(this);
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

    public int getRandomInt(int i2, int i3) {
        return new Random().nextInt((i3 - i2) + 1) + i2;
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

    private void startOneShotParticle(ImageView imageView) {
        new ParticleSystem((Activity) this, 100, (int) R.drawable.spark, 600).setSpeedRange(0.25f, 0.45f).oneShot(imageView, 20);
    }
}
