package com.kids.colorandshapesBenTen.constants;

import android.media.SoundPool;

import android.util.TypedValue;

import androidx.constraintlayout.core.motion.utils.TypedValues;

import com.kids.colorandshapesBenTen.BuildConfig;
import com.kids.colorandshapesBenTen.R;
import com.kids.colorandshapesBenTen.pojo.MyMoreApps;

import java.util.ArrayList;
import java.util.Random;

public class MyConstant {
    public static String ADMOB_AD_UNIT_ID = "ca-app-pub-6006920678118086/4373911127";
    public static String ADMOB_APP_ID = "ca-app-pub-6006920678118086~7405536985";
    public static String BANNER_AD_ID = "ca-app-pub-6006920678118086/4520446255";
    public static int BRUSH_SIZE = 30;
    public static int BRUSH_WIDTH = 50;
    public static int COLORING_BOOK_ID = 0; // Corrected variable name
    public static int DRAW_COLOR = 0;
    public static int ERASER_WIDTH = 50;
    public static String INTERSTITIAL_AD_ID = "ca-app-pub-6006920678118086/5997179452";
    public static boolean IS_RAINBOW_COLOR_SELECTED = true;
    public static boolean IS_ZOOM_CLICKED = false; // Corrected variable name
    public static int PEN_WIDTH = 8;
    public static int SELECTED_TOOL = 0;
    public static int STROKE_WIDTH = 0;
    public static final int TYPE_BRUSH = 1;
    public static final int TYPE_BRUSH_SIZE1 = 20;
    public static final int TYPE_BRUSH_SIZE2 = 30;
    public static final int TYPE_BRUSH_SIZE3 = 40;
    public static final int TYPE_BUCKET = 0;
    public static final int TYPE_COLOR = 0;
    public static final int TYPE_ERASER = 2;
    public static int TYPE_FILL = 0;
    public static final int TYPE_FOUR_PLUS = 1; // Corrected variable name
    public static final int TYPE_GLITTER = 2;
    public static final int TYPE_GLOW = 2;
    public static int TYPE_GLOW_PEN = 0;
    public static final int TYPE_GLOW_PEN_DASHED = 3;
    public static final int TYPE_GLOW_PEN_DOTTED = 2;
    public static final int TYPE_GLOW_PEN_PLAIN = 1;
    public static int TYPE_GLOW_RADIUS = 5;
    public static final int TYPE_GLOW_RADIUS1 = 5;
    public static final int TYPE_GLOW_RADIUS2 = 8;
    public static final int TYPE_GLOW_RADIUS3 = 10;
    public static final int TYPE_PATTERN = 1;
    public static final int TYPE_TWO_PLUS = 0; // Corrected variable name
    public static SoundPool activePool = null;
    public static boolean appStartFirstTime = false;
    public static Integer[] bitmapHardIds = null;
    public static Integer[] bitmapIds;
    public static int brush1Width = 0;
    public static int brushWidth = 0;
    public static int colorCount = 20;
    public static int drawColor = 0;
    public static int drawHeight = TypedValues.TransitionType.TYPE_DURATION;
    public static int drawWidth = TypedValues.TransitionType.TYPE_DURATION;
    public static boolean erase = false;
    public static float eraseR = 30.0f;
    public static int eraseWidth = 50;
    public static float eraseX = 0.0f;
    public static float eraseY = 0.0f;
    public static SoundPool firstPool = null;
    public static int flashCardType = 0;
    public static boolean fromGridActivityColoringBook = false;
    public static int heightInPixels = 0;
    public static MyMoreApps i1 = null;
    public static MyMoreApps i10 = null;
    private static MyMoreApps i11 = null;
    private static MyMoreApps i12 = null;
    public static MyMoreApps i2 = null;
    public static MyMoreApps i3 = null;
    public static MyMoreApps i4 = null;
    public static MyMoreApps i5 = null;
    public static MyMoreApps i6 = null;
    public static MyMoreApps i7 = null;
    public static MyMoreApps i8 = null;
    public static MyMoreApps i9 = null;
    public static boolean isAdmobInterstitialLoadFailed = false; // Corrected variable name
    public static boolean isBackFromDrawActivity = false;
    static ArrayList<Integer> list = null;
    public static String moreAppLink = "market://details?id=com.firststep.alphabats";
    public static boolean mute = false;
    public static ArrayList<MyMoreApps> myMoreApps = new ArrayList<>();
    public static ArrayList<MyMoreApps> myMoreAppsArr = addMoreApps();
    public static int onSizeCalled = 0;
    public static int penWidth = 0;
    public static int[] pixels = null;
    static int randomCorrect1 = 0;
    static int randomCorrect2;
    static int randomCorrect3;
    static int randomCorrect4;
    static int randomCorrect5;
    static int randomCorrect6;
    public static String randomCorrectLink1;
    static String randomCorrectLink2;
    static String randomCorrectLink3;
    static String randomCorrectLink4;
    static String randomCorrectLink5;
    static String randomCorrectLink6;
    public static double screenRatio = 0.0d;
    public static int selectedImageFromBitmap = -1;
    public static int selectedTool = 0;
    public static Integer[] selectedBitmapIds = null; // Corrected variable name
    public static boolean showNewApp = false;
    public static int streamID = 0;
    public static int strokeWidth = 0;
    public static boolean updateChecked = false;
    public static int widthInPixels = 0;
    public static String youtubeLink = "https://www.youtube.com/watch?v=I51N4sL4r8Y&list=PLbDrWN8YfClHUgPh2QUv_IKEHNs6eYlWH&index=2";

