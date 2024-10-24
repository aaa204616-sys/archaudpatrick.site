package com.kids.colorandshapesBenTen.pojo;

public class Data {
    public boolean clicked = false;
    int colorId;
    public int colorSeq;
    public int imageId;
    public String txt;

    public Data(int i, int i2, String str, int i3) {
        this.imageId = i2;
        this.txt = str;
        this.colorSeq = i;
        this.colorId = i3;
    }

    public int getImageId() {
        return this.imageId;
    }

    public void setImageId(int i) {
        this.imageId = i;
    }

    public String getTxt() {
        return this.txt;
    }

    public void setTxt(String str) {
        this.txt = str;
    }

    public int getColorSeq() {
        return this.colorSeq;
    }

    public void setColorSeq(int i) {
        this.colorSeq = i;
    }

    public int getColorId() {
        return this.colorId;
    }

    public void setColorId(int i) {
        this.colorId = i;
    }

    public boolean isClicked() {
        return this.clicked;
    }

    public void setClicked(boolean z) {
        this.clicked = z;
    }
}
