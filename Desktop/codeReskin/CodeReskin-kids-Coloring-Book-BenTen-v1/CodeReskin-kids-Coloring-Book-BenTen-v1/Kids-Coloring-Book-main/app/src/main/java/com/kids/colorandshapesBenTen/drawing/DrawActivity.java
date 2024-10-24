package com.kids.colorandshapesBenTen.drawing;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.view.PointerIconCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.kids.colorandshapesBenTen.CapturePhotoUtils;
import com.kids.colorandshapesBenTen.R;
import com.kids.colorandshapesBenTen.ShareUrArt;

import com.kids.colorandshapesBenTen.ads.AdManager;
import com.kids.colorandshapesBenTen.constants.MyConstant;
import com.kids.colorandshapesBenTen.media.MediaPlayerSoundAndMusic;
import com.kids.colorandshapesBenTen.media.MyMediaPlayer;
import com.kids.colorandshapesBenTen.pojo.Data;
import com.kids.colorandshapesBenTen.tools.DisplayManager;
import com.kids.colorandshapesBenTen.tools.RemoveBackButton;
import com.kids.colorandshapesBenTen.util.OnPermissionListener;
import com.kids.colorandshapesBenTen.util.PermissionDialogListener;
import com.kids.colorandshapesBenTen.util.PermissionDialogUtil;
import com.kids.colorandshapesBenTen.util.PermissionRequest;
import com.kids.colorandshapesBenTen.util.SharedPreference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DrawActivity extends Activity implements View.OnClickListener {
    private static final int BRUSH = 2;
    private static final int ERASER = 3;
    private static final int NEW_PAGE = 5;
    private static final int PAINT = 6;
    private static final int PEN = 1;
    private static final int SAVE = 4;
    private static final String TAG = "DrawActivity";
    private static final int ZOOM = 7;
    public static DrawActivity drawActivity = null;
    public static boolean ispatternClicked = false;
    public static ImageView iv;
    public static Bitmap myart;
    public static int newHeight;
    public static int newWidth;
    private final int CODE_REQUEST_PERMISSION = PointerIconCompat.TYPE_CONTEXT_MENU;
    private ImageView back;
    private ImageView choose_colortype;
    /* access modifiers changed from: private */
    public DrawerLayout dr_layout_brush;
    /* access modifiers changed from: private */
    public DrawerLayout dr_layout_color;
    /* access modifiers changed from: private */
    public View drawerViewBrush;
    /* access modifiers changed from: private */
    public View drawerViewColor;
    private ImageView eraser;
    boolean erasor_clicked;
    private HorizontalAdapter horizontalAdapter;
    private RecyclerView horizontal_recycler_view;
    /* access modifiers changed from: private */
    public FrameLayout horizontal_recycler_view_frameview;
    /* access modifiers changed from: private */
    public boolean isdraweropenedBrush = false;
    /* access modifiers changed from: private */
    public boolean isdraweropenedColor = false;
    /* access modifiers changed from: private */
    public LinearLayout leftTop;
    /* access modifiers changed from: private */
    public int listItemDefaultPos = -1;
    private ImageView mPaint;
    public MyMediaPlayer mediaPlayer;
    private MediaPlayerSoundAndMusic mediaPlayerSoundAndMusic;
    /* access modifiers changed from: private */
    public DrawingPicture myDrawView;
    private ImageView newPage;
    private ImageView pen;
    private PermissionDialogUtil permissionDialogUtil;
    private PermissionRequest permissionRequest;
    /* access modifiers changed from: private */
    public int row_index = -1;
    private ImageView save;
    /* access modifiers changed from: private */
    public SharedPreference sharedPreference;
    /* access modifiers changed from: private */
    public boolean writePermission;

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRequestedOrientation(1);
        drawActivity = this;
        initialize();
        initializeOnSizeChangedValue();
        initializeMediaPlayer();
        setContentView(R.layout.activity_draw);
        this.sharedPreference = new SharedPreference("pref_name", "pref_key");
        this.permissionRequest = new PermissionRequest(this);
        this.permissionDialogUtil = new PermissionDialogUtil();
        findByViewIds();
        setBottomColorLayout(getFillTypeDate(0));
        drawerImplementationForBrush();
        drawerImplementationForColor();
        chooseDrawingType();
        setDefaultColor();
        setupAD();
        this.erasor_clicked = false;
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

    private void initialize() {
        MyConstant.heightInPixels = DisplayManager.getScreenHeight(this);
        MyConstant.widthInPixels = DisplayManager.getScreenWidth(this);
        double d = (double) MyConstant.heightInPixels;
        double d2 = (double) MyConstant.widthInPixels;
        Double.isNaN(d);
        Double.isNaN(d2);
        MyConstant.screenRatio = d / d2;
        MyConstant.erase = false;
        MyConstant.SELECTED_TOOL = -1;
        this.writePermission = false;
        ispatternClicked = false;
    }

    private void initializeMediaPlayer() {
        MyMediaPlayer myMediaPlayer = new MyMediaPlayer(this);
        this.mediaPlayer = myMediaPlayer;
        myMediaPlayer.playSelectArtRandomSound();
        MediaPlayerSoundAndMusic mediaPlayerSoundAndMusic2 = new MediaPlayerSoundAndMusic();
        this.mediaPlayerSoundAndMusic = mediaPlayerSoundAndMusic2;
        mediaPlayerSoundAndMusic2.instializeMusic(this, R.raw.welcome);
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        RemoveBackButton.hideBackButtonBar(this);
        disableColorDrawer(this.dr_layout_color);
        disableBrushDrawer(this.dr_layout_brush);
        this.mediaPlayerSoundAndMusic.startMainMusic();
        super.onResume();
    }

    public void onStop() {
        super.onStop();
        this.mediaPlayerSoundAndMusic.pauseMainMusic();
    }

    public void onPause() {
        super.onPause();
        this.mediaPlayerSoundAndMusic.pauseMainMusic();
    }

    private void initializeOnSizeChangedValue() {
        MyConstant.onSizeCalled = 0;
    }

    public static DrawActivity getDrawActivity() {
        return drawActivity;
    }

    public void insertBitmap() {
        if (MyConstant.selectedImageFromBitmap > -1 && MyConstant.fromGridActivityColoringBook) {
            MyConstant.fromGridActivityColoringBook = false;
            insertKidBitmap(MyConstant.selectedImageFromBitmap);
        }
    }

    private void chooseDrawingType() {
        if (MyConstant.COLORING_BOOK_ID == 0) {
            MyConstant.selectedBitmapIds = MyConstant.bitmapIds;
        } else {
            MyConstant.selectedBitmapIds = MyConstant.bitmapHardIds;
        }
    }

    private void setBottomColorLayout(List<Data> list) {
        this.horizontalAdapter = new HorizontalAdapter(list, getApplication());
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this, 0, true);
        this.horizontal_recycler_view.setLayoutManager(linearLayoutManager);
        this.horizontal_recycler_view.setAdapter(this.horizontalAdapter);
        linearLayoutManager.setStackFromEnd(true);
    }

    private void findByViewIds() {
        this.horizontal_recycler_view = (RecyclerView) findViewById(R.id.horizontal_recycler_view);
        this.horizontal_recycler_view_frameview = (FrameLayout) findViewById(R.id.horizontal_recycler_view_frameview);
        this.leftTop = (LinearLayout) findViewById(R.id.leftTop);
        this.myDrawView = (DrawingPicture) findViewById(R.id.draw);
        this.pen = (ImageView) findViewById(R.id.pen);
        this.choose_colortype = (ImageView) findViewById(R.id.choose_colortype);
        this.back = (ImageView) findViewById(R.id.back);
        this.eraser = (ImageView) findViewById(R.id.eraser);
        this.save = (ImageView) findViewById(R.id.save);
        this.newPage = (ImageView) findViewById(R.id.newPage);
        this.mPaint = (ImageView) findViewById(R.id.mPaint);
        iv = (ImageView) findViewById(R.id.iv);
        this.pen.setOnClickListener(this);
        this.eraser.setOnClickListener(this);
        this.save.setOnClickListener(this);
        this.back.setOnClickListener(this);
        this.newPage.setOnClickListener(this);
        this.mPaint.setOnClickListener(this);
        this.choose_colortype.setOnClickListener(this);
        this.back.setOnClickListener(this);
    }

    /* access modifiers changed from: private */
    public void animateClick(View view) {
        view.startAnimation(AnimationUtils.loadAnimation(this, R.anim.pop_in_low));
    }

    public void onClick(View view) {
        animateClick(view);
        this.mediaPlayer.playSound(R.raw.click);
        switch (view.getId()) {
            case R.id.back /*2131230829*/:
                if (AdManager.ads == null) {
                    savePageDialogOnBackPressed();
                    closeAllDrawer();
                    return;
                }
                else {
                    AdManager.ads.showInter();
                    savePageDialogOnBackPressed();
                    closeAllDrawer();
                    return;
                }

            case R.id.choose_colortype /*2131230887*/:
                enableColorDrawer(this.dr_layout_color);
                if (!this.isdraweropenedColor) {
                    this.dr_layout_color.openDrawer(this.drawerViewColor);
                    this.isdraweropenedColor = true;
                    return;
                }
                this.dr_layout_color.closeDrawer(this.drawerViewColor);
                this.isdraweropenedColor = false;
                return;
            case R.id.eraser /*2131230954*/:
                menuSelectedClick(3);
                MyConstant.SELECTED_TOOL = 2;
                MyConstant.strokeWidth = MyConstant.eraseWidth;
                MyConstant.erase = true;
                closeAllDrawer();
                this.erasor_clicked = true;
                return;
            case R.id.mPaint /*2131231099*/:
                menuSelectedClick(6);
                MyConstant.SELECTED_TOOL = 0;
                MyConstant.strokeWidth = 0;
                MyConstant.erase = false;
                closeAllDrawer();
                MyConstant.TYPE_FILL = 0;
                return;
            case R.id.newPage /*2131231113*/:
                menuSelectedClick(5);
                DrawingPicture.drawCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
                this.myDrawView.setKidsImage();
                closeAllDrawer();
                return;
            case R.id.pen /*2131231132*/:
                MyConstant.SELECTED_TOOL = 1;
                MyConstant.erase = false;
                menuSelectedClick(1);
                enableBrushDrawer(this.dr_layout_brush);
                if (!this.isdraweropenedBrush) {
                    this.dr_layout_brush.openDrawer(this.drawerViewBrush);
                    this.isdraweropenedBrush = true;
                } else {
                    this.dr_layout_brush.closeDrawer(this.drawerViewBrush);
                    this.isdraweropenedBrush = false;
                }
                if (this.erasor_clicked) {
                    refreshData(getFillTypeDate(MyConstant.TYPE_FILL));
                    this.erasor_clicked = false;
                    return;
                }
                return;
            case R.id.save /*2131231157*/:
                if (AdManager.ads == null) {
                    menuSelectedClick(4);
                    savePageDialog();
                    closeAllDrawer();
                    return;
                }
                else {
                    AdManager.ads.showReward();
                    menuSelectedClick(4);
                    savePageDialog();
                    closeAllDrawer();
                    return;
                }

            default:
                return;
        }
    }

    private void closeAllDrawer() {
        this.dr_layout_color.closeDrawer(this.drawerViewColor);
        this.dr_layout_brush.closeDrawer(this.drawerViewBrush);
        this.isdraweropenedColor = false;
        this.isdraweropenedBrush = false;
    }

    private List<Data> getFillTypeDate(int i) {
        if (i == 0) {
            return setBottomColorsList();
        }
        if (i == 1) {
            return setBottomPatternList();
        }
        if (i != 2) {
            return setBottomColorsList();
        }
        return setBottomGlitterList();
    }

    public List<Data> setBottomColorsList() {
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        arrayList.add(new Data(1, R.drawable.c10_white, "Image 2", R.color.color25));
        arrayList.add(new Data(2, R.drawable.c9_grey2, "Image 1", R.color.color24));
        arrayList.add(new Data(3, R.drawable.c8_brown2, "Image 2", R.color.color23));
        arrayList.add(new Data(4, R.drawable.c8_brown1, "Image 1", R.color.color22));
        arrayList.add(new Data(6, R.drawable.c7_pink3, "Image 3", R.color.color21));
        arrayList.add(new Data(7, R.drawable.c7_pink2, "Image 2", R.color.color20));
        arrayList.add(new Data(8, R.drawable.c7_pink1, "Image 1", R.color.color19));
        arrayList.add(new Data(9, R.drawable.c6_purple3, "Image 3", R.color.color18));
        arrayList.add(new Data(10, R.drawable.c6_purple2, "Image 2", R.color.color17));
        arrayList.add(new Data(11, R.drawable.c6_purple1, "Image 1", R.color.color16));
        arrayList.add(new Data(12, R.drawable.c5_blue4, "Image 3", R.color.color15));
        arrayList.add(new Data(13, R.drawable.c5_blue3, "Image 2", R.color.color14));
        arrayList.add(new Data(14, R.drawable.c5_blue2, "Image 1", R.color.color13));
        arrayList.add(new Data(15, R.drawable.c5_blue1, "Image 3", R.color.color12));
        arrayList.add(new Data(17, R.drawable.c4_green4, "Image 2", R.color.color11));
        arrayList.add(new Data(18, R.drawable.c4_green3, "Image 1", R.color.color10));
        arrayList.add(new Data(19, R.drawable.c4_green2, "Image 3", R.color.color9));
        arrayList.add(new Data(20, R.drawable.c4_green1, "Image 2", R.color.color8));
        arrayList.add(new Data(22, R.drawable.c3_yellow2, "Image 1", R.color.color7));
        arrayList.add(new Data(23, R.drawable.c3_yellow1, "Image 3", R.color.color6));
        arrayList.add(new Data(25, R.drawable.c2_orange2, "Image 2", R.color.color5));
        arrayList.add(new Data(26, R.drawable.c2_orange1, "Image 1", R.color.color4));
        arrayList.add(new Data(27, R.drawable.c1_red3, "Image 3", R.color.color3));
        arrayList.add(new Data(28, R.drawable.c1_red2, "Image 2", R.color.color2));
        return arrayList;
    }

    public List<Data> setBottomPatternList() {
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        arrayList.add(new Data(1, R.drawable.pat_1, "patt_1", R.color.color25));
        arrayList.add(new Data(2, R.drawable.pat_2, "patt_2", R.color.color24));
        arrayList.add(new Data(3, R.drawable.pat_3, "patt_3", R.color.color23));
        arrayList.add(new Data(4, R.drawable.pat_4, "patt_4", R.color.color22));
        arrayList.add(new Data(5, R.drawable.pat_5, "patt_5", R.color.color21));
        arrayList.add(new Data(6, R.drawable.pat_6, "patt_6", R.color.color20));
        arrayList.add(new Data(7, R.drawable.pat_7, "patt_7", R.color.color19));
        arrayList.add(new Data(8, R.drawable.pat_8, "patt_8", R.color.color18));
        arrayList.add(new Data(9, R.drawable.pat_9, "patt_9", R.color.color17));
        arrayList.add(new Data(10, R.drawable.pat_10, "patt_10", R.color.color16));
        arrayList.add(new Data(11, R.drawable.pat_11, "patt_11", R.color.color15));
        arrayList.add(new Data(12, R.drawable.pat_12, "patt_12", R.color.color14));
        arrayList.add(new Data(13, R.drawable.pat_13, "patt_13", R.color.color13));
        arrayList.add(new Data(14, R.drawable.pat_14, "patt_14", R.color.color12));
        arrayList.add(new Data(15, R.drawable.pat_15, "patt_15", R.color.color11));
        arrayList.add(new Data(16, R.drawable.pat_16, "patt_16", R.color.color10));
        arrayList.add(new Data(17, R.drawable.pat_17, "patt_17", R.color.color9));
        arrayList.add(new Data(18, R.drawable.pat_18, "patt_18", R.color.color9));
        return arrayList;
    }

    public List<Data> setBottomGlitterList() {
        ArrayList arrayList = new ArrayList();
        arrayList.clear();
        arrayList.add(new Data(1, R.drawable.git_1, "g_1", R.color.color25));
        arrayList.add(new Data(2, R.drawable.git_2, "g_2", R.color.color24));
        arrayList.add(new Data(3, R.drawable.git_3, "g_3", R.color.color23));
        arrayList.add(new Data(4, R.drawable.git_4, "g_4", R.color.color22));
        arrayList.add(new Data(5, R.drawable.git_5, "g_5", R.color.color21));
        arrayList.add(new Data(6, R.drawable.git_6, "g_6", R.color.color20));
        arrayList.add(new Data(7, R.drawable.git_7, "g_7", R.color.color19));
        arrayList.add(new Data(8, R.drawable.git_8, "g_8", R.color.color18));
        arrayList.add(new Data(9, R.drawable.git_9, "g_9", R.color.color17));
        arrayList.add(new Data(10, R.drawable.git_10, "g_10", R.color.color16));
        arrayList.add(new Data(11, R.drawable.git_11, "g_11", R.color.color15));
        arrayList.add(new Data(12, R.drawable.git_12, "g_12", R.color.color14));
        return arrayList;
    }

    private void drawerImplementationForBrush() {
        this.dr_layout_brush = (DrawerLayout) findViewById(R.id.dr_layout_brush);
        this.drawerViewBrush = findViewById(R.id.drawer_brush);
        this.dr_layout_brush.setOnTouchListener(new View.OnTouchListener() {
            public boolean onTouch(View view, MotionEvent motionEvent) {
                DrawActivity.this.dr_layout_color.closeDrawer(DrawActivity.this.drawerViewColor);
                DrawActivity.this.dr_layout_brush.closeDrawer(DrawActivity.this.drawerViewBrush);
                boolean unused = DrawActivity.this.isdraweropenedColor = false;
                boolean unused2 = DrawActivity.this.isdraweropenedBrush = false;
                return true;
            }
        });
        View findViewById = findViewById(R.id.ivBrushSize1);
        View findViewById2 = findViewById(R.id.ivBrushSize2);
        View findViewById3 = findViewById(R.id.ivBrushSize3);
        this.dr_layout_brush.closeDrawer(this.drawerViewBrush);
        this.isdraweropenedBrush = false;
        findViewById.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                DrawActivity drawActivity = DrawActivity.this;
                drawActivity.setBrushClick(drawActivity.dr_layout_brush, DrawActivity.this.drawerViewBrush, 20);
            }
        });
        findViewById2.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                DrawActivity drawActivity = DrawActivity.this;
                drawActivity.setBrushClick(drawActivity.dr_layout_brush, DrawActivity.this.drawerViewBrush, 30);
            }
        });
        findViewById3.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                DrawActivity drawActivity = DrawActivity.this;
                drawActivity.setBrushClick(drawActivity.dr_layout_brush, DrawActivity.this.drawerViewBrush, 40);
            }
        });
        this.dr_layout_brush.addDrawerListener(new ActionBarDrawerToggle(this, this.dr_layout_brush, new Toolbar(this), R.string.app_name, R.string.black_bat) {
            public void onDrawerOpened(View view) {
                super.onDrawerOpened(view);
                DrawActivity.this.mediaPlayer.playSound(R.raw.drawer);
                DrawActivity drawActivity = DrawActivity.this;
                drawActivity.enableBrushDrawer(drawActivity.dr_layout_brush);
            }

            public void onDrawerClosed(View view) {
                super.onDrawerClosed(view);
                DrawActivity.this.mediaPlayer.playSound(R.raw.drawer_close);
                DrawActivity drawActivity = DrawActivity.this;
                drawActivity.disableBrushDrawer(drawActivity.dr_layout_brush);
            }
        });
    }

    /* access modifiers changed from: private */
    public void setBrushClick(DrawerLayout drawerLayout, View view, int i) {
        MyConstant.SELECTED_TOOL = 1;
        drawerLayout.closeDrawer(view);
        this.mediaPlayer.playSound(R.raw.select);
        this.isdraweropenedBrush = false;
        MyConstant.BRUSH_SIZE = i;
        MyConstant.erase = false;
    }

    /* access modifiers changed from: private */
    public void disableBrushDrawer(DrawerLayout drawerLayout) {
        drawerLayout.setVisibility(8);
        drawerLayout.setFocusable(false);
        drawerLayout.setClickable(false);
        drawerLayout.setEnabled(false);
    }

    /* access modifiers changed from: private */
    public void enableBrushDrawer(DrawerLayout drawerLayout) {
        drawerLayout.setVisibility(0);
        drawerLayout.setFocusable(true);
        drawerLayout.setClickable(true);
        drawerLayout.setEnabled(true);
    }

    private void drawerImplementationForColor() {
        this.dr_layout_color = (DrawerLayout) findViewById(R.id.dr_layout_color);
        this.drawerViewColor = findViewById(R.id.drawer_color);
        this.dr_layout_color.setOnTouchListener(new View.OnTouchListener() {
            public boolean onTouch(View view, MotionEvent motionEvent) {
                DrawActivity.this.dr_layout_brush.closeDrawer(DrawActivity.this.drawerViewBrush);
                DrawActivity.this.dr_layout_color.closeDrawer(DrawActivity.this.drawerViewColor);
                boolean unused = DrawActivity.this.isdraweropenedBrush = false;
                boolean unused2 = DrawActivity.this.isdraweropenedColor = false;
                return true;
            }
        });
        View findViewById = findViewById(R.id.ivColorSize1);
        View findViewById2 = findViewById(R.id.ivColorSize2);
        View findViewById3 = findViewById(R.id.ivColorSize3);
        this.dr_layout_color.closeDrawer(this.drawerViewColor);
        this.isdraweropenedColor = false;
        findViewById.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                DrawActivity drawActivity = DrawActivity.this;
                drawActivity.setFillType(drawActivity.dr_layout_color, DrawActivity.this.drawerViewColor, 0, false);
                MyConstant.TYPE_FILL = 0;
            }
        });
        findViewById2.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                DrawActivity drawActivity = DrawActivity.this;
                drawActivity.setFillType(drawActivity.dr_layout_color, DrawActivity.this.drawerViewColor, 1, true);
                MyConstant.TYPE_FILL = 1;
            }
        });
        findViewById3.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                DrawActivity drawActivity = DrawActivity.this;
                drawActivity.setFillType(drawActivity.dr_layout_color, DrawActivity.this.drawerViewColor, 2, true);
                MyConstant.TYPE_FILL = 2;
            }
        });
        this.dr_layout_color.addDrawerListener(new ActionBarDrawerToggle(this, this.dr_layout_color, new Toolbar(this), R.string.app_name, R.string.black_bat) {
            public void onDrawerOpened(View view) {
                super.onDrawerOpened(view);
                DrawActivity.this.mediaPlayer.playSound(R.raw.drawer);
                DrawActivity drawActivity = DrawActivity.this;
                drawActivity.enableColorDrawer(drawActivity.dr_layout_color);
            }

            public void onDrawerClosed(View view) {
                super.onDrawerClosed(view);
                DrawActivity.this.mediaPlayer.playSound(R.raw.drawer_close);
                DrawActivity drawActivity = DrawActivity.this;
                drawActivity.disableColorDrawer(drawActivity.dr_layout_color);
            }
        });
    }

    /* access modifiers changed from: private */
    public void setFillType(DrawerLayout drawerLayout, View view, int i, boolean z) {
        ispatternClicked = false;
        drawerLayout.closeDrawer(view);
        MyConstant.TYPE_FILL = i;
        this.isdraweropenedColor = false;
        ispatternClicked = z;
        refreshData(getFillTypeDate(MyConstant.TYPE_FILL));
        isBrushSelected();
    }

    private void isBrushSelected() {
        if (MyConstant.TYPE_FILL == 1 || MyConstant.TYPE_FILL == 2) {
            this.pen.setImageResource(R.drawable.menu1pencil_sel);
            this.eraser.setImageResource(R.drawable.menu4eraser);
            this.mPaint.setImageResource(R.drawable.menu3bucket);
        }
    }

    private void refreshData(List<Data> list) {
        HorizontalAdapter horizontalAdapter2 = new HorizontalAdapter(list, getApplication());
        this.horizontalAdapter = horizontalAdapter2;
        this.horizontal_recycler_view.setAdapter(horizontalAdapter2);
        int itemCount = this.horizontalAdapter.getItemCount() - 1;
        this.listItemDefaultPos = itemCount;
        this.row_index = itemCount;
        this.horizontalAdapter.notifyDataSetChanged();
    }

    /* access modifiers changed from: private */
    public void disableColorDrawer(DrawerLayout drawerLayout) {
        drawerLayout.setVisibility(8);
        drawerLayout.setFocusable(false);
        drawerLayout.setClickable(false);
        drawerLayout.setEnabled(false);
    }

    /* access modifiers changed from: private */
    public void enableColorDrawer(DrawerLayout drawerLayout) {
        drawerLayout.setVisibility(0);
        drawerLayout.setFocusable(true);
        drawerLayout.setClickable(true);
        drawerLayout.setEnabled(true);
    }

    public class HorizontalAdapter extends RecyclerView.Adapter<HorizontalAdapter.MyViewHolder> {
        Context context;
        List<Data> horizontalList;

        public HorizontalAdapter(List<Data> list, Application application) {
            Collections.emptyList();
            this.horizontalList = list;
            this.context = application;
        }

        public class MyViewHolder extends RecyclerView.ViewHolder {
            ImageView imageView;
            ImageView imageviewTick;

            public MyViewHolder(View view) {
                super(view);
                this.imageView = (ImageView) view.findViewById(R.id.imageview);
                this.imageviewTick = (ImageView) view.findViewById(R.id.imageviewTick);
            }
        }

        public MyViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new MyViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.vertical_menu, viewGroup, false));
        }

        public void onBindViewHolder(MyViewHolder myViewHolder, final int i) {
            myViewHolder.imageView.setImageResource(this.horizontalList.get(i).imageId);
            myViewHolder.imageView.setOnClickListener(new View.OnClickListener() {
                public void onClick(View view) {
                    DrawActivity.this.erasor_clicked = false;
                    DrawActivity.this.animateClick(view);
                    DrawActivity.this.mediaPlayer.playSound(R.raw.click);
                    DrawActivity.this.brushSelectedOnClickButton();
                    int unused = DrawActivity.this.row_index = i;
                    HorizontalAdapter.this.notifyDataSetChanged();
                    if (DrawActivity.ispatternClicked) {
                        DrawActivity.this.myDrawView.setPattern(HorizontalAdapter.this.horizontalList.get(i).getTxt());
                        return;
                    }
                    MyConstant.DRAW_COLOR = ContextCompat.getColor(HorizontalAdapter.this.context, HorizontalAdapter.this.horizontalList.get(i).getColorId());
                    DrawActivity.this.myDrawView.setPathColor(MyConstant.DRAW_COLOR);
                    DrawActivity.this.horizontal_recycler_view_frameview.setBackgroundColor(MyConstant.DRAW_COLOR);
                    DrawActivity.this.leftTop.setBackgroundColor(MyConstant.DRAW_COLOR);
                }
            });
            isDefaultPosition(DrawActivity.this.row_index);
            setSelectedColorTick(myViewHolder, i);
        }

        private void isDefaultPosition(int i) {
            if (i == DrawActivity.this.listItemDefaultPos) {
                DrawActivity.this.brushSelectedOnClickButton();
                if (MyConstant.erase) {
                    DrawActivity.this.turnEraserToBrush();
                }
                if (DrawActivity.ispatternClicked) {
                    DrawActivity.this.myDrawView.setPattern(this.horizontalList.get(i).getTxt());
                    return;
                }
                MyConstant.DRAW_COLOR = ContextCompat.getColor(this.context, this.horizontalList.get(i).getColorId());
                DrawActivity.this.myDrawView.setPathColor(MyConstant.DRAW_COLOR);
                DrawActivity.this.horizontal_recycler_view_frameview.setBackgroundColor(MyConstant.DRAW_COLOR);
                DrawActivity.this.leftTop.setBackgroundColor(MyConstant.DRAW_COLOR);
            }
        }

        private void setSelectedColorTick(MyViewHolder myViewHolder, int i) {
            if (DrawActivity.this.listItemDefaultPos != -1) {
                if (DrawActivity.this.row_index == DrawActivity.this.listItemDefaultPos) {
                    myViewHolder.imageviewTick.setVisibility(0);
                    int unused = DrawActivity.this.listItemDefaultPos = -1;
                    return;
                }
                myViewHolder.imageviewTick.setVisibility(4);
            } else if (DrawActivity.this.row_index == i) {
                myViewHolder.imageviewTick.setVisibility(0);
            } else {
                myViewHolder.imageviewTick.setVisibility(4);
            }
        }

        public int getItemCount() {
            return this.horizontalList.size();
        }
    }

    /* access modifiers changed from: private */
    public void brushSelectedOnClickButton() {
        if (MyConstant.SELECTED_TOOL == 2) {
            menuSelectedClick(1);
            MyConstant.SELECTED_TOOL = 1;
            MyConstant.strokeWidth = MyConstant.BRUSH_SIZE;
            MyConstant.erase = false;
        }
        if (MyConstant.SELECTED_TOOL == 0 && ispatternClicked) {
            menuSelectedClick(1);
            MyConstant.SELECTED_TOOL = 1;
            MyConstant.strokeWidth = MyConstant.BRUSH_SIZE;
            MyConstant.erase = false;
        }
    }

    public void insertKidBitmap(int i) {
        try {
            int intValue = MyConstant.selectedBitmapIds[i].intValue();
            this.myDrawView.kidBitmap = BitmapFactory.decodeResource(getResources(), intValue);
            double d = (double) MyConstant.drawHeight;
            double height = (double) this.myDrawView.kidBitmap.getHeight();
            Double.isNaN(d);
            Double.isNaN(height);
            double d2 = d / height;
            double d3 = (double) MyConstant.drawWidth;
            double width = (double) this.myDrawView.kidBitmap.getWidth();
            Double.isNaN(d3);
            Double.isNaN(width);
            double d4 = d3 / width;
            double width2 = (double) this.myDrawView.kidBitmap.getWidth();
            Double.isNaN(width2);
            newWidth = (int) (width2 * d4);
            double height2 = (double) this.myDrawView.kidBitmap.getHeight();
            Double.isNaN(height2);
            int i2 = (int) (height2 * d2);
            newHeight = i2;
            if (i2 > 0 && newWidth > 0) {
                DrawingPicture drawingPicture = this.myDrawView;
                drawingPicture.kidBitmap = Bitmap.createScaledBitmap(drawingPicture.kidBitmap, newWidth, newHeight, true);
                this.myDrawView.setKidsImage();
                if (MyConstant.selectedTool == -1) {
                    MyConstant.selectedTool = 1;
                }
            }
            MyConstant.SELECTED_TOOL = 0;
            menuSelectedClick(6);
            MyConstant.strokeWidth = 0;
            MyConstant.erase = false;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void setDefaultColor() {
        MyConstant.DRAW_COLOR = ContextCompat.getColor(this, R.color.color2);
        this.horizontal_recycler_view_frameview.setBackgroundColor(MyConstant.DRAW_COLOR);
        this.leftTop.setBackgroundColor(MyConstant.DRAW_COLOR);
        turnEraserToBrush();
        this.row_index = 27;
        this.horizontalAdapter.notifyDataSetChanged();
    }

    public void turnEraserToBrush() {
        menuSelectedClick(1);
        MyConstant.SELECTED_TOOL = 1;
        MyConstant.strokeWidth = MyConstant.BRUSH_SIZE;
        MyConstant.erase = false;
    }

    public void onDestroy() {
        super.onDestroy();
        if (DrawingPicture.canvasBitmap != null) {
            DrawingPicture.canvasBitmap.recycle();
            DrawingPicture.canvasBitmap = null;
        }
        if (this.myDrawView.kidBitmap != null) {
            this.myDrawView.kidBitmap.recycle();
            this.myDrawView.kidBitmap = null;
        }
    }

    private void menuSelectedClick(int i) {
        if (i == 1) {
            this.pen.setImageResource(R.drawable.menu1pencil_sel);
            this.eraser.setImageResource(R.drawable.menu4eraser);
            this.mPaint.setImageResource(R.drawable.menu3bucket);
        } else if (i == 2) {
            this.pen.setImageResource(R.drawable.menu1pencil);
            this.eraser.setImageResource(R.drawable.menu4eraser);
            this.mPaint.setImageResource(R.drawable.menu3bucket);
        } else if (i == 3) {
            this.pen.setImageResource(R.drawable.menu1pencil);
            this.eraser.setImageResource(R.drawable.menu4eraser_sel);
            this.mPaint.setImageResource(R.drawable.menu3bucket);
        } else if (i == 6) {
            this.pen.setImageResource(R.drawable.menu1pencil);
            this.eraser.setImageResource(R.drawable.menu4eraser);
            this.mPaint.setImageResource(R.drawable.menu3bucket_sel);
            ispatternClicked = false;
            refreshData(setBottomColorsList());
        } else if (i == 7) {
            this.pen.setImageResource(R.drawable.menu1pencil);
            this.eraser.setImageResource(R.drawable.menu4eraser);
            this.mPaint.setImageResource(R.drawable.menu3bucket);
        }
    }

    /* access modifiers changed from: private */
    public void finishActivityNoSave() {
        MyConstant.isBackFromDrawActivity = true;
        this.mediaPlayer.StopMp();
        this.mediaPlayer.playSound(R.raw.click);
        finish();
        startActivity(new Intent(this, GridActivityColoringBook.class));
        overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_left);

    }

    /* access modifiers changed from: private */
    public void saveBitmapOnBackPressed() {
        requestPermissionWrite();
        if (this.writePermission) {
            this.myDrawView.setDrawingCacheEnabled(true);
            try {
                CapturePhotoUtils.insertImage(this, getContentResolver(), this.myDrawView.getDrawingCache(), "drawing", "storage");
                this.mediaPlayer.playSound(R.raw.camera_click);
                myart = this.myDrawView.getDrawingCache();
            } catch (Exception unused) {
            }
            finishActivity();
        }
    }

    private void finishActivity() {
        if (CapturePhotoUtils.file.getAbsolutePath() != null) {
            MyConstant.isBackFromDrawActivity = true;
            this.mediaPlayer.StopMp();
            this.mediaPlayer.playSound(R.raw.click);
            Intent intent = new Intent(this, ShareUrArt.class);
            intent.putExtra("BitmapImage", CapturePhotoUtils.file.getAbsolutePath());
            startActivity(intent);
            overridePendingTransition(R.anim.slide_in_left, R.anim.slide_out_left);
            return;
        }
        finishActivityNoSave();
    }

    public void createNewPageDialog(int i) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(R.string.new_page_question).setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialogInterface, int i) {
            }
        }).setNeutralButton(R.string.no, new paintClass2(i)).setPositiveButton(R.string.yes, new paintClass1(i));
        builder.create().show();
    }

    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            RemoveBackButton.hideBackButtonBar(this);
        }
    }

    public void savePageDialogOnBackPressed() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(R.string.store_picture_title).setNegativeButton(R.string.no, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialogInterface, int i) {
                DrawActivity.this.finishActivityNoSave();
            }
        }).setPositiveButton(R.string.yes, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialogInterface, int i) {
                DrawActivity.this.saveBitmapOnBackPressed();
            }
        });
        builder.create().show();
    }

    public void savePageDialog() {
        try {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle(R.string.store_picture_title).setNegativeButton(R.string.no, new DialogInterface.OnClickListener() {
                public void onClick(DialogInterface dialogInterface, int i) {
                    DrawActivity.this.mediaPlayer.playClickSound();
                }
            }).setPositiveButton(R.string.yes, new DialogInterface.OnClickListener() {
                public void onClick(DialogInterface dialogInterface, int i) {
                    DrawActivity.this.mediaPlayer.playClickSound();
                    DrawActivity.this.saveBitmap();
                }
            });
            builder.create().show();
        } catch (Exception unused) {
        }
    }

    /* access modifiers changed from: private */
    public void saveBitmap() {
        requestPermissionWrite();
        if (this.writePermission) {
            this.myDrawView.setDrawingCacheEnabled(true);
            try {
                CapturePhotoUtils.insertImage(this, getContentResolver(), this.myDrawView.getDrawingCache(), "drawing", "storage");
                this.mediaPlayer.playSound(R.raw.camera_click);
            } catch (Exception unused) {
            }
            this.myDrawView.destroyDrawingCache();
        }
    }

    public void requestPermissionWrite() {
        this.permissionRequest.requestPermissionWrite(new OnPermissionListener() {
            public void onUpperVersionPermission(String[] strArr) {
                Log.v(DrawActivity.TAG, "Permission is granted");
                boolean unused = DrawActivity.this.writePermission = true;
            }

            public void onPermissionDialog(String[] strArr) {
                if (DrawActivity.this.sharedPreference.getStoragePermissionNever(DrawActivity.this)) {
                    DrawActivity.this.ShowDialogPermissions(2);
                } else {
                    ActivityCompat.requestPermissions(DrawActivity.this, strArr, PointerIconCompat.TYPE_CONTEXT_MENU);
                }
            }

            public void onLowerVersionPermission(String[] strArr) {
                boolean unused = DrawActivity.this.writePermission = true;
                ActivityCompat.requestPermissions(DrawActivity.this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, PointerIconCompat.TYPE_CONTEXT_MENU);
                Log.v(DrawActivity.TAG, "Permission is granted");
            }
        });
    }

    /* access modifiers changed from: private */
    public void ShowDialogPermissions(int i) {
        this.permissionDialogUtil.openDialogToSAvePhoto(createViewPermissionDialog(), this, i, new PermissionDialogListener() {
            public void privacyPolicy() {
                DrawActivity.this.mediaPlayer.playClickSound();
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse("http://gunjanappstudios.com/privacy-policy/"));
                DrawActivity.this.startActivity(intent);
            }

            public void onClose() {
                DrawActivity.this.mediaPlayer.playClickSound();
                DrawActivity.this.sharedPreference.saveStoragePermissionNever(DrawActivity.this, true);
            }

            public void retryClick() {
                DrawActivity.this.mediaPlayer.playClickSound();
                DrawActivity drawActivity = DrawActivity.this;
                Toast.makeText(drawActivity, drawActivity.getString(R.string.longpress), 0).show();
            }

            public void retryLongClick() {
                if (DrawActivity.this.sharedPreference.getStoragePermissionNever(DrawActivity.this)) {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.fromParts("package", DrawActivity.this.getPackageName(), (String) null));
                    DrawActivity.this.startActivityForResult(intent, 1111);
                    return;
                }
                ActivityCompat.requestPermissions(DrawActivity.this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, PointerIconCompat.TYPE_CONTEXT_MENU);
            }
        });
    }

    private View createViewPermissionDialog() {
        return LayoutInflater.from(this).inflate(R.layout.permission_dialog, (ViewGroup) null);
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (i == 1001) {
            int length = strArr.length;
            for (int i2 = 0; i2 < length; i2++) {
                String str = strArr[i2];
                if (iArr[i2] == -1) {
                    if (!(Build.VERSION.SDK_INT >= 23 ? shouldShowRequestPermissionRationale(str) : false)) {
                        this.sharedPreference.saveStoragePermissionNever(this, true);
                    }
                }
            }
        }
    }

    public void onBackPressed() {
        savePageDialogOnBackPressed();
    }

    class paintClass1 implements DialogInterface.OnClickListener {
        final int val$kidBitmap;

        paintClass1(int i) {
            this.val$kidBitmap = i;
        }

        public void onClick(DialogInterface dialogInterface, int i) {
            DrawActivity.this.saveBitmap();
            int i2 = this.val$kidBitmap;
            if (i2 >= 0) {
                DrawActivity.this.insertKidBitmap(i2);
            } else {
                DrawActivity.this.myDrawView.startNew();
            }
        }
    }

    class paintClass2 implements DialogInterface.OnClickListener {
        final int val$kidBitmap;

        paintClass2(int i) {
            this.val$kidBitmap = i;
        }

        public void onClick(DialogInterface dialogInterface, int i) {
            int i2 = this.val$kidBitmap;
            if (i2 >= 0) {
                DrawActivity.this.insertKidBitmap(i2);
            } else {
                DrawActivity.this.myDrawView.startNew();
            }
        }
    }
}
