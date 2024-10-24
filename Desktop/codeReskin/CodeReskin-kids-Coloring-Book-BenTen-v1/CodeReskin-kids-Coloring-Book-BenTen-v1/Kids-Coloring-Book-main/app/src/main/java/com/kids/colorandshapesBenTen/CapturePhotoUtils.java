package com.kids.colorandshapesBenTen;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.format.Time;
import android.util.Log;
import android.widget.Toast;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;

public class CapturePhotoUtils {
    public static File file;
    public static Uri uriToImage;
    public static Uri url;

    public static final boolean insertImage(Context context, ContentResolver contentResolver, Bitmap bitmap, String str, String str2) {
        OutputStream outputStream;
        if (!isExternalStorageWritable()) {
            return false;
        }
        createGallery("Kids ABC");
        Time time = new Time(Time.getCurrentTimezone());
        time.setToNow();
        String str3 = (time.year + time.month + 1 + time.monthDay) + "_" + time.hour + time.minute + time.second + ".jpeg";
        try {
            if (Build.VERSION.SDK_INT >= 29) {
                ContentResolver contentResolver2 = context.getContentResolver();
                ContentValues contentValues = new ContentValues();
                contentValues.put("title", str);
                contentValues.put("_display_name", str3);
                contentValues.put("description", str2);
                contentValues.put("mime_type", "image/jpeg");
                contentValues.put("relative_path", Environment.DIRECTORY_PICTURES + File.separator + "Kids ABC");
                contentValues.put("date_added", Long.valueOf(System.currentTimeMillis()));
                contentValues.put("datetaken", Long.valueOf(System.currentTimeMillis()));
                Uri insert = contentResolver2.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                outputStream = contentResolver2.openOutputStream(insert);
                url = insert;
            } else {
                String str4 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES).toString() + File.separator + "PreschoolWorksheets";
                File file2 = new File(str4);
                if (!file2.exists()) {
                    file2.mkdir();
                }
                File file3 = new File(str4, str3);
                FileOutputStream fileOutputStream = new FileOutputStream(file3);
                url = Uri.fromFile(new File(file3.getAbsolutePath()));
                outputStream = fileOutputStream;
            }
            boolean compress = bitmap.compress(Bitmap.CompressFormat.PNG, 50, outputStream);
            if (outputStream != null) {
                outputStream.flush();
                outputStream.close();
            }
            return compress;
        } catch (Exception e) {
            Log.d("PATH_CHECK", e.toString());
            Toast.makeText(context, e.toString(), 1).show();
            return false;
        }
    }

    private static boolean isExternalStorageWritable() {
        return "mounted".equals(Environment.getExternalStorageState());
    }

    private static boolean createGallery(String str) {
        File file2 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), str);
        file = file2;
        uriToImage = Uri.parse(file2.getAbsolutePath());
        PrintStream printStream = System.err;
        printStream.println("uriToImage::" + uriToImage);
        return file.exists() || file.mkdirs();
    }

    private static final Bitmap storeThumbnail(ContentResolver contentResolver, Bitmap bitmap, long j, float f, float f2, int i) {
        Matrix matrix = new Matrix();
        matrix.setScale(f / ((float) bitmap.getWidth()), f2 / ((float) bitmap.getHeight()));
        Bitmap createBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        ContentValues contentValues = new ContentValues(4);
        contentValues.put("kind", Integer.valueOf(i));
        contentValues.put("image_id", Integer.valueOf((int) j));
        contentValues.put("height", Integer.valueOf(createBitmap.getHeight()));
        contentValues.put("width", Integer.valueOf(createBitmap.getWidth()));
        try {
            OutputStream openOutputStream = contentResolver.openOutputStream(contentResolver.insert(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, contentValues));
            createBitmap.compress(Bitmap.CompressFormat.JPEG, 100, openOutputStream);
            openOutputStream.close();
            return createBitmap;
        } catch (IOException unused) {
            return null;
        }
    }
}
