package com.kids.colorandshapesBenTen.util;

public interface OnPermissionListener {
    void onLowerVersionPermission(String[] strArr);

    void onPermissionDialog(String[] strArr);

    void onUpperVersionPermission(String[] strArr);
}