    static {
        bitmapIds = new Integer[]{R.drawable.bitmap_blank, R.drawable.bitmap0, R.drawable.bitmap1, R.drawable.bitmap2, myMoreAppsArr.get(randomCorrect1).getImageName(), R.drawable.bitmap4, R.drawable.bitmap5, R.drawable.bitmap6, R.drawable.bitmap7, R.drawable.bitmap8, R.drawable.bitmap9, R.drawable.bitmap10, R.drawable.bitmap11, R.drawable.bitmap12, R.drawable.bitmap13, R.drawable.bitmap14, R.drawable.bitmap15, R.drawable.bitmap16, R.drawable.bitmap17, R.drawable.bitmap18, R.drawable.bitmap19, R.drawable.bitmap20, R.drawable.bitmap21, R.drawable.bitmap22, R.drawable.bitmap23, R.drawable.bitmap24, R.drawable.bitmap25, R.drawable.bitmap26, R.drawable.bitmap27};
        ArrayList<Integer> randomNonRepeatingIntegers = getRandomNonRepeatingIntegers(myMoreApps.size(), 0, myMoreApps.size() - 1);
        list = randomNonRepeatingIntegers;
        randomCorrect1 = randomNonRepeatingIntegers.get(0);
        randomCorrect2 = list.get(1);
        randomCorrect3 = list.get(2);
        randomCorrect4 = list.get(3);
        randomCorrect5 = list.get(4);
        randomCorrect6 = list.get(5);
        randomCorrectLink1 = myMoreApps.get(list.get(0)).getLinkName();
        randomCorrectLink2 = myMoreApps.get(list.get(1)).getLinkName();
        randomCorrectLink3 = myMoreApps.get(list.get(2)).getLinkName();
        randomCorrectLink4 = myMoreApps.get(list.get(3)).getLinkName();
        randomCorrectLink5 = myMoreApps.get(list.get(4)).getLinkName();
        randomCorrectLink6 = myMoreApps.get(list.get(5)).getLinkName();
    }

    private static ArrayList<MyMoreApps> addMoreApps() {
        i1 = new MyMoreApps(R.drawable.free_1, "com.freeBabyGames.balloonPopKids");
        i2 = new MyMoreApps(R.drawable.free_2, "com.firststep.alphabats");
        i3 = new MyMoreApps(R.drawable.free_3, "com.KidsFreeGame.Piano.Rhymes.Rhymes");
        i4 = new MyMoreApps(R.drawable.free_4, "com.kids.preschool.learning.games");
        i5 = new MyMoreApps(R.drawable.free_5, "com.baby.kidsgames.babyfirstword");
        i6 = new MyMoreApps(R.drawable.free_6, "com.kidsgame.animal.sound");
        i7 = new MyMoreApps(R.drawable.free_7, "com.gamesforkids.numbers123.tracing");
        i8 = new MyMoreApps(R.drawable.free_8, BuildConfig.APPLICATION_ID);
        i9 = new MyMoreApps(R.drawable.free_9, "com.KidsFreeGames.Puzzles.NurseyRhymes");
        i10 = new MyMoreApps(R.drawable.free_10, "com.kids.Alphabet.number.piano.Game.Free");
        i11 = new MyMoreApps(R.drawable.free_11, "com.gamesforkids.preschoolworksheets.alphabets");
        i12 = new MyMoreApps(R.drawable.free_11, "com.gamesforkids.memory.animals");
        myMoreApps.add(i1);
        myMoreApps.add(i2);
        myMoreApps.add(i3);
        myMoreApps.add(i4);
        myMoreApps.add(i5);
        myMoreApps.add(i6);
        myMoreApps.add(i7);
        myMoreApps.add(i8);
        myMoreApps.add(i9);
        myMoreApps.add(i10);
        myMoreApps.add(i11);
        myMoreApps.add(i12);
        return myMoreApps;
    }

    public static ArrayList<Integer> getRandomNonRepeatingIntegers(int i, int i13, int i14) {
        ArrayList<Integer> arrayList = new ArrayList<>();
        while (arrayList.size() < i - 1) {
            int randomInt = getRandomInt(i13, i14);
            if (!arrayList.contains(randomInt)) {
                arrayList.add(randomInt);
            }
        }
        return arrayList;
    }

    public static int getRandomInt(int i, int i13) {
        return new Random().nextInt((i13 - i) + 1) + i;
    }
}
