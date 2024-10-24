package com.kids.colorandshapesBenTen.games;

import android.app.Activity;
import android.content.ClipData;
import android.content.Intent;
import android.os.Bundle;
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
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import androidx.work.WorkRequest;

import com.kids.colorandshapesBenTen.MainActivity;
import com.kids.colorandshapesBenTen.R;

import com.kids.colorandshapesBenTen.lockActivity;
import com.kids.colorandshapesBenTen.media.MyMediaPlayer;
import com.kids.colorandshapesBenTen.pojo.ImageClassColor;
import com.kids.colorandshapesBenTen.tools.RemoveBackButton;
import com.kids.colorandshapesBenTen.util.SharedPreference;
import com.plattysoft.leonids.ParticleSystem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class ColorFishDragMatch extends Activity implements View.OnClickListener {
    /* access modifiers changed from: private */
    public ArrayList<ImageClassColor> ImageClassListColor;
    private Animation anim;
    private Animation animation;
    private Animation animation21;
    private Animation animation22;
    private Animation animation23;
    private ImageView btnExit;
    private ImageView btnHome;
    private ImageView clickedFishId;
    ImageClassColor color1;
    ImageClassColor color2;
    ImageClassColor color3;
    ImageClassColor color4;
    ImageClassColor color5;
    ImageClassColor color6;
    ImageClassColor color7;
    ImageClassColor color8;
    ImageClassColor color9;
    private boolean dragEnded = false;
    private ImageView dust;
    private boolean homeButtonClicked = false;
    /* access modifiers changed from: private */
    public int i = 0;
    private Intent intent;
    /* access modifiers changed from: private */
    public int item_count = 3;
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

    static /* synthetic */ int access$1208(ColorFishDragMatch colorFishDragMatch) {
        int i2 = colorFishDragMatch.i;
        colorFishDragMatch.i = i2 + 1;
        return i2;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.fish_color_game);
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
                ColorFishDragMatch colorFishDragMatch = ColorFishDragMatch.this;
                colorFishDragMatch.startAnimation(colorFishDragMatch.getClickedFishId());
            }
        });
        createcolorSet();
        addColorSet();
        this.homeButtonClicked = false;
        setRandomNo();
        this.myImage1 = (ImageView) findViewById(R.id.color1);
        this.myImage2 = (ImageView) findViewById(R.id.color2);
        this.myImage3 = (ImageView) findViewById(R.id.color3);
        this.myImage4 = (ImageView) findViewById(R.id.fish1);
        this.myImage5 = (ImageView) findViewById(R.id.fish2);
        this.myImage6 = (ImageView) findViewById(R.id.fish3);
        ImageView imageView = (ImageView) findViewById(R.id.btnExit);
        this.btnExit = imageView;
        imageView.setOnClickListener(this);
        if (SharedPreference.getBuyChoise(this) > 0) {
            MainActivity.isBuy = Boolean.TRUE;
        }
        setRandomAnimalImages();
        setRandomAnimalBottomImages();
        setInvisibleFish();
        setInvisibleColors();
        setFishAnimation1(this.myImage4);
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
    public void enabletouchandDragListner() {
        this.myImage1.setOnTouchListener(new MyClickListener());
        this.myImage2.setOnTouchListener(new MyClickListener());
        this.myImage3.setOnTouchListener(new MyClickListener());
        this.myImage4.setOnClickListener(this);
        this.myImage5.setOnClickListener(this);
        this.myImage6.setOnClickListener(this);
        this.myImage4.setOnDragListener(new MyDragListener());
        this.myImage5.setOnDragListener(new MyDragListener());
        this.myImage6.setOnDragListener(new MyDragListener());
    }

    private void setInvisibleFish() {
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
        this.color1 = new ImageClassColor(R.drawable.fish_red_dot, R.drawable.fish_red_i, R.drawable.fish_red_c, R.raw.color_red, R.raw.redchilli);
        this.color2 = new ImageClassColor(R.drawable.fish_orange_dot, R.drawable.fish_orange_i, R.drawable.fish_orange_c, R.raw.color_orange, R.raw.orange);
        this.color3 = new ImageClassColor(R.drawable.fish_yellow_dot, R.drawable.fish_yellow_i, R.drawable.fish_yellow_c, R.raw.color_yellow, R.raw.banana);
        this.color4 = new ImageClassColor(R.drawable.fish_green_dot, R.drawable.fish_green_i, R.drawable.fish_green_c, R.raw.color_green, R.raw.greenapple);
        this.color5 = new ImageClassColor(R.drawable.fish_blue_dot, R.drawable.fish_blue_i, R.drawable.fish_blue_c, R.raw.color_blue, R.raw.sky);
        this.color6 = new ImageClassColor(R.drawable.fish_purple_dot, R.drawable.fish_purple_i, R.drawable.fish_purple_c, R.raw.color_purple, R.raw.blackboard);
        this.color7 = new ImageClassColor(R.drawable.fish_pink_dot, R.drawable.fish_pink_i, R.drawable.fish_pink_c, R.raw.color_pink, R.raw.comb);
        this.color8 = new ImageClassColor(R.drawable.fish_brown_dot, R.drawable.fish_brown_i, R.drawable.fish_brown_c, R.raw.color_brown, R.raw.hat);
        this.color9 = new ImageClassColor(R.drawable.fish_gray_dot, R.drawable.fish_gray_i, R.drawable.fish_gray_c, R.raw.color_black, R.raw.blackboard);
    }

    public void removeListItemABC() {
        ArrayList<ImageClassColor> arrayList = this.ImageClassListColor;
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
        this.ImageClassListColor.add(this.color9);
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

    public void onClick(View view2) {
        view2.setFocusableInTouchMode(true);
        view2.requestFocus();
        view2.setFocusableInTouchMode(false);
        int id = view2.getId();
        if (id != R.id.btnExit) {
            switch (id) {
                case R.id.fish1 /*2131230961*/:
                    setClickedFishId(this.myImage4);
                    this.mediaPlayer.playFishRandomSound();
                    this.myImage4.startAnimation(this.anim);
                    return;
                case R.id.fish2 /*2131230962*/:
                    setClickedFishId(this.myImage5);
                    this.mediaPlayer.playFishRandomSound();
                    this.myImage5.startAnimation(this.anim);
                    return;
                case R.id.fish3 /*2131230963*/:
                    setClickedFishId(this.myImage6);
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
                ColorFishDragMatch.this.finishActivity();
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

    public ImageView getClickedFishId() {
        return this.clickedFishId;
    }

    public void setClickedFishId(ImageView imageView) {
        this.clickedFishId = imageView;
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
                ColorFishDragMatch.this.playObjectSound(((Integer) view.getTag()).intValue());
            }
            return true;
        }
    }

    class MyDragListener implements View.OnDragListener {
        MyDragListener() {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:3:0x0014, code lost:
            if (r0 != 4) goto L_0x01b4;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean onDrag(View r8, DragEvent r9) {
            /*
                r7 = this;
                com.kids.colorandshapesBenTen.games.ColorFishDragMatch r0 = com.kids.colorandshapesBenTen.games.ColorFishDragMatch.this
                java.lang.Object r1 = r9.getLocalState()
                android.view.View r1 = (android.view.View) r1
                android.view.View unused = r0.view = r1
                int r0 = r9.getAction()
                r1 = 3
                r2 = 1
                if (r0 == r1) goto L_0x0018
                r8 = 4
                if (r0 == r8) goto L_0x01a7
                goto L_0x01b4
            L_0x0018:
                com.kids.colorandshapesBenTen.games.ColorFishDragMatch r0 = com.kids.colorandshapesBenTen.games.ColorFishDragMatch.this
                android.view.View r0 = r0.view
                if (r0 == 0) goto L_0x01a7
                com.kids.colorandshapesBenTen.games.ColorFishDragMatch r9 = com.kids.colorandshapesBenTen.games.ColorFishDragMatch.this
                r0 = 2131230961(0x7f0800f1, float:1.807799E38)
                android.view.View r9 = r9.findViewById(r0)
                r1 = 2131230963(0x7f0800f3, float:1.8077994E38)
                r3 = 0
                r4 = 2131230962(0x7f0800f2, float:1.8077992E38)
                if (r8 == r9) goto L_0x0057
                com.kids.colorandshapesBenTen.games.ColorFishDragMatch r9 = com.kids.colorandshapesBenTen.games.ColorFishDragMatch.this
                android.view.View r9 = r9.findViewById(r4)
                if (r8 == r9) goto L_0x0057
                com.kids.colorandshapesBenTen.games.ColorFishDragMatch r9 = com.kids.colorandshapesBenTen.games.ColorFishDragMatch.this
                android.view.View r9 = r9.findViewById(r1)
                if (r8 != r9) goto L_0x0043
                goto L_0x0057
            L_0x0043:
                com.kids.colorandshapesBenTen.games.ColorFishDragMatch r8 = com.kids.colorandshapesBenTen.games.ColorFishDragMatch.this
                android.view.View r8 = r8.view
                r8.setVisibility(r3)
                com.kids.colorandshapesBenTen.games.ColorFishDragMatch r8 = com.kids.colorandshapesBenTen.games.ColorFishDragMatch.this
                android.view.View r8 = r8.view
                r8.invalidate()
                goto L_0x01b4
            L_0x0057:
                com.kids.colorandshapesBenTen.games.ColorFishDragMatch r9 = com.kids.colorandshapesBenTen.games.ColorFishDragMatch.this
                android.view.View r9 = r9.view
                java.lang.Object r9 = r9.getTag()
                java.lang.Object r5 = r8.getTag()
                boolean r9 = r9.equals(r5)
                if (r9 == 0) goto L_0x0188
                com.kids.colorandshapesBenTen.games.ColorFishDragMatch r9 = com.kids.colorandshapesBenTen.games.ColorFishDragMatch.this
                com.kids.colorandshapesBenTen.media.MyMediaPlayer r9 = r9.mediaPlayer
                r3 = 2131624028(0x7f0e005c, float:1.8875224E38)
                r9.playSound(r3)
                android.os.Handler r9 = new android.os.Handler
                r9.<init>()
                com.kids.colorandshapesBenTen.games.ColorFishDragMatch$MyDragListener$1 r3 = new com.kids.colorandshapesBenTen.games.ColorFishDragMatch$MyDragListener$1
                r3.<init>()
                r9.post(r3)
                com.kids.colorandshapesBenTen.games.ColorFishDragMatch r9 = com.kids.colorandshapesBenTen.games.ColorFishDragMatch.this
                android.view.View r9 = r9.findViewById(r0)
                r5 = 500(0x1f4, double:2.47E-321)
                if (r8 != r9) goto L_0x00c9
                com.kids.colorandshapesBenTen.games.ColorFishDragMatch r9 = com.kids.colorandshapesBenTen.games.ColorFishDragMatch.this
                android.widget.ImageView r9 = r9.myImage4
                com.kids.colorandshapesBenTen.games.ColorFishDragMatch r0 = com.kids.colorandshapesBenTen.games.ColorFishDragMatch.this
                java.util.ArrayList r0 = r0.ImageClassListColor
                java.lang.Object r8 = r8.getTag()
                java.lang.Integer r8 = (java.lang.Integer) r8
                int r8 = r8.intValue()
                java.lang.Object r8 = r0.get(r8)
                com.kids.colorandshapesBenTen.pojo.ImageClassColor r8 = (com.kids.colorandshapesBenTen.pojo.ImageClassColor) r8
                int r8 = r8.getImageColorObjectCompleteId()
                r9.setImageResource(r8)
                com.kids.colorandshapesBenTen.games.ColorFishDragMatch r8 = com.kids.colorandshapesBenTen.games.ColorFishDragMatch.this
                android.widget.ImageView r9 = r8.myImage4
                r8.startOneShotParticle(r9)
                android.os.Handler r8 = new android.os.Handler
                r8.<init>()
                com.kids.colorandshapesBenTen.games.ColorFishDragMatch$MyDragListener$2 r9 = new com.kids.colorandshapesBenTen.games.ColorFishDragMatch$MyDragListener$2
                r9.<init>()
                r8.postDelayed(r9, r5)
                goto L_0x0153
            L_0x00c9:
                com.kids.colorandshapesBenTen.games.ColorFishDragMatch r9 = com.kids.colorandshapesBenTen.games.ColorFishDragMatch.this
                android.view.View r9 = r9.findViewById(r4)
                if (r8 != r9) goto L_0x0112
                java.io.PrintStream r9 = java.lang.System.err
                java.lang.String r0 = "fish 5"
                r9.println(r0)
                com.kids.colorandshapesBenTen.games.ColorFishDragMatch r9 = com.kids.colorandshapesBenTen.games.ColorFishDragMatch.this
                android.widget.ImageView r9 = r9.myImage5
                com.kids.colorandshapesBenTen.games.ColorFishDragMatch r0 = com.kids.colorandshapesBenTen.games.ColorFishDragMatch.this
                java.util.ArrayList r0 = r0.ImageClassListColor
                java.lang.Object r8 = r8.getTag()
                java.lang.Integer r8 = (java.lang.Integer) r8
                int r8 = r8.intValue()
                java.lang.Object r8 = r0.get(r8)
                com.kids.colorandshapesBenTen.pojo.ImageClassColor r8 = (com.kids.colorandshapesBenTen.pojo.ImageClassColor) r8
                int r8 = r8.getImageColorObjectCompleteId()
                r9.setImageResource(r8)
                com.kids.colorandshapesBenTen.games.ColorFishDragMatch r8 = com.kids.colorandshapesBenTen.games.ColorFishDragMatch.this
                android.widget.ImageView r9 = r8.myImage5
                r8.startOneShotParticle(r9)
                android.os.Handler r8 = new android.os.Handler
                r8.<init>()
                com.kids.colorandshapesBenTen.games.ColorFishDragMatch$MyDragListener$3 r9 = new com.kids.colorandshapesBenTen.games.ColorFishDragMatch$MyDragListener$3
                r9.<init>()
                r8.postDelayed(r9, r5)
                goto L_0x0153
            L_0x0112:
                com.kids.colorandshapesBenTen.games.ColorFishDragMatch r9 = com.kids.colorandshapesBenTen.games.ColorFishDragMatch.this
                android.view.View r9 = r9.findViewById(r1)
                if (r8 != r9) goto L_0x0153
                com.kids.colorandshapesBenTen.games.ColorFishDragMatch r9 = com.kids.colorandshapesBenTen.games.ColorFishDragMatch.this
                android.widget.ImageView r9 = r9.myImage6
                com.kids.colorandshapesBenTen.games.ColorFishDragMatch r0 = com.kids.colorandshapesBenTen.games.ColorFishDragMatch.this
                java.util.ArrayList r0 = r0.ImageClassListColor
                java.lang.Object r8 = r8.getTag()
                java.lang.Integer r8 = (java.lang.Integer) r8
                int r8 = r8.intValue()
                java.lang.Object r8 = r0.get(r8)
                com.kids.colorandshapesBenTen.pojo.ImageClassColor r8 = (com.kids.colorandshapesBenTen.pojo.ImageClassColor) r8
                int r8 = r8.getImageColorObjectCompleteId()
                r9.setImageResource(r8)
                com.kids.colorandshapesBenTen.games.ColorFishDragMatch r8 = com.kids.colorandshapesBenTen.games.ColorFishDragMatch.this
                android.widget.ImageView r9 = r8.myImage6
                r8.startOneShotParticle(r9)
                android.os.Handler r8 = new android.os.Handler
                r8.<init>()
                com.kids.colorandshapesBenTen.games.ColorFishDragMatch$MyDragListener$4 r9 = new com.kids.colorandshapesBenTen.games.ColorFishDragMatch$MyDragListener$4
                r9.<init>()
                r8.postDelayed(r9, r5)
            L_0x0153:
                com.kids.colorandshapesBenTen.games.ColorFishDragMatch r8 = com.kids.colorandshapesBenTen.games.ColorFishDragMatch.this
                com.kids.colorandshapesBenTen.media.MyMediaPlayer r8 = r8.mediaPlayer
                r9 = 2131624012(0x7f0e004c, float:1.8875192E38)
                r8.playSound(r9)
                com.kids.colorandshapesBenTen.games.ColorFishDragMatch r8 = com.kids.colorandshapesBenTen.games.ColorFishDragMatch.this
                int r8 = r8.i
                com.kids.colorandshapesBenTen.games.ColorFishDragMatch r9 = com.kids.colorandshapesBenTen.games.ColorFishDragMatch.this
                int r9 = r9.item_count
                int r9 = r9 - r2
                if (r8 != r9) goto L_0x0182
                com.kids.colorandshapesBenTen.games.ColorFishDragMatch r8 = com.kids.colorandshapesBenTen.games.ColorFishDragMatch.this
                r8.startOneEmitterParticle()
                android.os.Handler r8 = new android.os.Handler
                r8.<init>()
                com.kids.colorandshapesBenTen.games.ColorFishDragMatch$MyDragListener$5 r9 = new com.kids.colorandshapesBenTen.games.ColorFishDragMatch$MyDragListener$5
                r9.<init>()
                r0 = 2000(0x7d0, double:9.88E-321)
                r8.postDelayed(r9, r0)
            L_0x0182:
                com.kids.colorandshapesBenTen.games.ColorFishDragMatch r8 = com.kids.colorandshapesBenTen.games.ColorFishDragMatch.this
                com.kids.colorandshapesBenTen.games.ColorFishDragMatch.access$1208(r8)
                goto L_0x01b4
            L_0x0188:
                com.kids.colorandshapesBenTen.games.ColorFishDragMatch r8 = com.kids.colorandshapesBenTen.games.ColorFishDragMatch.this
                android.view.View r8 = r8.view
                r8.setVisibility(r3)
                com.kids.colorandshapesBenTen.games.ColorFishDragMatch r8 = com.kids.colorandshapesBenTen.games.ColorFishDragMatch.this
                android.view.View r8 = r8.view
                r8.invalidate()
                com.kids.colorandshapesBenTen.games.ColorFishDragMatch r8 = com.kids.colorandshapesBenTen.games.ColorFishDragMatch.this
                com.kids.colorandshapesBenTen.media.MyMediaPlayer r8 = r8.mediaPlayer
                r9 = 2131624013(0x7f0e004d, float:1.8875194E38)
                r8.playSound(r9)
                goto L_0x01b4
            L_0x01a7:
                com.kids.colorandshapesBenTen.games.ColorFishDragMatch r8 = com.kids.colorandshapesBenTen.games.ColorFishDragMatch.this
                boolean r8 = r8.dropEventNotHandled(r9)
                if (r8 == 0) goto L_0x01b4
                com.kids.colorandshapesBenTen.games.ColorFishDragMatch r8 = com.kids.colorandshapesBenTen.games.ColorFishDragMatch.this
                r8.visibleAllView()
            L_0x01b4:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kids.colorandshapesBenTen.games.ColorFishDragMatch.MyDragListener.onDrag(android.view.View, android.view.DragEvent):boolean");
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

    /* access modifiers changed from: private */
    public void finishActivity() {
        this.homeButtonClicked = true;
//
        this.mediaPlayer.StopMp();
        this.mediaPlayer.playSound(R.raw.click);
        finish();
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
        this.myImage1.setTag(Integer.valueOf(this.num[0]));
        this.myImage2.setTag(Integer.valueOf(this.num[1]));
        this.myImage3.setTag(Integer.valueOf(this.num[2]));
        this.myImage1.setImageResource(this.ImageClassListColor.get(this.num[0]).getImageColorId());
        this.myImage2.setImageResource(this.ImageClassListColor.get(this.num[1]).getImageColorId());
        this.myImage3.setImageResource(this.ImageClassListColor.get(this.num[2]).getImageColorId());
    }

    private void setRandomAnimalBottomImages() {
        this.myImage4.setTag(Integer.valueOf(this.numBottom[0]));
        this.myImage5.setTag(Integer.valueOf(this.numBottom[1]));
        this.myImage6.setTag(Integer.valueOf(this.numBottom[2]));
        this.myImage4.setImageResource(this.ImageClassListColor.get(this.numBottom[0]).getImageColorObjectId());
        this.myImage5.setImageResource(this.ImageClassListColor.get(this.numBottom[1]).getImageColorObjectId());
        this.myImage6.setImageResource(this.ImageClassListColor.get(this.numBottom[2]).getImageColorObjectId());
    }

    public void playObjectSound(int i2) {
        this.mediaPlayer.StopMp();
        getResources().getString(R.string.choose);
        this.mediaPlayer.StopMp();
        this.mediaPlayer.playSound(this.ImageClassListColor.get(i2).getColorSoundId());
    }

    public void playClickSound() {
        this.mediaPlayer.StopMp();
        this.mediaPlayer.playSound(R.raw.click);
    }

    /* access modifiers changed from: private */
    public void setFishMatchAnimation(final ImageView imageView) {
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

    private void setFishAnimation1(final ImageView imageView) {
        TranslateAnimation translateAnimation = new TranslateAnimation(3500.0f, 0.0f, 0.0f, 0.0f);
        translateAnimation.setDuration(1000);
        translateAnimation.setAnimationListener(new Animation.AnimationListener() {
            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
                ColorFishDragMatch.this.mediaPlayer.playSound(R.raw.fishappear);
                imageView.setVisibility(0);
            }

            public void onAnimationEnd(Animation animation) {
                ColorFishDragMatch colorFishDragMatch = ColorFishDragMatch.this;
                colorFishDragMatch.startAnimation(colorFishDragMatch.myImage4);
                ColorFishDragMatch colorFishDragMatch2 = ColorFishDragMatch.this;
                colorFishDragMatch2.setFishAnimation2(colorFishDragMatch2.myImage5);
            }
        });
        imageView.startAnimation(translateAnimation);
    }

    /* access modifiers changed from: private */
    public void setFishAnimation2(final ImageView imageView) {
        TranslateAnimation translateAnimation = new TranslateAnimation(3500.0f, 0.0f, 0.0f, 0.0f);
        translateAnimation.setDuration(1000);
        translateAnimation.setAnimationListener(new Animation.AnimationListener() {
            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
                ColorFishDragMatch.this.mediaPlayer.playSound(R.raw.fishappear);
                imageView.setVisibility(0);
            }

            public void onAnimationEnd(Animation animation) {
                ColorFishDragMatch colorFishDragMatch = ColorFishDragMatch.this;
                colorFishDragMatch.startAnimation(colorFishDragMatch.myImage5);
                ColorFishDragMatch colorFishDragMatch2 = ColorFishDragMatch.this;
                colorFishDragMatch2.setFishAnimation3(colorFishDragMatch2.myImage6);
            }
        });
        imageView.startAnimation(translateAnimation);
    }

    /* access modifiers changed from: private */
    public void setFishAnimation3(final ImageView imageView) {
        TranslateAnimation translateAnimation = new TranslateAnimation(3500.0f, 0.0f, 0.0f, 0.0f);
        translateAnimation.setDuration(1000);
        translateAnimation.setAnimationListener(new Animation.AnimationListener() {
            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
                ColorFishDragMatch.this.mediaPlayer.playSound(R.raw.fishappear);
                imageView.setVisibility(0);
            }

            public void onAnimationEnd(Animation animation) {
                ColorFishDragMatch colorFishDragMatch = ColorFishDragMatch.this;
                colorFishDragMatch.startAnimation(colorFishDragMatch.myImage6);
                ColorFishDragMatch colorFishDragMatch2 = ColorFishDragMatch.this;
                colorFishDragMatch2.startShapeAnimation(colorFishDragMatch2.myImage1, ColorFishDragMatch.this.myImage2, ColorFishDragMatch.this.myImage3);
            }
        });
        imageView.startAnimation(translateAnimation);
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
                ColorFishDragMatch.this.mediaPlayer.playSound(R.raw.appear);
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
                ColorFishDragMatch.this.mediaPlayer.playSound(R.raw.appear);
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
                ColorFishDragMatch.this.mediaPlayer.playSound(R.raw.appear);
                imageView3.setVisibility(0);
            }

            public void onAnimationEnd(Animation animation) {
                ColorFishDragMatch.this.enabletouchandDragListner();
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
            Intent intent2 = getIntent();
            intent2.addFlags(BasicMeasure.EXACTLY);
            intent2.addFlags(335544320);
            startActivity(intent2);
            finish();
            overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_left);
        }
    }
}
