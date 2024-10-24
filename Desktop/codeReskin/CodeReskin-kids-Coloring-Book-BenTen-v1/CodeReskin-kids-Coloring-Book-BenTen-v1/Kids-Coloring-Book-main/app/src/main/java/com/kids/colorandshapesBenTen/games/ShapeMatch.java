package com.kids.colorandshapesBenTen.games;

import android.app.Activity;
import android.content.ClipData;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.DragEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import androidx.work.WorkRequest;


import com.kids.colorandshapesBenTen.MainActivity;
import com.kids.colorandshapesBenTen.R;

import com.kids.colorandshapesBenTen.lockActivity;
import com.kids.colorandshapesBenTen.media.MyMediaPlayer;
import com.kids.colorandshapesBenTen.pojo.ImageClassCollection;
import com.kids.colorandshapesBenTen.tools.RemoveBackButton;
import com.kids.colorandshapesBenTen.util.SharedPreference;
import com.plattysoft.leonids.ParticleSystem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class ShapeMatch extends Activity implements View.OnClickListener {
    ImageClassCollection Shape1;
    ImageClassCollection Shape2;
    ImageClassCollection Shape3;
    private ImageClassCollection Shape4;
    ImageClassCollection Shape5;
    private Animation animation;
    private Animation animation2;
    private RelativeLayout box1;
    private RelativeLayout box2;
    private ImageView btnExit;
    private ArrayList<Integer> circleArr = new ArrayList<>();
    private ImageView dust;
    private boolean homeButtonClicked = false;
    /* access modifiers changed from: private */
    public int i = 0;
    /* access modifiers changed from: private */
    public ImageView image5;
    /* access modifiers changed from: private */
    public ImageView image6;
    private ArrayList<ImageClassCollection> imageClassCollection;
    private ImageView imageQuiz;
    private ImageView inside_image5;
    private ImageView inside_image6;
    private Intent intent;
    /* access modifiers changed from: private */
    public int item_count = 7;
    private LinearLayout lock_layout;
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
    /* access modifiers changed from: private */
    public ImageView myImage7;
    private boolean nullView = false;
    private int[] num;
    private int[] numBottom;
    List<ImageView> objectImagesArr = new ArrayList();
    private int[] objectNum;
    private ArrayList<Integer> ovalArr = new ArrayList<>();
    private Integer randomCorrect1;
    private Integer randomCorrect2;
    private Integer randomCorrect3;
    private ArrayList<Integer> rectangleArr = new ArrayList<>();
    private ArrayList<Integer> squareArr = new ArrayList<>();
    private TranslateAnimation translate2;
    private ArrayList<Integer> triangleArr = new ArrayList<>();
    /* access modifiers changed from: private */
    public View view;

    static /* synthetic */ int access$1608(ShapeMatch shapeMatch) {
        int i2 = shapeMatch.i;
        shapeMatch.i = i2 + 1;
        return i2;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.shape_match);
        setRequestedOrientation(1);
        this.mediaPlayer = new MyMediaPlayer(this);
        this.homeButtonClicked = false;
        if (this.imageClassCollection == null) {
            this.imageClassCollection = new ArrayList<>();
        }
        intializeShapeObjectArr();
        createShapeSet();
        addShapes();
        setRandomNo();
        if (SharedPreference.getBuyChoise(this) > 0) {
            MainActivity.isBuy = Boolean.TRUE;
        }
        this.myImage1 = (ImageView) findViewById(R.id.shape1);
        this.myImage2 = (ImageView) findViewById(R.id.shape2);
        this.myImage3 = (ImageView) findViewById(R.id.shape3);
        this.myImage4 = (ImageView) findViewById(R.id.shape4);
        this.myImage5 = (ImageView) findViewById(R.id.shape5);
        this.myImage6 = (ImageView) findViewById(R.id.shape6);
        this.myImage7 = (ImageView) findViewById(R.id.shape7);
        this.image5 = (ImageView) findViewById(R.id.image5);
        this.image6 = (ImageView) findViewById(R.id.image6);
        this.box1 = (RelativeLayout) findViewById(R.id.box1);
        this.box2 = (RelativeLayout) findViewById(R.id.box2);
        this.box1.setOnClickListener(this);
        this.box2.setOnClickListener(this);
        this.inside_image5 = (ImageView) findViewById(R.id.inside_image5);
        this.inside_image6 = (ImageView) findViewById(R.id.inside_image6);
        setInvisibleBoxAndObjects();
        startBoxAnimation(this.box1, this.box2);
        addObjectsImageViewArr();
        this.myImage1.setOnTouchListener(new MyClickListener());
        this.myImage2.setOnTouchListener(new MyClickListener());
        this.myImage3.setOnTouchListener(new MyClickListener());
        this.myImage4.setOnTouchListener(new MyClickListener());
        this.myImage5.setOnTouchListener(new MyClickListener());
        this.myImage6.setOnTouchListener(new MyClickListener());
        this.myImage7.setOnTouchListener(new MyClickListener());
        this.image5.setOnDragListener(new MyDragListener());
        this.image6.setOnDragListener(new MyDragListener());
        ImageView imageView = (ImageView) findViewById(R.id.btnExit);
        this.btnExit = imageView;
        imageView.setOnClickListener(this);
        setRandomAnimalImages();
        setRandomAnimalBottomImages();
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
    public void startObjectAnimation() {
        startAnimation(this.myImage1);
        startAnimation(this.myImage2);
        startAnimation(this.myImage3);
        startAnimation(this.myImage4);
        startAnimation(this.myImage5);
        startAnimation(this.myImage6);
        startAnimation(this.myImage7);
    }

    /* access modifiers changed from: private */
    public void startAnimation(ImageView imageView) {
        Animation loadAnimation = AnimationUtils.loadAnimation(this, R.anim.rotate);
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

    private void setInvisibleBoxAndObjects() {
        this.myImage1.setVisibility(4);
        this.myImage2.setVisibility(4);
        this.myImage3.setVisibility(4);
        this.myImage4.setVisibility(4);
        this.myImage5.setVisibility(4);
        this.myImage6.setVisibility(4);
        this.myImage7.setVisibility(4);
        this.box1.setVisibility(4);
        this.box2.setVisibility(4);
    }

    /* access modifiers changed from: private */
    public void startShapeAnimation(final ImageView imageView, final ImageView imageView2, final ImageView imageView3, final ImageView imageView4, final ImageView imageView5, final ImageView imageView6, final ImageView imageView7) {
        imageView.setVisibility(4);
        imageView2.setVisibility(4);
        imageView3.setVisibility(4);
        imageView4.setVisibility(4);
        imageView5.setVisibility(4);
        imageView6.setVisibility(4);
        imageView7.setVisibility(4);
        Animation loadAnimation = AnimationUtils.loadAnimation(this, R.anim.pop_out);
        final Animation loadAnimation2 = AnimationUtils.loadAnimation(this, R.anim.pop_out);
        final Animation loadAnimation3 = AnimationUtils.loadAnimation(this, R.anim.pop_out);
        final Animation loadAnimation4 = AnimationUtils.loadAnimation(this, R.anim.pop_out);
        final Animation loadAnimation5 = AnimationUtils.loadAnimation(this, R.anim.pop_out);
        final Animation loadAnimation6 = AnimationUtils.loadAnimation(this, R.anim.pop_out);
        final Animation loadAnimation7 = AnimationUtils.loadAnimation(this, R.anim.pop_out);
        imageView.startAnimation(loadAnimation);
        loadAnimation.setAnimationListener(new Animation.AnimationListener() {
            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
                imageView.setVisibility(0);
                ShapeMatch.this.mediaPlayer.playSound(R.raw.appear);
            }

            public void onAnimationEnd(Animation animation) {
                imageView2.startAnimation(loadAnimation2);
            }
        });
        loadAnimation2.setAnimationListener(new Animation.AnimationListener() {
            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
                imageView2.setVisibility(0);
                ShapeMatch.this.mediaPlayer.playSound(R.raw.appear);
            }

            public void onAnimationEnd(Animation animation) {
                imageView3.startAnimation(loadAnimation3);
            }
        });
        loadAnimation3.setAnimationListener(new Animation.AnimationListener() {
            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
                imageView3.setVisibility(0);
                ShapeMatch.this.mediaPlayer.playSound(R.raw.appear);
            }

            public void onAnimationEnd(Animation animation) {
                imageView4.startAnimation(loadAnimation4);
            }
        });
        loadAnimation4.setAnimationListener(new Animation.AnimationListener() {
            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
                imageView4.setVisibility(0);
                ShapeMatch.this.mediaPlayer.playSound(R.raw.appear);
            }

            public void onAnimationEnd(Animation animation) {
                imageView5.startAnimation(loadAnimation5);
            }
        });
        loadAnimation5.setAnimationListener(new Animation.AnimationListener() {
            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
                imageView5.setVisibility(0);
                ShapeMatch.this.mediaPlayer.playSound(R.raw.appear);
            }

            public void onAnimationEnd(Animation animation) {
                imageView6.startAnimation(loadAnimation6);
            }
        });
        loadAnimation6.setAnimationListener(new Animation.AnimationListener() {
            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
                imageView6.setVisibility(0);
                ShapeMatch.this.mediaPlayer.playSound(R.raw.appear);
            }

            public void onAnimationEnd(Animation animation) {
                imageView7.startAnimation(loadAnimation7);
            }
        });
        loadAnimation7.setAnimationListener(new Animation.AnimationListener() {
            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
                imageView7.setVisibility(0);
                ShapeMatch.this.mediaPlayer.playSound(R.raw.appear);
            }

            public void onAnimationEnd(Animation animation) {
                ShapeMatch.this.startObjectAnimation();
            }
        });
    }

    private void addObjectsImageViewArr() {
        this.objectImagesArr.add(this.myImage1);
        this.objectImagesArr.add(this.myImage2);
        this.objectImagesArr.add(this.myImage3);
        this.objectImagesArr.add(this.myImage4);
        this.objectImagesArr.add(this.myImage5);
        this.objectImagesArr.add(this.myImage6);
        this.objectImagesArr.add(this.myImage7);
        Collections.shuffle(this.objectImagesArr);
    }

    private void intializeShapeObjectArr() {
        this.triangleArr.add(Integer.valueOf(R.drawable.obj_t1));
        this.triangleArr.add(Integer.valueOf(R.drawable.obj_t2));
        this.triangleArr.add(Integer.valueOf(R.drawable.obj_t3));
        this.triangleArr.add(Integer.valueOf(R.drawable.obj_t4));
        this.triangleArr.add(Integer.valueOf(R.drawable.obj_t5));
        this.triangleArr.add(Integer.valueOf(R.drawable.obj_t6));
        this.triangleArr.add(Integer.valueOf(R.drawable.obj_t7));
        this.triangleArr.add(Integer.valueOf(R.drawable.obj_t8));
        this.circleArr.add(Integer.valueOf(R.drawable.obj_c1));
        this.circleArr.add(Integer.valueOf(R.drawable.obj_c2));
        this.circleArr.add(Integer.valueOf(R.drawable.obj_c3));
        this.circleArr.add(Integer.valueOf(R.drawable.obj_c4));
        this.circleArr.add(Integer.valueOf(R.drawable.obj_c5));
        this.circleArr.add(Integer.valueOf(R.drawable.obj_c6));
        this.circleArr.add(Integer.valueOf(R.drawable.obj_c7));
        this.circleArr.add(Integer.valueOf(R.drawable.obj_c8));
        this.circleArr.add(Integer.valueOf(R.drawable.obj_c9));
        this.circleArr.add(Integer.valueOf(R.drawable.obj_c10));
        this.circleArr.add(Integer.valueOf(R.drawable.obj_c11));
        this.circleArr.add(Integer.valueOf(R.drawable.obj_c12));
        this.rectangleArr.add(Integer.valueOf(R.drawable.obj_r1));
        this.rectangleArr.add(Integer.valueOf(R.drawable.obj_r2));
        this.rectangleArr.add(Integer.valueOf(R.drawable.obj_r3));
        this.rectangleArr.add(Integer.valueOf(R.drawable.obj_r4));
        this.rectangleArr.add(Integer.valueOf(R.drawable.obj_r5));
        this.rectangleArr.add(Integer.valueOf(R.drawable.obj_r6));
        this.rectangleArr.add(Integer.valueOf(R.drawable.obj_r7));
        this.rectangleArr.add(Integer.valueOf(R.drawable.obj_r8));
        this.rectangleArr.add(Integer.valueOf(R.drawable.obj_r9));
        this.squareArr.add(Integer.valueOf(R.drawable.obj_s1));
        this.squareArr.add(Integer.valueOf(R.drawable.obj_s2));
        this.squareArr.add(Integer.valueOf(R.drawable.obj_s3));
        this.squareArr.add(Integer.valueOf(R.drawable.obj_s4));
        this.squareArr.add(Integer.valueOf(R.drawable.obj_s5));
        this.squareArr.add(Integer.valueOf(R.drawable.obj_s6));
        this.squareArr.add(Integer.valueOf(R.drawable.obj_s7));
        this.squareArr.add(Integer.valueOf(R.drawable.obj_s8));
        this.squareArr.add(Integer.valueOf(R.drawable.obj_s9));
        this.ovalArr.add(Integer.valueOf(R.drawable.obj_o1));
        this.ovalArr.add(Integer.valueOf(R.drawable.obj_o2));
        this.ovalArr.add(Integer.valueOf(R.drawable.obj_o3));
        this.ovalArr.add(Integer.valueOf(R.drawable.obj_o4));
        this.ovalArr.add(Integer.valueOf(R.drawable.obj_o5));
        this.ovalArr.add(Integer.valueOf(R.drawable.obj_o6));
        this.ovalArr.add(Integer.valueOf(R.drawable.obj_o7));
        this.ovalArr.add(Integer.valueOf(R.drawable.obj_o8));
        this.ovalArr.add(Integer.valueOf(R.drawable.obj_o9));
    }

    private void startBoxAnimation(final RelativeLayout relativeLayout, final RelativeLayout relativeLayout2) {
        Animation loadAnimation = AnimationUtils.loadAnimation(this, R.anim.jump);
        this.animation = loadAnimation;
        relativeLayout.startAnimation(loadAnimation);
        relativeLayout2.startAnimation(this.animation);
        this.animation.setAnimationListener(new Animation.AnimationListener() {
            public void onAnimationRepeat(Animation animation) {
            }

            public void onAnimationStart(Animation animation) {
                relativeLayout.setVisibility(0);
                relativeLayout2.setVisibility(0);
                ShapeMatch.this.mediaPlayer.playSound(R.raw.appear3);
            }

            public void onAnimationEnd(Animation animation) {
                ShapeMatch shapeMatch = ShapeMatch.this;
                shapeMatch.startShapeAnimation(shapeMatch.myImage1, ShapeMatch.this.myImage2, ShapeMatch.this.myImage3, ShapeMatch.this.myImage4, ShapeMatch.this.myImage5, ShapeMatch.this.myImage6, ShapeMatch.this.myImage7);
            }
        });
    }

    public void removeListItemABC() {
        ArrayList<ImageClassCollection> arrayList = this.imageClassCollection;
        arrayList.removeAll(arrayList);
    }

    public void createShapeSet() {
        this.Shape1 = new ImageClassCollection(R.drawable.s_triangle, false, R.raw.triangle, R.string.triangle, this.triangleArr);
        this.Shape2 = new ImageClassCollection(R.drawable.s_circle, false, R.raw.circle, R.string.circle, this.circleArr);
        this.Shape3 = new ImageClassCollection(R.drawable.s_rectangle2, false, R.raw.rectangle, R.string.rectangle, this.rectangleArr);
        this.Shape4 = new ImageClassCollection(R.drawable.s_oval, false, R.raw.oval, R.string.oval, this.ovalArr);
        this.Shape5 = new ImageClassCollection(R.drawable.s_square, false, R.raw.square, R.string.square, this.squareArr);
    }

    public void addShapes() {
        this.imageClassCollection.add(this.Shape1);
        this.imageClassCollection.add(this.Shape2);
        this.imageClassCollection.add(this.Shape3);
        this.imageClassCollection.add(this.Shape4);
        this.imageClassCollection.add(this.Shape5);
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
        this.mediaPlayer.StopMp();
        switch (view2.getId()) {
            case R.id.box1 /*2131230842*/:
                this.mediaPlayer.playSound(this.imageClassCollection.get(this.numBottom[0]).getImageSoundId());
                return;
            case R.id.box2 /*2131230843*/:
                this.mediaPlayer.playSound(this.imageClassCollection.get(this.numBottom[1]).getImageSoundId());
                return;
            case R.id.btnExit /*2131230850*/:
                startButtonAnimation(this.btnExit);
                return;
            default:
                return;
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
                ShapeMatch.this.finishActivity();
            }
        });
        imageView.startAnimation(loadAnimation);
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
                ShapeMatch.this.playObjectSound(((Integer) view.getTag()).intValue());
            }
            return true;
        }
    }

    class MyDragListener implements View.OnDragListener {
        MyDragListener() {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:3:0x0014, code lost:
            if (r0 != 4) goto L_0x0102;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public boolean onDrag(View r7, DragEvent r8) {
            /*
                r6 = this;
                com.kids.colorandshapesBenTen.games.ShapeMatch r0 = com.kids.colorandshapesBenTen.games.ShapeMatch.this
                java.lang.Object r1 = r8.getLocalState()
                android.view.View r1 = (android.view.View) r1
                android.view.View unused = r0.view = r1
                int r0 = r8.getAction()
                r1 = 3
                r2 = 1
                if (r0 == r1) goto L_0x0018
                r7 = 4
                if (r0 == r7) goto L_0x00f5
                goto L_0x0102
            L_0x0018:
                com.kids.colorandshapesBenTen.games.ShapeMatch r0 = com.kids.colorandshapesBenTen.games.ShapeMatch.this
                android.view.View r0 = r0.view
                if (r0 == 0) goto L_0x00f5
                com.kids.colorandshapesBenTen.games.ShapeMatch r8 = com.kids.colorandshapesBenTen.games.ShapeMatch.this
                r0 = 2131230998(0x7f080116, float:1.8078065E38)
                android.view.View r8 = r8.findViewById(r0)
                r1 = 0
                r3 = 2131230999(0x7f080117, float:1.8078067E38)
                if (r7 == r8) goto L_0x004e
                com.kids.colorandshapesBenTen.games.ShapeMatch r8 = com.kids.colorandshapesBenTen.games.ShapeMatch.this
                android.view.View r8 = r8.findViewById(r3)
                if (r7 != r8) goto L_0x0038
                goto L_0x004e
            L_0x0038:
                com.kids.colorandshapesBenTen.games.ShapeMatch r7 = com.kids.colorandshapesBenTen.games.ShapeMatch.this
                android.view.View r7 = r7.view
                r7.setVisibility(r1)
                com.kids.colorandshapesBenTen.games.ShapeMatch r7 = com.kids.colorandshapesBenTen.games.ShapeMatch.this
                android.view.View r8 = r7.view
                android.widget.ImageView r8 = (android.widget.ImageView) r8
                r7.startAnimation(r8)
                goto L_0x0102
            L_0x004e:
                com.kids.colorandshapesBenTen.games.ShapeMatch r8 = com.kids.colorandshapesBenTen.games.ShapeMatch.this     // Catch:{ Exception -> 0x00f0 }
                android.view.View r8 = r8.view     // Catch:{ Exception -> 0x00f0 }
                android.view.ViewParent r8 = r8.getParent()     // Catch:{ Exception -> 0x00f0 }
                android.view.ViewGroup r8 = (android.view.ViewGroup) r8     // Catch:{ Exception -> 0x00f0 }
                com.kids.colorandshapesBenTen.games.ShapeMatch r4 = com.kids.colorandshapesBenTen.games.ShapeMatch.this     // Catch:{ Exception -> 0x00f0 }
                android.view.View r4 = r4.view     // Catch:{ Exception -> 0x00f0 }
                java.lang.Object r4 = r4.getTag()     // Catch:{ Exception -> 0x00f0 }
                java.lang.Object r5 = r7.getTag()     // Catch:{ Exception -> 0x00f0 }
                boolean r4 = r4.equals(r5)     // Catch:{ Exception -> 0x00f0 }
                if (r4 == 0) goto L_0x00cf
                com.kids.colorandshapesBenTen.games.ShapeMatch r1 = com.kids.colorandshapesBenTen.games.ShapeMatch.this     // Catch:{ Exception -> 0x00f0 }
                android.view.View r1 = r1.view     // Catch:{ Exception -> 0x00f0 }
                r8.removeView(r1)     // Catch:{ Exception -> 0x00f0 }
                com.kids.colorandshapesBenTen.games.ShapeMatch r8 = com.kids.colorandshapesBenTen.games.ShapeMatch.this     // Catch:{ Exception -> 0x00f0 }
                android.view.View r8 = r8.findViewById(r0)     // Catch:{ Exception -> 0x00f0 }
                if (r7 != r8) goto L_0x0089
                com.kids.colorandshapesBenTen.games.ShapeMatch r7 = com.kids.colorandshapesBenTen.games.ShapeMatch.this     // Catch:{ Exception -> 0x00f0 }
                android.widget.ImageView r8 = r7.image5     // Catch:{ Exception -> 0x00f0 }
                r7.startOneShotParticle(r8)     // Catch:{ Exception -> 0x00f0 }
                goto L_0x009a
            L_0x0089:
                com.kids.colorandshapesBenTen.games.ShapeMatch r8 = com.kids.colorandshapesBenTen.games.ShapeMatch.this     // Catch:{ Exception -> 0x00f0 }
                android.view.View r8 = r8.findViewById(r3)     // Catch:{ Exception -> 0x00f0 }
                if (r7 != r8) goto L_0x009a
                com.kids.colorandshapesBenTen.games.ShapeMatch r7 = com.kids.colorandshapesBenTen.games.ShapeMatch.this     // Catch:{ Exception -> 0x00f0 }
                android.widget.ImageView r8 = r7.image6     // Catch:{ Exception -> 0x00f0 }
                r7.startOneShotParticle(r8)     // Catch:{ Exception -> 0x00f0 }
            L_0x009a:
                com.kids.colorandshapesBenTen.games.ShapeMatch r7 = com.kids.colorandshapesBenTen.games.ShapeMatch.this     // Catch:{ Exception -> 0x00f0 }
                com.kids.colorandshapesBenTen.media.MyMediaPlayer r7 = r7.mediaPlayer     // Catch:{ Exception -> 0x00f0 }
                r8 = 2131624012(0x7f0e004c, float:1.8875192E38)
                r7.playSound(r8)     // Catch:{ Exception -> 0x00f0 }
                com.kids.colorandshapesBenTen.games.ShapeMatch r7 = com.kids.colorandshapesBenTen.games.ShapeMatch.this     // Catch:{ Exception -> 0x00f0 }
                int r7 = r7.i     // Catch:{ Exception -> 0x00f0 }
                com.kids.colorandshapesBenTen.games.ShapeMatch r8 = com.kids.colorandshapesBenTen.games.ShapeMatch.this     // Catch:{ Exception -> 0x00f0 }
                int r8 = r8.item_count     // Catch:{ Exception -> 0x00f0 }
                int r8 = r8 - r2
                if (r7 != r8) goto L_0x00c9
                com.kids.colorandshapesBenTen.games.ShapeMatch r7 = com.kids.colorandshapesBenTen.games.ShapeMatch.this     // Catch:{ Exception -> 0x00f0 }
                r7.startOneEmitterParticle()     // Catch:{ Exception -> 0x00f0 }
                android.os.Handler r7 = new android.os.Handler     // Catch:{ Exception -> 0x00f0 }
                r7.<init>()     // Catch:{ Exception -> 0x00f0 }
                com.kids.colorandshapesBenTen.games.ShapeMatch$MyDragListener$1 r8 = new com.kids.colorandshapesBenTen.games.ShapeMatch$MyDragListener$1     // Catch:{ Exception -> 0x00f0 }
                r8.<init>()     // Catch:{ Exception -> 0x00f0 }
                r0 = 2000(0x7d0, double:9.88E-321)
                r7.postDelayed(r8, r0)     // Catch:{ Exception -> 0x00f0 }
            L_0x00c9:
                com.kids.colorandshapesBenTen.games.ShapeMatch r7 = com.kids.colorandshapesBenTen.games.ShapeMatch.this     // Catch:{ Exception -> 0x00f0 }
                com.kids.colorandshapesBenTen.games.ShapeMatch.access$1608(r7)     // Catch:{ Exception -> 0x00f0 }
                goto L_0x0102
            L_0x00cf:
                com.kids.colorandshapesBenTen.games.ShapeMatch r7 = com.kids.colorandshapesBenTen.games.ShapeMatch.this     // Catch:{ Exception -> 0x00f0 }
                android.view.View r8 = r7.view     // Catch:{ Exception -> 0x00f0 }
                android.widget.ImageView r8 = (android.widget.ImageView) r8     // Catch:{ Exception -> 0x00f0 }
                r7.startAnimation(r8)     // Catch:{ Exception -> 0x00f0 }
                com.kids.colorandshapesBenTen.games.ShapeMatch r7 = com.kids.colorandshapesBenTen.games.ShapeMatch.this     // Catch:{ Exception -> 0x00f0 }
                android.view.View r7 = r7.view     // Catch:{ Exception -> 0x00f0 }
                r7.setVisibility(r1)     // Catch:{ Exception -> 0x00f0 }
                com.kids.colorandshapesBenTen.games.ShapeMatch r7 = com.kids.colorandshapesBenTen.games.ShapeMatch.this     // Catch:{ Exception -> 0x00f0 }
                com.kids.colorandshapesBenTen.media.MyMediaPlayer r7 = r7.mediaPlayer     // Catch:{ Exception -> 0x00f0 }
                r8 = 2131624013(0x7f0e004d, float:1.8875194E38)
                r7.playSound(r8)     // Catch:{ Exception -> 0x00f0 }
                goto L_0x0102
            L_0x00f0:
                r7 = move-exception
                r7.printStackTrace()
                goto L_0x0102
            L_0x00f5:
                com.kids.colorandshapesBenTen.games.ShapeMatch r7 = com.kids.colorandshapesBenTen.games.ShapeMatch.this
                boolean r7 = r7.dropEventNotHandled(r8)
                if (r7 == 0) goto L_0x0102
                com.kids.colorandshapesBenTen.games.ShapeMatch r7 = com.kids.colorandshapesBenTen.games.ShapeMatch.this
                r7.visibleAllView()
            L_0x0102:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kids.colorandshapesBenTen.games.ShapeMatch.MyDragListener.onDrag(android.view.View, android.view.DragEvent):boolean");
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
        this.myImage4.setVisibility(0);
        this.myImage5.setVisibility(0);
        this.myImage6.setVisibility(0);
        this.myImage7.setVisibility(0);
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
        ArrayList<Integer> randomNonRepeatingIntegers = getRandomNonRepeatingIntegers(this.imageClassCollection.size(), 0, this.imageClassCollection.size() - 1);
        this.randomCorrect1 = randomNonRepeatingIntegers.get(0);
        this.randomCorrect2 = randomNonRepeatingIntegers.get(1);
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.randomCorrect1);
        arrayList.add(this.randomCorrect2);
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
        this.objectImagesArr.get(0).setTag(Integer.valueOf(this.numBottom[0]));
        this.objectImagesArr.get(1).setTag(Integer.valueOf(this.numBottom[0]));
        this.objectImagesArr.get(2).setTag(Integer.valueOf(this.numBottom[0]));
        this.objectImagesArr.get(3).setTag(Integer.valueOf(this.numBottom[0]));
        this.objectImagesArr.get(4).setTag(Integer.valueOf(this.numBottom[1]));
        this.objectImagesArr.get(5).setTag(Integer.valueOf(this.numBottom[1]));
        this.objectImagesArr.get(6).setTag(Integer.valueOf(this.numBottom[1]));
        this.objectImagesArr.get(0).setImageResource(this.imageClassCollection.get(this.numBottom[0]).getImageCollectionArr().get(0).intValue());
        this.objectImagesArr.get(1).setImageResource(this.imageClassCollection.get(this.numBottom[0]).getImageCollectionArr().get(1).intValue());
        this.objectImagesArr.get(2).setImageResource(this.imageClassCollection.get(this.numBottom[0]).getImageCollectionArr().get(2).intValue());
        this.objectImagesArr.get(3).setImageResource(this.imageClassCollection.get(this.numBottom[0]).getImageCollectionArr().get(3).intValue());
        this.objectImagesArr.get(4).setImageResource(this.imageClassCollection.get(this.numBottom[1]).getImageCollectionArr().get(0).intValue());
        this.objectImagesArr.get(5).setImageResource(this.imageClassCollection.get(this.numBottom[1]).getImageCollectionArr().get(1).intValue());
        this.objectImagesArr.get(6).setImageResource(this.imageClassCollection.get(this.numBottom[1]).getImageCollectionArr().get(2).intValue());
    }

    private void setRandomAnimalBottomImages() {
        this.image5.setTag(Integer.valueOf(this.numBottom[0]));
        this.image6.setTag(Integer.valueOf(this.numBottom[1]));
        this.image5.setImageResource(this.imageClassCollection.get(this.numBottom[0]).getImageResourceId());
        this.image6.setImageResource(this.imageClassCollection.get(this.numBottom[1]).getImageResourceId());
    }

    public void playObjectSound(int i2) {
        this.mediaPlayer.StopMp();
        this.mediaPlayer.playSound(this.imageClassCollection.get(i2).getImageSoundId());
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

    /* access modifiers changed from: private */
    public void finishActivity() {
        try {
            this.homeButtonClicked = true;
    
            this.mediaPlayer.StopMp();
            this.mediaPlayer.playSound(R.raw.click);
            finish();
        } catch (Exception e) {
            Log.e("CRASH_CHECK", e.toString());
        }
    }
}
