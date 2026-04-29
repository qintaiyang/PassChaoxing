package com.artifex.mupdf;

import android.graphics.RectF;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class LinePointInfo extends RectF {
    private RectF currentRectF;
    private int index;
    private int lineIndex;
    private com.chaoxing.reader.document.LineInfo mLineInfo;
    private float mWordHeight;
    private WordInfo mWordInfo;
    private float mWordWidth;

    /* renamed from: mX */
    private float f9941mX;

    /* renamed from: mY */
    private float f9942mY;

    public LinePointInfo(float x11, float y11) {
        this.f9941mX = x11;
        this.f9942mY = y11;
    }

    public RectF getCurrentRectF() {
        float f11 = this.f9941mX;
        float f12 = this.f9942mY;
        return new RectF(f11, f12, this.mWordWidth + f11, this.mWordHeight + f12);
    }

    public int getIndex() {
        return this.index;
    }

    public int getLineIndex() {
        return this.lineIndex;
    }

    public com.chaoxing.reader.document.LineInfo getLineInfo() {
        return this.mLineInfo;
    }

    public WordInfo getWordInfo() {
        return this.mWordInfo;
    }

    public float getmWordHeight() {
        return this.mWordHeight;
    }

    public float getmWordWidth() {
        return this.mWordWidth;
    }

    public float getmX() {
        return this.f9941mX;
    }

    public float getmY() {
        return this.f9942mY;
    }

    public void setCurrentRectF(RectF rectF) {
        this.currentRectF = rectF;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public void setLineIndex(int lineIndex) {
        this.lineIndex = lineIndex;
    }

    public void setLineInfo(com.chaoxing.reader.document.LineInfo lineInfo) {
        this.mLineInfo = lineInfo;
    }

    public void setWordInfo(WordInfo wordInfo) {
        this.mWordInfo = wordInfo;
    }

    public void setmWordHeight(float mWordHeight) {
        this.mWordHeight = mWordHeight;
    }

    public void setmWordWidth(float mWordWidth) {
        this.mWordWidth = mWordWidth;
    }

    public void setmX(float mX) {
        this.f9941mX = mX;
    }

    public void setmY(float mY) {
        this.f9942mY = mY;
    }

    public LinePointInfo() {
    }
}
