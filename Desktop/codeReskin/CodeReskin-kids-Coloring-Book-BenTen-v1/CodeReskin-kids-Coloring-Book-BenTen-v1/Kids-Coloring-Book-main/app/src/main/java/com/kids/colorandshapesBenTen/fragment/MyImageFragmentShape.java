package com.kids.colorandshapesBenTen.fragment;

import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.Glide;

import com.kids.colorandshapesBenTen.R;
import com.kids.colorandshapesBenTen.flashcards.FlashCardShape;
import java.util.Random;

public class MyImageFragmentShape extends Fragment implements View.OnClickListener {
    Animation animationServiceList;
    private Typeface font;
    int imageBackgroundColor;
    int imageName;
    int imageNameSoundID;
    boolean imageNameSoundIDFlag;
    int imageResourceId;
    int imageSoundId;
    boolean imageSoundIdFlag;
    int imageType;
    ImageView imageView;
    ImageView imageView2;
    private int page;
    Random random;

    public int getRandomAnimation(int i) {
        switch (i) {
            case 1:
                return R.anim.bounce;
            case 2:
                return R.anim.clockwise;
            case 3:
                return R.anim.clockwise2;
            case 4:
                return R.anim.fade_in;
            case 5:
                return R.anim.move;
            case 6:
                return R.anim.scale;
            case 7:
                return R.anim.shake;
            case 8:
                return R.anim.shake1;
            case 9:
                return R.anim.slide_up;
            default:
                return R.anim.zoom_in;
        }
    }

    public void onClick(View view) {
    }

    public static MyImageFragmentShape newInstance(int i, int i2, boolean z, int i3, boolean z2, int i4, int i5, int i6, int i7) {
        MyImageFragmentShape myImageFragmentShape = new MyImageFragmentShape();
        Bundle bundle = new Bundle();
        bundle.putInt("position", i);
        bundle.putInt("imageResourceId", i2);
        bundle.putBoolean("imageSoundIdFlag", z);
        bundle.putInt("imageSoundId", i3);
        bundle.putBoolean("imageNameSoundIDFlag", z2);
        bundle.putInt("imageNameSoundID", i4);
        bundle.putInt("imageName", i5);
        bundle.putInt("imageBackgroundColor", i6);
        bundle.putInt("imageType", i7);
        myImageFragmentShape.setArguments(bundle);
        return myImageFragmentShape;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.page = getArguments().getInt("position", 0);
        this.imageResourceId = getArguments().getInt("imageResourceId", 0);
        this.imageSoundIdFlag = getArguments().getBoolean("imageSoundIdFlag", false);
        this.imageSoundId = getArguments().getInt("imageSoundId", 0);
        this.imageNameSoundIDFlag = getArguments().getBoolean("imageNameSoundIDFlag", false);
        this.imageNameSoundID = getArguments().getInt("imageNameSoundID", 0);
        this.imageName = getArguments().getInt("imageName", 0);
        this.imageBackgroundColor = getArguments().getInt("imageBackgroundColor", 0);
        this.imageType = getArguments().getInt("imageType", 0);
        this.random = new Random();
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.my_image_fragment_shape, viewGroup, false);
        this.imageView = (ImageView) inflate.findViewById(R.id.imageView1);
        Glide.with((FragmentActivity) FlashCardShape.mContext).load(Integer.valueOf(this.imageResourceId)).into(this.imageView);
        this.imageView2 = (ImageView) inflate.findViewById(R.id.imageView2);
        Glide.with((FragmentActivity) FlashCardShape.mContext).load(Integer.valueOf(this.page)).into(this.imageView2);
        TextView textView = (TextView) inflate.findViewById(R.id.tvAnimalName);
        Typeface createFromAsset = Typeface.createFromAsset(getActivity().getApplicationContext().getAssets(), "english.ttf");
        this.font = createFromAsset;
        textView.setTypeface(createFromAsset);
        textView.setText(getResources().getString(this.imageName));
        return inflate;
    }

    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.imageView.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                FlashCardShape.mContext.mediaPlayer.StopMp();
                int nextInt = MyImageFragmentShape.this.random.nextInt(9) + 1;
                int randomAnimation = MyImageFragmentShape.this.getRandomAnimation(nextInt);
                MyImageFragmentShape myImageFragmentShape = MyImageFragmentShape.this;
                myImageFragmentShape.animationServiceList = AnimationUtils.loadAnimation(myImageFragmentShape.getActivity(), randomAnimation);
                MyImageFragmentShape.this.imageView.startAnimation(MyImageFragmentShape.this.animationServiceList);
                if (MyImageFragmentShape.this.imageNameSoundIDFlag) {
                    FlashCardShape.mContext.mediaPlayer.playSound(MyImageFragmentShape.this.imageNameSoundID);
                } else {
                    MyImageFragmentShape.this.randomSoundPlay(nextInt);
                }
            }
        });
        this.imageView2.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                FlashCardShape.mContext.mediaPlayer.StopMp();
                int nextInt = MyImageFragmentShape.this.random.nextInt(9) + 1;
                int randomAnimation = MyImageFragmentShape.this.getRandomAnimation(nextInt);
                MyImageFragmentShape myImageFragmentShape = MyImageFragmentShape.this;
                myImageFragmentShape.animationServiceList = AnimationUtils.loadAnimation(myImageFragmentShape.getActivity(), randomAnimation);
                MyImageFragmentShape.this.imageView2.startAnimation(MyImageFragmentShape.this.animationServiceList);
                if (MyImageFragmentShape.this.imageSoundIdFlag) {
                    FlashCardShape.mContext.mediaPlayer.playSound(MyImageFragmentShape.this.imageSoundId);
                } else {
                    MyImageFragmentShape.this.randomSoundPlay(nextInt);
                }
            }
        });
    }

    public void randomSoundPlay(int i) {
        switch (i) {
            case 1:
                FlashCardShape.mContext.mediaPlayer.playSound(R.raw.random_comical);
                return;
            case 2:
                FlashCardShape.mContext.mediaPlayer.playSound(R.raw.random_anim_boing);
                return;
            case 3:
                FlashCardShape.mContext.mediaPlayer.playSound(R.raw.random_sticky);
                return;
            case 4:
                FlashCardShape.mContext.mediaPlayer.playSound(R.raw.random_effect_sparkle);
                return;
            case 5:
                FlashCardShape.mContext.mediaPlayer.playSound(R.raw.random_gone);
                return;
            case 6:
                FlashCardShape.mContext.mediaPlayer.playSound(R.raw.random_peeking);
                return;
            case 7:
                FlashCardShape.mContext.mediaPlayer.playSound(R.raw.random_whish);
                return;
            case 8:
                FlashCardShape.mContext.mediaPlayer.playSound(R.raw.random_squeaky_pop);
                return;
            case 9:
                FlashCardShape.mContext.mediaPlayer.playSound(R.raw.random_whiparound);
                return;
            case 10:
                FlashCardShape.mContext.mediaPlayer.playSound(R.raw.random_twitch);
                return;
            default:
                return;
        }
    }
}
