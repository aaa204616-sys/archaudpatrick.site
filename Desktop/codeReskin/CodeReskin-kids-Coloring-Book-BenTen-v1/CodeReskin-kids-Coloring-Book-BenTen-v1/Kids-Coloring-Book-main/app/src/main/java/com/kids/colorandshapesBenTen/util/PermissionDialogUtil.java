package com.kids.colorandshapesBenTen.util;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.kids.colorandshapesBenTen.R;
import com.kids.colorandshapesBenTen.tools.DisplayManager;

public class PermissionDialogUtil {
    public void openDialogToSAvePhoto(View view, Context context, int i, final PermissionDialogListener permissionDialogListener) {
        final Dialog alertDialog = getAlertDialog(view, context);
        Activity activity = (Activity) context;
        int screenHeight = DisplayManager.getScreenHeight(activity);
        int screenWidth = DisplayManager.getScreenWidth(activity);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.height = screenHeight - (screenHeight / 3);
        layoutParams.width = screenWidth - (screenWidth / 7);
        layoutParams.gravity = 17;
        ((LinearLayout) alertDialog.findViewById(R.id.parent)).setLayoutParams(layoutParams);
        alertDialog.setCancelable(false);
        TextView textView = (TextView) view.findViewById(R.id.msg);
        Button button = (Button) view.findViewById(R.id.dialogbtn_retry);
        view.findViewById(R.id.lay_tnc).setVisibility(8);
        view.findViewById(R.id.lay_permissions).setVisibility(0);
        button.setText(context.getString(R.string.next));
        if (i == 1) {
            textView.setText(context.getString(R.string.msg_save_coloring_pages));
        } else if (i == 2) {
            textView.setText(context.getString(R.string.msg_save_coloring_pages2));
            button.setVisibility(0);
        }
        if (Build.VERSION.SDK_INT >= 33) {
            textView.setText(context.getResources().getString(R.string.msg_save_coloring_pages3));
        } else {
            textView.setText(context.getResources().getString(R.string.msg_save_coloring_pages2));
        }
        view.findViewById(R.id.link1).setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                permissionDialogListener.privacyPolicy();
            }
        });
        view.findViewById(R.id.dialogbtn_close).setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                permissionDialogListener.onClose();
                PermissionDialogUtil.this.animateClick(view);
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
                    public void run() {
                        alertDialog.dismiss();
                    }
                }, 100);
            }
        });
        button.setOnClickListener(new View.OnClickListener() {
            public void onClick(View view) {
                permissionDialogListener.retryClick();
                PermissionDialogUtil.this.animateClick(view);
            }
        });
        button.setOnLongClickListener(new View.OnLongClickListener() {
            public boolean onLongClick(View view) {
                alertDialog.dismiss();
                permissionDialogListener.retryLongClick();
                return true;
            }
        });
        alertDialog.show();
    }

    private Dialog getAlertDialog(View view, Context context) {
        Dialog dialog = new Dialog(context, R.style.AlertDialogCustom);
        dialog.setContentView(view);
        return dialog;
    }

    /* access modifiers changed from: private */
    public void animateClick(View view) {
        view.startAnimation(AnimationUtils.loadAnimation(view.getContext(), R.anim.pop_in_low));
    }
}
