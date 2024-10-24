package com.kids.colorandshapesBenTen;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import com.kids.colorandshapesBenTen.constants.MyConstant;
import java.util.LinkedList;
import java.util.Queue;

public class QueueLinearFloodFiller {
    protected int fillColor;
    protected int height;
    protected Bitmap image;
    protected boolean[] pixelsChecked;
    protected Queue<FloodFillRange> ranges;
    protected int[] startColor;
    protected int[] tolerance;
    protected int width;

    protected class FloodFillRange {
        public int endX;
        public int f4Y;
        public int startX;

        public FloodFillRange(int i, int i2, int i3) {
            this.startX = i;
            this.endX = i2;
            this.f4Y = i3;
        }
    }

    public QueueLinearFloodFiller(Bitmap bitmap) {
        System.err.println("boook :: inside first");
        this.image = null;
        this.tolerance = new int[]{0, 0, 0};
        this.width = 0;
        this.height = 0;
        this.fillColor = 0;
        this.startColor = new int[]{0, 0, 0};
        copyImage(bitmap);
    }

    public QueueLinearFloodFiller(Bitmap bitmap, int i, int i2) {
        System.err.println("boook:: inside cons");
        this.image = null;
        this.tolerance = new int[]{0, 0, 0};
        this.width = 0;
        this.height = 0;
        this.fillColor = 0;
        this.startColor = new int[]{0, 0, 0};
        this.width = MyConstant.drawWidth;
        this.height = MyConstant.drawHeight;
        setFillColor(i2);
        setTargetColor(i);
    }

    public QueueLinearFloodFiller(int i, int i2) {
        System.err.println("boook:: inside cons");
        this.image = null;
        this.tolerance = new int[]{0, 0, 0};
        this.width = 0;
        this.height = 0;
        this.fillColor = 0;
        this.startColor = new int[]{0, 0, 0};
        this.width = MyConstant.drawWidth;
        this.height = MyConstant.drawHeight;
        setFillColor(i2);
        setTargetColor(i);
    }

    public void setTargetColor(int i) {
        this.startColor[0] = Color.red(i);
        this.startColor[1] = Color.green(i);
        this.startColor[2] = Color.blue(i);
    }

    public int getFillColor() {
        return this.fillColor;
    }

    public void setFillColor(int i) {
        this.fillColor = i;
    }

    public int[] getTolerance() {
        return this.tolerance;
    }

    public void setTolerance(int[] iArr) {
        this.tolerance = iArr;
    }

    public void setTolerance(int i) {
        System.err.println("boook:: setTolerance");
        this.tolerance = new int[]{i, i, i};
    }

    public Bitmap getImage() {
        return this.image;
    }

    public void copyImage(Bitmap bitmap) {
        this.width = bitmap.getWidth();
        int height2 = bitmap.getHeight();
        this.height = height2;
        this.image = Bitmap.createBitmap(this.width, height2, Bitmap.Config.RGB_565);
        new Canvas(this.image).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        MyConstant.pixels = new int[(this.width * this.height)];
        Bitmap bitmap2 = this.image;
        int[] iArr = MyConstant.pixels;
        int i = this.width;
        bitmap2.getPixels(iArr, 0, i, 1, 1, i - 1, this.height - 1);
    }

    public void useImage(Bitmap bitmap) {
        this.width = bitmap.getWidth();
        int height2 = bitmap.getHeight();
        this.height = height2;
        this.image = bitmap;
        MyConstant.pixels = new int[(this.width * height2)];
        Bitmap bitmap2 = this.image;
        int[] iArr = MyConstant.pixels;
        int i = this.width;
        bitmap2.getPixels(iArr, 0, i, 1, 1, i - 1, this.height - 1);
    }

    /* access modifiers changed from: protected */
    public void prepare() {
        this.pixelsChecked = new boolean[MyConstant.pixels.length];
        this.ranges = new LinkedList();
    }

    public void floodFill(int i, int i2) {
        System.err.println("boook:: floodFill");
        prepare();
        if (this.startColor[0] == 0) {
            int i3 = MyConstant.pixels[(this.width * i2) + i];
            int[] iArr = this.startColor;
            iArr[0] = (i3 >> 16) & 255;
            iArr[1] = (i3 >> 8) & 255;
            iArr[2] = i3 & 255;
        }
        LinearFill(i, i2);
        while (this.ranges.size() > 0) {
            FloodFillRange remove = this.ranges.remove();
            int i4 = (this.width * (remove.f4Y + 1)) + remove.startX;
            int i5 = (this.width * (remove.f4Y - 1)) + remove.startX;
            int i6 = remove.f4Y - 1;
            int i7 = remove.f4Y + 1;
            for (int i8 = remove.startX; i8 <= remove.endX; i8++) {
                if (remove.f4Y > 0 && !this.pixelsChecked[i5] && CheckPixel(i5)) {
                    LinearFill(i8, i6);
                }
                if (remove.f4Y < this.height - 1 && !this.pixelsChecked[i4] && CheckPixel(i4)) {
                    LinearFill(i8, i7);
                }
                i4++;
                i5++;
            }
        }
    }

    /* access modifiers changed from: protected */
    public void LinearFill(int i, int i2) {
        int i3 = (this.width * i2) + i;
        int i4 = i;
        do {
            MyConstant.pixels[i3] = this.fillColor;
            boolean[] zArr = this.pixelsChecked;
            zArr[i3] = true;
            i4--;
            i3--;
            if (i4 < 0 || zArr[i3] || !CheckPixel(i3)) {
                int i5 = i4 + 1;
                int i6 = (this.width * i2) + i;
            }
            MyConstant.pixels[i3] = this.fillColor;
            boolean[] zArr2 = this.pixelsChecked;
            zArr2[i3] = true;
            i4--;
            i3--;
            break;
        } while (!CheckPixel(i3));
        int i52 = i4 + 1;
        int i62 = (this.width * i2) + i;
        do {
            MyConstant.pixels[i62] = this.fillColor;
            boolean[] zArr3 = this.pixelsChecked;
            zArr3[i62] = true;
            i++;
            i62++;
            if (i >= this.width || zArr3[i62] || !CheckPixel(i62)) {
                this.ranges.offer(new FloodFillRange(i52, i - 1, i2));
            }
            MyConstant.pixels[i62] = this.fillColor;
            boolean[] zArr32 = this.pixelsChecked;
            zArr32[i62] = true;
            i++;
            i62++;
            break;
        } while (!CheckPixel(i62));
        this.ranges.offer(new FloodFillRange(i52, i - 1, i2));
    }

    /* access modifiers changed from: protected */
    public boolean CheckPixel(int i) {
        int i2 = (MyConstant.pixels[i] >>> 16) & 255;
        int i3 = (MyConstant.pixels[i] >>> 8) & 255;
        int i4 = MyConstant.pixels[i] & 255;
        int[] iArr = this.startColor;
        int i5 = iArr[0];
        int[] iArr2 = this.tolerance;
        return i2 >= i5 - iArr2[0] && i2 <= iArr[0] + iArr2[0] && i3 >= iArr[1] - iArr2[1] && i3 <= iArr[1] + iArr2[1] && i4 >= iArr[2] - iArr2[2] && i4 <= iArr[2] + iArr2[2];
    }
}
