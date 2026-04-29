package com.baidu.mapapi.map;

import android.graphics.Color;
import android.os.Bundle;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class TitleOptions extends OverlayOptions {

    /* renamed from: a */
    private int f13210a;

    /* renamed from: b */
    private BitmapDescriptor f13211b;

    /* renamed from: e */
    private int f13214e;

    /* renamed from: f */
    private int f13215f;

    /* renamed from: g */
    private int f13216g;

    /* renamed from: i */
    private int f13218i;

    /* renamed from: j */
    private int f13219j;

    /* renamed from: k */
    private int f13220k;

    /* renamed from: l */
    private int f13221l;

    /* renamed from: m */
    private float f13222m;

    /* renamed from: n */
    private String f13223n;

    /* renamed from: o */
    private int f13224o;

    /* renamed from: p */
    private int f13225p;

    /* renamed from: c */
    private int f13212c = -16777216;

    /* renamed from: d */
    private int f13213d = 48;

    /* renamed from: h */
    private int f13217h = 2;

    /* renamed from: q */
    private float f13226q = 0.5f;

    /* renamed from: r */
    private float f13227r = 1.0f;

    public TitleOptions titleRotate(float f11) {
        while (f11 < 0.0f) {
            f11 += 360.0f;
        }
        this.f13222m = f11 % 360.0f;
        return this;
    }

    /* renamed from: a */
    public Bundle m14523a() {
        Bundle bundle = new Bundle();
        int i11 = this.f13212c;
        int i12 = (i11 >> 8) & 255;
        bundle.putInt("font_color", Color.argb(i11 >>> 24, i11 & 255, i12, (i11 >> 16) & 255));
        int i13 = this.f13210a;
        int i14 = (i13 >> 8) & 255;
        bundle.putInt("bg_color", Color.argb(i13 >>> 24, i13 & 255, i14, (i13 >> 16) & 255));
        bundle.putInt("font_size", this.f13213d);
        bundle.putFloat("align_x", this.f13226q);
        bundle.putFloat("align_y", this.f13227r);
        bundle.putFloat("title_rotate", this.f13222m);
        bundle.putInt("title_x_offset", this.f13225p);
        bundle.putInt("title_y_offset", this.f13224o);
        bundle.putString("text", this.f13223n);
        return bundle;
    }

    public int getAlign() {
        return this.f13217h;
    }

    public int getBottomPadding() {
        return this.f13221l;
    }

    public int getHeight() {
        return this.f13214e;
    }

    public int getLeftPadding() {
        return this.f13218i;
    }

    public int getMaxLines() {
        return this.f13216g;
    }

    public int getRightPadding() {
        return this.f13219j;
    }

    public String getText() {
        return this.f13223n;
    }

    public float getTitleAnchorX() {
        return this.f13226q;
    }

    public float getTitleAnchorY() {
        return this.f13227r;
    }

    public BitmapDescriptor getTitleBgBitmapDescriptor() {
        return this.f13211b;
    }

    public int getTitleBgColor() {
        return this.f13210a;
    }

    public int getTitleFontColor() {
        return this.f13212c;
    }

    public int getTitleFontSize() {
        return this.f13213d;
    }

    public float getTitleRotate() {
        return this.f13222m;
    }

    public float getTitleXOffset() {
        return this.f13225p;
    }

    public int getTitleYOffset() {
        return this.f13224o;
    }

    public int getTopPadding() {
        return this.f13220k;
    }

    public int getWidth() {
        return this.f13215f;
    }

    public TitleOptions setAlign(int i11) {
        this.f13217h = i11;
        return this;
    }

    public TitleOptions setHeight(int i11) {
        this.f13214e = i11;
        return this;
    }

    public TitleOptions setMaxLines(int i11) {
        this.f13216g = i11;
        return this;
    }

    public TitleOptions setPadding(int i11, int i12, int i13, int i14) {
        this.f13218i = i11;
        this.f13219j = i13;
        this.f13220k = i12;
        this.f13221l = i14;
        return this;
    }

    public TitleOptions setWidth(int i11) {
        this.f13215f = i11;
        return this;
    }

    public TitleOptions text(String str) {
        this.f13223n = str;
        return this;
    }

    public TitleOptions titleAnchor(float f11, float f12) {
        this.f13226q = f11;
        this.f13227r = f12;
        return this;
    }

    public TitleOptions titleBgBitmapDescriptor(BitmapDescriptor bitmapDescriptor) {
        this.f13211b = bitmapDescriptor;
        return this;
    }

    public TitleOptions titleBgColor(int i11) {
        this.f13210a = i11;
        return this;
    }

    public TitleOptions titleFontColor(int i11) {
        this.f13212c = i11;
        return this;
    }

    public TitleOptions titleFontSize(int i11) {
        this.f13213d = i11;
        return this;
    }

    public TitleOptions titleOffset(int i11, int i12) {
        this.f13225p = i11;
        this.f13224o = i12;
        return this;
    }
}
