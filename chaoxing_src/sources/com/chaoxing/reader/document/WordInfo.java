package com.chaoxing.reader.document;

import android.graphics.Point;
import android.graphics.Rect;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class WordInfo {
    public short Bold;
    public int fontSize;
    public int index;
    public boolean isItalic;
    public int lineIndex;
    public int titleType;
    public int totalWords;
    public int WordUnicod = 0;
    public int contentID = 0;
    public int offset = 0;

    /* renamed from: x */
    public int f87555x = 0;

    /* renamed from: y */
    public int f87556y = 0;
    public int width = 10;
    public int height = 10;
    public int lineHeight = 10;

    public Point getCenterXY() {
        return getCenterXY(0, 0);
    }

    public Rect getRect() {
        return getRect(0, 0);
    }

    public int getRight() {
        return getRight(0);
    }

    public Point getXY() {
        return getXY(0, 0);
    }

    public String unicodeToWord(int unicode) {
        return String.valueOf((char) unicode);
    }

    public Point getCenterXY(int xoff, int yoff) {
        return new Point(this.f87555x + (this.width / 2) + xoff, this.f87556y + (this.lineHeight / 2) + yoff);
    }

    public int getLineHeight() {
        return this.lineHeight;
    }

    public int getLineIndex() {
        return this.lineIndex;
    }

    public Rect getRect(int xoff, int yoff) {
        int i11 = this.f87555x + xoff;
        int i12 = this.f87556y + yoff;
        return new Rect(i11, i12, this.width + i11, this.lineHeight + i12);
    }

    public int getRight(int xoff) {
        return this.f87555x + xoff + this.width;
    }

    public Point getSize() {
        return new Point(this.width, this.lineHeight);
    }

    public Point getXY(int xoff, int yoff) {
        return new Point(this.f87555x + xoff, this.f87556y + yoff);
    }

    public boolean isFirst() {
        return this.index == 0;
    }

    public boolean isLast() {
        return this.index == this.totalWords - 1;
    }

    public void setLineIndex(int idx) {
        this.lineIndex = idx;
    }

    public void setWordInfo(WordInfo wi2) {
        this.index = wi2.index;
        this.lineIndex = wi2.lineIndex;
        this.totalWords = wi2.totalWords;
        this.WordUnicod = wi2.WordUnicod;
        this.contentID = wi2.contentID;
        this.offset = wi2.offset;
        this.f87555x = wi2.f87555x;
        this.f87556y = wi2.f87556y;
        this.width = wi2.width;
        this.height = wi2.height;
        this.lineHeight = wi2.lineHeight;
    }

    public String toRecord() {
        return this.contentID + "|" + this.offset;
    }

    public String toString() {
        return ((("index:" + this.index + ", lineIndex:" + this.lineIndex + ", lineHeight:" + this.lineHeight) + ", WordUnicod:" + this.WordUnicod + "=" + String.valueOf((char) this.WordUnicod)) + ", contentID:" + this.contentID + ", offset:" + this.offset + ", x:" + this.f87555x + ", y:" + this.f87556y) + ", width:" + this.width + ", height:" + this.height;
    }

    public String toWord() {
        return String.valueOf((char) this.WordUnicod);
    }
}
