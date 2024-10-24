package com.kids.colorandshapesBenTen.games;

import android.app.Activity;
import android.content.ClipData;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.DragEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.work.WorkRequest;

import com.kids.colorandshapesBenTen.R;

import com.kids.colorandshapesBenTen.media.MyMediaPlayer;
import com.kids.colorandshapesBenTen.pojo.ImageClassOctopus;
import com.kids.colorandshapesBenTen.tools.RemoveBackButton;
import com.kids.colorandshapesBenTen.util.SharedPreference;
import com.plattysoft.leonids.ParticleSystem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class ColorOctopusDragMatch extends Activity implements View.OnClickListener {
    public static int SET = 0;
    public static int SET1 = 1;
    public static int SET2 = 2;
    public static int SET3 = 3;
    public static int SET4 = 4;
    /* access modifiers changed from: private */
    public ArrayList<ImageClassOctopus> ImageClassListColor;
    private Animation anim;
    private Animation animation;
    private Animation animation21;
    private Animation animation22;
    private Animation animation23;
    private ImageView btnExit;
    private ImageView btnHome;
    private ImageView clickedOctopusId;
    ImageClassOctopus color1;
    ImageClassOctopus color2;
    ImageClassOctopus color3;
    ImageClassOctopus color4;
    ImageClassOctopus color5;
    ImageClassOctopus color6;
    ImageClassOctopus color7;
    ImageClassOctopus color8;
    private LinearLayout color_rl;
    private boolean dragEnded = false;
    private ImageView dust;
    private boolean homeButtonClicked = false;
    /* access modifiers changed from: private */
    public int i = 0;
    private Intent intent;
    /* access modifiers changed from: private */
    public int item_count = 3;
    /* access modifiers changed from: private */
    public int item_count_complete = 8;
    private String mLang;
    /* access modifiers changed from: private */
    public MyMediaPlayer mediaPlayer;
    /* access modifiers changed from: private */
    public ImageView myImage1;
    /* access modifiers changed from: private */
    public ImageView myImage2;
    /* access modifiers changed from: private */
    public ImageView myImage3;
    /* access modifiers changed from: private */
    public ImageView myImage4;
    /* access modifiers changed from: private */
    public ImageView myImage5;
    /* access modifiers changed from: private */
    public ImageView myImage6;
    private int[] num;
    private int[] numBottom;
    int posOnRandomSelection;
    private Integer randomCorrect1;
    private Integer randomCorrect2;
    private Integer randomCorrect3;
    private TranslateAnimation translate2;
    /* access modifiers changed from: private */
    public View view;

    static /* synthetic */ int access$1208(ColorOctopusDragMatch colorOctopusDragMatch) {
        int i2 = colorOctopusDragMatch.i;
        colorOctopusDragMatch.i = i2 + 1;
        return i2;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.octopus_color_game);
        setRequestedOrientation(1);
        MyMediaPlayer myMediaPlayer = new MyMediaPlayer(this);
        this.mediaPlayer = myMediaPlayer;
        myMediaPlayer.playSound(R.raw.matchingpair);
        if (this.ImageClassListColor == null) {
            this.ImageClassListColor = new ArrayList<>();
        }
        Animation loadAnimation = AnimationUtils.loadAnimation(this, R.anim.shake_shapes);
        this.anim = loadAnimation;
        loadAnimation.setDuration(320);
        this.anim.setAnimationListener(new Animation.AnimationListener() {
            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
            }

            public void onAnimationEnd(Animation animation) {
                ColorOctopusDragMatch colorOctopusDragMatch = ColorOctopusDragMatch.this;
                colorOctopusDragMatch.startAnimation(colorOctopusDragMatch.getClickedOctopusId());
            }
        });
        createcolorSet();
        addColorSet();
        this.homeButtonClicked = false;
        setRandomNo();
        this.color_rl = (LinearLayout) findViewById(R.id.color_rl);
        this.myImage1 = (ImageView) findViewById(R.id.color1);
        this.myImage2 = (ImageView) findViewById(R.id.color2);
        this.myImage3 = (ImageView) findViewById(R.id.color3);
        this.myImage4 = (ImageView) findViewById(R.id.Octopus1);
        this.myImage5 = (ImageView) findViewById(R.id.Octopus2);
        this.myImage6 = (ImageView) findViewById(R.id.Octopus3);
        this.myImage1.setOnTouchListener(new MyClickListener());
        this.myImage2.setOnTouchListener(new MyClickListener());
        this.myImage3.setOnTouchListener(new MyClickListener());
        this.myImage4.setOnDragListener(new MyDragListener());
        this.myImage5.setOnDragListener(new MyDragListener());
        this.myImage6.setOnDragListener(new MyDragListener());
        ImageView imageView = (ImageView) findViewById(R.id.btnExit);
        this.btnExit = imageView;
        imageView.setOnClickListener(this);
        SET = SET1;
        setRandomAnimalImages();
        setRandomAnimalBottomImages();
        setInvisibleOctopus();
        setInvisibleColors();
        startOctopusInitialAnimation(this.myImage4, this.myImage5, this.myImage6);
        setupAD();
    }

    private void setupAD() {
        
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.adContainer);
        if (SharedPreference.getBuyChoise(this) == 0) {
            
        } else {
            frameLayout.setVisibility(8);
        }
    }

    private void setInvisibleOctopus() {
        this.myImage4.setVisibility(4);
        this.myImage5.setVisibility(4);
        this.myImage6.setVisibility(4);
    }

    private void setInvisibleColors() {
        this.myImage1.setVisibility(4);
        this.myImage2.setVisibility(4);
        this.myImage3.setVisibility(4);
    }

    public void createcolorSet() {
        this.color1 = new ImageClassOctopus(R.drawable.ob1, R.drawable.ob2, R.drawable.ob3, R.drawable.ob4, R.drawable.ob5, R.drawable.ob6, R.drawable.ob7, R.raw.color_blue);
        this.color2 = new ImageClassOctopus(R.drawable.obr1, R.drawable.obr2, R.drawable.obr3, R.drawable.obr4, R.drawable.obr5, R.drawable.obr6, R.drawable.obr7, R.raw.color_brown);
        this.color3 = new ImageClassOctopus(R.drawable.og1, R.drawable.og2, R.drawable.og3, R.drawable.og4, R.drawable.og5, R.drawable.og6, R.drawable.og7, R.raw.color_green);
        this.color4 = new ImageClassOctopus(R.drawable.oo1, R.drawable.oo2, R.drawable.oo3, R.drawable.oo4, R.drawable.oo5, R.drawable.oo6, R.drawable.oo7, R.raw.color_orange);
        this.color5 = new ImageClassOctopus(R.drawable.op1, R.drawable.op2, R.drawable.op3, R.drawable.op4, R.drawable.op5, R.drawable.op6, R.drawable.op7, R.raw.color_purple);
        this.color6 = new ImageClassOctopus(R.drawable.opi1, R.drawable.opi2, R.drawable.opi3, R.drawable.opi4, R.drawable.opi5, R.drawable.opi6, R.drawable.opi7, R.raw.color_pink);
        this.color7 = new ImageClassOctopus(R.drawable.or1, R.drawable.or2, R.drawable.or3, R.drawable.or4, R.drawable.or5, R.drawable.or6, R.drawable.or7, R.raw.color_red);
        this.color8 = new ImageClassOctopus(R.drawable.oy1, R.drawable.oy2, R.drawable.oy3, R.drawable.oy4, R.drawable.oy5, R.drawable.oy6, R.drawable.oy7, R.raw.color_yellow);
    }

    /* access modifiers changed from: private */
    public void finishActivity() {
        this.homeButtonClicked = true;

        this.mediaPlayer.StopMp();
        this.mediaPlayer.playSound(R.raw.click);
        finish();
    }

    public void removeListItemABC() {
        ArrayList<ImageClassOctopus> arrayList = this.ImageClassListColor;
        arrayList.removeAll(arrayList);
    }

    public void addColorSet() {
        removeListItemABC();
        this.ImageClassListColor.add(this.color1);
        this.ImageClassListColor.add(this.color2);
        this.ImageClassListColor.add(this.color3);
        this.ImageClassListColor.add(this.color4);
        this.ImageClassListColor.add(this.color5);
        this.ImageClassListColor.add(this.color6);
        this.ImageClassListColor.add(this.color7);
        this.ImageClassListColor.add(this.color8);
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        RemoveBackButton.hideBackButtonBar(this);
    }

    public void onClick(View view2) {
        view2.setFocusableInTouchMode(true);
        view2.requestFocus();
        view2.setFocusableInTouchMode(false);
        int id = view2.getId();
        if (id != R.id.btnExit) {
            switch (id) {
                case R.id.Octopus1 /*2131230738*/:
                    setClickedOctopusId(this.myImage4);
                    this.mediaPlayer.playFishRandomSound();
                    this.myImage4.startAnimation(this.anim);
                    return;
                case R.id.Octopus2 /*2131230739*/:
                    setClickedOctopusId(this.myImage5);
                    this.mediaPlayer.playFishRandomSound();
                    this.myImage5.startAnimation(this.anim);
                    return;
                case R.id.Octopus3 /*2131230740*/:
                    setClickedOctopusId(this.myImage6);
                    this.mediaPlayer.playFishRandomSound();
                    this.myImage6.startAnimation(this.anim);
                    return;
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
                ColorOctopusDragMatch.this.finishActivity();
            }
        });
        imageView.startAnimation(loadAnimation);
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

    public ImageView getClickedOctopusId() {
        return this.clickedOctopusId;
    }

    public void setClickedOctopusId(ImageView imageView) {
        this.clickedOctopusId = imageView;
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
                ClipData.Item item = new ClipData.Item(view.getTag().toString());
                view.startDrag(new ClipData(view.getTag().toString(), new String[]{"text/plain"}, item), new View.DragShadowBuilder(view), view, 0);
                view.clearAnimation();
                view.setVisibility(4);
                ColorOctopusDragMatch.this.playObjectSound(((Integer) view.getTag()).intValue());
            }
            return true;
        }
    }

    class MyDragListener implements View.OnDragListener {
        MyDragListener() {
        }

        public boolean onDrag(View view, DragEvent dragEvent) {
            View unused = ColorOctopusDragMatch.this.view = (View) dragEvent.getLocalState();
            int action = dragEvent.getAction();
            if (action != 3) {
                if (action == 4 && ColorOctopusDragMatch.this.dropEventNotHandled(dragEvent)) {
                    ColorOctopusDragMatch.this.visibleAllView();
                }
            } else if (ColorOctopusDragMatch.this.view != null) {
                if (view != ColorOctopusDragMatch.this.findViewById(R.id.Octopus1) && view != ColorOctopusDragMatch.this.findViewById(R.id.Octopus2) && view != ColorOctopusDragMatch.this.findViewById(R.id.Octopus3)) {
                    ColorOctopusDragMatch.this.view.setVisibility(0);
                } else if (ColorOctopusDragMatch.this.view.getTag().equals(view.getTag())) {
                    ColorOctopusDragMatch.this.mediaPlayer.playSound(R.raw.fishmatch);
                    new Handler().post(new Runnable() {
                        public void run() {
                            ColorOctopusDragMatch.removeFromParent(ColorOctopusDragMatch.this.view);
                        }
                    });
                    if (view == ColorOctopusDragMatch.this.findViewById(R.id.Octopus1)) {
                        if (ColorOctopusDragMatch.SET == ColorOctopusDragMatch.SET2) {
                            ColorOctopusDragMatch.this.myImage4.setImageResource(((ImageClassOctopus) ColorOctopusDragMatch.this.ImageClassListColor.get(((Integer) view.getTag()).intValue())).getOctopus3());
                        } else if (ColorOctopusDragMatch.SET == ColorOctopusDragMatch.SET3) {
                            ColorOctopusDragMatch.this.myImage4.setImageResource(((ImageClassOctopus) ColorOctopusDragMatch.this.ImageClassListColor.get(((Integer) view.getTag()).intValue())).getOctopus5());
                        } else if (ColorOctopusDragMatch.SET == ColorOctopusDragMatch.SET4) {
                            ColorOctopusDragMatch.this.myImage4.setImageResource(((ImageClassOctopus) ColorOctopusDragMatch.this.ImageClassListColor.get(((Integer) view.getTag()).intValue())).getOctopus7());
                        }
                        ColorOctopusDragMatch colorOctopusDragMatch = ColorOctopusDragMatch.this;
                        colorOctopusDragMatch.startOneShotParticle(colorOctopusDragMatch.myImage4);
                        if (ColorOctopusDragMatch.SET == ColorOctopusDragMatch.SET4) {
                            new Handler().postDelayed(new Runnable() {
                                public void run() {
                                    ColorOctopusDragMatch.this.setOctopusMatchAnimation(ColorOctopusDragMatch.this.myImage4);
                                }
                            }, 500);
                        }
                    } else if (view == ColorOctopusDragMatch.this.findViewById(R.id.Octopus2)) {
                        if (ColorOctopusDragMatch.SET == ColorOctopusDragMatch.SET2) {
                            ColorOctopusDragMatch.this.myImage5.setImageResource(((ImageClassOctopus) ColorOctopusDragMatch.this.ImageClassListColor.get(((Integer) view.getTag()).intValue())).getOctopus3());
                        } else if (ColorOctopusDragMatch.SET == ColorOctopusDragMatch.SET3) {
                            ColorOctopusDragMatch.this.myImage5.setImageResource(((ImageClassOctopus) ColorOctopusDragMatch.this.ImageClassListColor.get(((Integer) view.getTag()).intValue())).getOctopus5());
                        } else if (ColorOctopusDragMatch.SET == ColorOctopusDragMatch.SET4) {
                            ColorOctopusDragMatch.this.myImage5.setImageResource(((ImageClassOctopus) ColorOctopusDragMatch.this.ImageClassListColor.get(((Integer) view.getTag()).intValue())).getOctopus7());
                        }
                        ColorOctopusDragMatch colorOctopusDragMatch2 = ColorOctopusDragMatch.this;
                        colorOctopusDragMatch2.startOneShotParticle(colorOctopusDragMatch2.myImage5);
                        if (ColorOctopusDragMatch.SET == ColorOctopusDragMatch.SET4) {
                            new Handler().postDelayed(new Runnable() {
                                public void run() {
                                    ColorOctopusDragMatch.this.setOctopusMatchAnimation(ColorOctopusDragMatch.this.myImage5);
                                }
                            }, 500);
                        }
                    } else if (view == ColorOctopusDragMatch.this.findViewById(R.id.Octopus3)) {
                        if (ColorOctopusDragMatch.SET == ColorOctopusDragMatch.SET2) {
                            ColorOctopusDragMatch.this.myImage6.setImageResource(((ImageClassOctopus) ColorOctopusDragMatch.this.ImageClassListColor.get(((Integer) view.getTag()).intValue())).getOctopus3());
                        } else if (ColorOctopusDragMatch.SET == ColorOctopusDragMatch.SET3) {
                            ColorOctopusDragMatch.this.myImage6.setImageResource(((ImageClassOctopus) ColorOctopusDragMatch.this.ImageClassListColor.get(((Integer) view.getTag()).intValue())).getOctopus5());
                        } else if (ColorOctopusDragMatch.SET == ColorOctopusDragMatch.SET4) {
                            ColorOctopusDragMatch.this.myImage6.setImageResource(((ImageClassOctopus) ColorOctopusDragMatch.this.ImageClassListColor.get(((Integer) view.getTag()).intValue())).getOctopus7());
                        }
                        ColorOctopusDragMatch colorOctopusDragMatch3 = ColorOctopusDragMatch.this;
                        colorOctopusDragMatch3.startOneShotParticle(colorOctopusDragMatch3.myImage6);
                        if (ColorOctopusDragMatch.SET == ColorOctopusDragMatch.SET4) {
                            new Handler().postDelayed(new Runnable() {
                                public void run() {
                                    ColorOctopusDragMatch.this.setOctopusMatchAnimation(ColorOctopusDragMatch.this.myImage6);
                                }
                            }, 500);
                        }
                    }
                    ColorOctopusDragMatch.this.mediaPlayer.playSound(R.raw.drag_right);
                    if (ColorOctopusDragMatch.this.i == ColorOctopusDragMatch.this.item_count - 1 || ColorOctopusDragMatch.this.i == (ColorOctopusDragMatch.this.item_count * 2) - 1) {
                        new Handler().post(new Runnable() {
                            public void run() {
                                ColorOctopusDragMatch.this.setnewObjects();
                            }
                        });
                    }
                    if (ColorOctopusDragMatch.this.i == ColorOctopusDragMatch.this.item_count_complete) {
                        ColorOctopusDragMatch.this.startOneEmitterParticle();
                        new Handler().postDelayed(new Runnable() {
                            public void run() {
                                ColorOctopusDragMatch.this.restartActivity();
                            }
                        }, 2000);
                    }
                    ColorOctopusDragMatch.access$1208(ColorOctopusDragMatch.this);
                } else {
                    ColorOctopusDragMatch.this.view.setVisibility(0);
                    ColorOctopusDragMatch.this.mediaPlayer.playSound(R.raw.drag_wrong);
                }
            }
            return true;
        }
    }

    /* access modifiers changed from: private */
    public static void removeFromParent(View view2) {
        ViewParent parent;
        if (view2 != null && (parent = view2.getParent()) != null) {
            ((ViewGroup) parent).removeView(view2);
        }
    }

    /* access modifiers changed from: private */
    public boolean dropEventNotHandled(DragEvent dragEvent) {
        return !dragEvent.getResult();
    }

    /* access modifiers changed from: private */
    public void visibleAllView() {
        this.myImage1.setVisibility(0);
        this.myImage2.setVisibility(0);
        this.myImage3.setVisibility(0);
    }

    /* access modifiers changed from: private */
    public void setnewObjects() {
        this.color_rl.removeAllViews();
        this.color_rl.addView(this.myImage1);
        this.color_rl.addView(this.myImage2);
        this.color_rl.addView(this.myImage3);
        setRandomAnimalImages();
        visibleAllView();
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

    /* access modifiers changed from: private */
    public void startOneShotParticle(ImageView imageView) {
        new ParticleSystem((Activity) this, 100, (int) R.drawable.spark, 600).setSpeedRange(0.25f, 0.45f).oneShot(imageView, 20);
    }

    private void setRandomNo() {
        ArrayList<Integer> randomNonRepeatingIntegers = getRandomNonRepeatingIntegers(this.ImageClassListColor.size(), 0, this.ImageClassListColor.size() - 1);
        this.randomCorrect1 = randomNonRepeatingIntegers.get(0);
        this.randomCorrect2 = randomNonRepeatingIntegers.get(1);
        this.randomCorrect3 = randomNonRepeatingIntegers.get(2);
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.randomCorrect1);
        arrayList.add(this.randomCorrect2);
        arrayList.add(this.randomCorrect3);
        Collections.shuffle(arrayList);
        this.num = new int[arrayList.size()];
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            this.num[i2] = ((Integer) arrayList.get(i2)).intValue();
        }
        Collections.shuffle(arrayList);
        this.numBottom = new int[arrayList.size()];
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            this.numBottom[i3] = ((Integer) arrayList.get(i3)).intValue();
        }
    }

    private void setRandomAnimalImages() {
        int i2 = SET;
        if (i2 == 1) {
            System.out.println("SET1");
            this.myImage1.setTag(Integer.valueOf(this.num[0]));
            this.myImage2.setTag(Integer.valueOf(this.num[1]));
            this.myImage3.setTag(Integer.valueOf(this.num[2]));
            this.myImage1.setImageResource(this.ImageClassListColor.get(this.num[0]).getOctopus2());
            this.myImage2.setImageResource(this.ImageClassListColor.get(this.num[1]).getOctopus2());
            this.myImage3.setImageResource(this.ImageClassListColor.get(this.num[2]).getOctopus2());
            SET = SET2;
        } else if (i2 == 2) {
            System.out.println("SET2");
            this.myImage1.setImageResource(this.ImageClassListColor.get(this.num[0]).getOctopus4());
            this.myImage2.setImageResource(this.ImageClassListColor.get(this.num[1]).getOctopus4());
            this.myImage3.setImageResource(this.ImageClassListColor.get(this.num[2]).getOctopus4());
            SET = SET3;
        } else if (i2 == 3) {
            System.out.println("SET3");
            this.myImage1.setImageResource(this.ImageClassListColor.get(this.num[0]).getOctopus6());
            this.myImage2.setImageResource(this.ImageClassListColor.get(this.num[1]).getOctopus6());
            this.myImage3.setImageResource(this.ImageClassListColor.get(this.num[2]).getOctopus6());
            SET = SET4;
        }
    }

    private void setRandomAnimalBottomImages() {
        this.myImage4.setTag(Integer.valueOf(this.numBottom[0]));
        this.myImage5.setTag(Integer.valueOf(this.numBottom[1]));
        this.myImage6.setTag(Integer.valueOf(this.numBottom[2]));
        this.myImage4.setImageResource(this.ImageClassListColor.get(this.numBottom[0]).getOctopus1());
        this.myImage5.setImageResource(this.ImageClassListColor.get(this.numBottom[1]).getOctopus1());
        this.myImage6.setImageResource(this.ImageClassListColor.get(this.numBottom[2]).getOctopus1());
    }

    public void playObjectSound(int i2) {
        this.mediaPlayer.StopMp();
        getResources().getString(R.string.choose);
        this.mediaPlayer.StopMp();
        this.mediaPlayer.playSound(this.ImageClassListColor.get(i2).getOctopusColorSound());
    }

    public void playClickSound() {
        this.mediaPlayer.StopMp();
        this.mediaPlayer.playSound(R.raw.click);
    }

    /* access modifiers changed from: private */
    public void setOctopusMatchAnimation(final ImageView imageView) {
        imageView.setClickable(false);
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, -1500.0f, 0.0f, 0.0f);
        this.translate2 = translateAnimation;
        translateAnimation.setDuration(2000);
        this.translate2.setAnimationListener(new Animation.AnimationListener() {
            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
            }

            public void onAnimationEnd(Animation animation) {
                imageView.setClickable(false);
                imageView.setVisibility(4);
            }
        });
        imageView.startAnimation(this.translate2);
    }

    private void startOctopusInitialAnimation(final ImageView imageView, final ImageView imageView2, final ImageView imageView3) {
        imageView.setVisibility(4);
        imageView2.setVisibility(4);
        imageView3.setVisibility(4);
        Animation loadAnimation = AnimationUtils.loadAnimation(this, R.anim.pop_out);
        final Animation loadAnimation2 = AnimationUtils.loadAnimation(this, R.anim.pop_out);
        final Animation loadAnimation3 = AnimationUtils.loadAnimation(this, R.anim.pop_out);
        imageView.startAnimation(loadAnimation);
        loadAnimation.setAnimationListener(new Animation.AnimationListener() {
            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
                ColorOctopusDragMatch.this.mediaPlayer.playSound(R.raw.appear);
                imageView.setVisibility(0);
            }

            public void onAnimationEnd(Animation animation) {
                imageView2.startAnimation(loadAnimation2);
            }
        });
        loadAnimation2.setAnimationListener(new Animation.AnimationListener() {
            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
                ColorOctopusDragMatch.this.mediaPlayer.playSound(R.raw.appear);
                imageView2.setVisibility(0);
            }

            public void onAnimationEnd(Animation animation) {
                imageView3.startAnimation(loadAnimation3);
            }
        });
        loadAnimation3.setAnimationListener(new Animation.AnimationListener() {
            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
                ColorOctopusDragMatch.this.mediaPlayer.playSound(R.raw.appear);
                imageView3.setVisibility(0);
            }

            public void onAnimationEnd(Animation animation) {
                ColorOctopusDragMatch.this.addListnerandAnimation();
                ColorOctopusDragMatch colorOctopusDragMatch = ColorOctopusDragMatch.this;
                colorOctopusDragMatch.startShapeAnimation(colorOctopusDragMatch.myImage1, ColorOctopusDragMatch.this.myImage2, ColorOctopusDragMatch.this.myImage3);
            }
        });
    }

    /* access modifiers changed from: private */
    public void addListnerandAnimation() {
        this.myImage4.setOnClickListener(this);
        this.myImage5.setOnClickListener(this);
        this.myImage6.setOnClickListener(this);
        startAnimation(this.myImage4);
        startAnimation(this.myImage5);
        startAnimation(this.myImage6);
    }

    /* access modifiers changed from: private */
    public void startShapeAnimation(final ImageView imageView, final ImageView imageView2, final ImageView imageView3) {
        imageView.setVisibility(4);
        imageView2.setVisibility(4);
        imageView3.setVisibility(4);
        Animation loadAnimation = AnimationUtils.loadAnimation(this, R.anim.pop_out);
        final Animation loadAnimation2 = AnimationUtils.loadAnimation(this, R.anim.pop_out);
        final Animation loadAnimation3 = AnimationUtils.loadAnimation(this, R.anim.pop_out);
        imageView.startAnimation(loadAnimation);
        loadAnimation.setAnimationListener(new Animation.AnimationListener() {
            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
                ColorOctopusDragMatch.this.mediaPlayer.playSound(R.raw.appear);
                imageView.setVisibility(0);
            }

            public void onAnimationEnd(Animation animation) {
                imageView2.startAnimation(loadAnimation2);
            }
        });
        loadAnimation2.setAnimationListener(new Animation.AnimationListener() {
            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
                ColorOctopusDragMatch.this.mediaPlayer.playSound(R.raw.appear);
                imageView2.setVisibility(0);
            }

            public void onAnimationEnd(Animation animation) {
                imageView3.startAnimation(loadAnimation3);
            }
        });
        loadAnimation3.setAnimationListener(new Animation.AnimationListener() {
            public void onAnimationEnd(Animation animation) {
            }

            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
                ColorOctopusDragMatch.this.mediaPlayer.playSound(R.raw.appear);
                imageView3.setVisibility(0);
            }
        });
    }

    /* access modifiers changed from: private */
    public void startAnimation(ImageView imageView) {
        Animation loadAnimation = AnimationUtils.loadAnimation(this, R.anim.rotate);
        this.animation21 = loadAnimation;
        imageView.startAnimation(loadAnimation);
        this.animation21.setAnimationListener(new Animation.AnimationListener() {
            public void onAnimationEnd(Animation animation) {
            }

            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
            }
        });
    }

    public void onBackPressed() {
        finishActivity();
    }

    /* access modifiers changed from: private */
    public void restartActivity() {
        if (!this.homeButtonClicked) {
            this.mediaPlayer.StopMp();
            finish();
            startActivity(getIntent());
        }
    }
}
