package com.kids.colorandshapesBenTen.util;

import android.content.Context;
import android.os.Build;
import androidx.core.content.ContextCompat;

public class PermissionRequest {
    private Context context;
    private OnPermissionListener permissionListener;

    public PermissionRequest(Context context2) {
        this.context = context2;
    }

    public void requestPermissionWrite(OnPermissionListener onPermissionListener) {
        this.permissionListener = onPermissionListener;
        String[] permissions = permissions();
        if (Build.VERSION.SDK_INT < 23) {
            onPermissionListener.onLowerVersionPermission(permissions);
        } else if (checkPermissionGranted()) {
            onPermissionListener.onUpperVersionPermission(permissions);
        } else {
            onPermissionListener.onPermissionDialog(permissions);
        }
    }

    public String[] permissions() {
        if (Build.VERSION.SDK_INT >= 33) {
            return new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"};
        }
        return new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"};
    }

    private boolean checkPermissionGranted() {
        for (String hasPermission : permissions()) {
            if (!hasPermission(hasPermission)) {
                return false;
            }
        }
        return true;
    }

    private boolean hasPermission(String str) {
        return ContextCompat.checkSelfPermission(this.context, str) == 0;
    }
}
