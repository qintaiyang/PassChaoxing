package com.chaoxing.reader.document;

import android.graphics.Rect;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class InterLink {
    private int index = 0;
    private int lefttop_x = 0;
    private int lefttop_y = 0;
    private int rightbottom_x = 0;
    private int rightbottom_y = 0;
    private String url = "";

    public int getIndex() {
        return this.index;
    }

    public int getLeftTopX() {
        return this.lefttop_x;
    }

    public int getLeftTopY() {
        return this.lefttop_y;
    }

    public int getRightBottomX() {
        return this.rightbottom_x;
    }

    public int getRightBottomY() {
        return this.rightbottom_y;
    }

    public String getUrl() {
        return this.url;
    }

    public Rect rect() {
        return new Rect(this.lefttop_x, this.lefttop_y, this.rightbottom_x, this.rightbottom_y);
    }

    public void setIndex(int idx) {
        this.index = idx;
    }

    public void setLeftTopX(int x11) {
        this.lefttop_x = x11;
    }

    public void setLeftTopY(int y11) {
        this.lefttop_y = y11;
    }

    public void setRightBottomX(int x11) {
        this.rightbottom_x = x11;
    }

    public void setRightBottomY(int y11) {
        this.rightbottom_y = y11;
    }

    public void setUrl(String uri) {
        this.url = uri;
    }

    public String toString() {
        return "index:" + this.index + ", left-top (x:" + this.lefttop_x + ", y:" + this.lefttop_y + "), rightbottom (x:" + this.rightbottom_x + ", y:" + this.rightbottom_y + "), url:" + this.url;
    }
}
