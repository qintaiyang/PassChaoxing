package com.yancy.imageselector;

import android.content.Context;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import l30.C37316a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ImageConfig {

    /* renamed from: a */
    public boolean f124260a;

    /* renamed from: b */
    public int f124261b;

    /* renamed from: c */
    public boolean f124262c;

    /* renamed from: d */
    public boolean f124263d;

    /* renamed from: e */
    public int f124264e;

    /* renamed from: f */
    public int f124265f;

    /* renamed from: g */
    public int f124266g;

    /* renamed from: h */
    public int f124267h;

    /* renamed from: i */
    public ImageLoader f124268i;

    /* renamed from: j */
    public int f124269j;

    /* renamed from: k */
    public int f124270k;

    /* renamed from: l */
    public int f124271l;

    /* renamed from: m */
    public int f124272m;

    /* renamed from: n */
    public String f124273n;

    /* renamed from: o */
    public ArrayList<String> f124274o;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Builder implements Serializable {
        private ImageLoader imageLoader;
        private boolean mutiSelect = true;
        private int maxSize = 9;
        private boolean showCamera = false;
        private boolean crop = false;
        private int aspectX = 1;
        private int aspectY = 1;
        private int outputX = 500;
        private int outputY = 500;
        private String filePath = "/temp/pictures";
        private int titleBgColor = -16777216;
        private int titleTextColor = -1;
        private int titleSubmitTextColor = -1;
        private int steepToolBarColor = -16777216;
        private ArrayList<String> pathList = new ArrayList<>();

        public Builder crop() {
            this.crop = true;
            return this;
        }

        public Builder mutiSelect() {
            this.mutiSelect = true;
            return this;
        }

        public Builder showCamera() {
            this.showCamera = true;
            return this;
        }

        public Builder singleSelect() {
            this.mutiSelect = false;
            return this;
        }

        public ImageConfig build(Context context) {
            return new ImageConfig(context, this);
        }

        public Builder crop(int i11, int i12, int i13, int i14) {
            this.crop = true;
            this.aspectX = i11;
            this.aspectY = i12;
            this.outputX = i13;
            this.outputY = i14;
            return this;
        }

        public Builder filePath(String str) {
            this.filePath = str;
            return this;
        }

        public Builder mutiSelectMaxSize(int i11) {
            this.maxSize = i11;
            return this;
        }

        public Builder pathList(ArrayList<String> arrayList) {
            this.pathList = arrayList;
            return this;
        }

        public Builder steepToolBarColor(int i11) {
            this.steepToolBarColor = i11;
            return this;
        }

        public Builder titleBgColor(int i11) {
            this.titleBgColor = i11;
            return this;
        }

        public Builder titleSubmitTextColor(int i11) {
            this.titleSubmitTextColor = i11;
            return this;
        }

        public Builder titleTextColor(int i11) {
            this.titleTextColor = i11;
            return this;
        }

        public Builder(ImageLoader imageLoader) {
            this.imageLoader = imageLoader;
        }
    }

    public ImageConfig(Context context, Builder builder) throws IOException {
        this.f124261b = builder.maxSize;
        this.f124262c = builder.showCamera;
        this.f124268i = builder.imageLoader;
        this.f124260a = builder.mutiSelect;
        this.f124274o = builder.pathList;
        this.f124273n = builder.filePath;
        this.f124263d = builder.crop;
        this.f124264e = builder.aspectX;
        this.f124265f = builder.aspectY;
        this.f124266g = builder.outputX;
        this.f124267h = builder.outputY;
        this.f124269j = builder.titleBgColor;
        this.f124270k = builder.titleTextColor;
        this.f124271l = builder.titleSubmitTextColor;
        this.f124272m = builder.steepToolBarColor;
        C37316a.m153564a(context, this.f124273n);
    }

    /* renamed from: a */
    public int m131264a() {
        return this.f124264e;
    }

    /* renamed from: b */
    public int m131265b() {
        return this.f124265f;
    }

    /* renamed from: c */
    public String m131266c() {
        return this.f124273n;
    }

    /* renamed from: d */
    public ImageLoader m131267d() {
        return this.f124268i;
    }

    /* renamed from: e */
    public int m131268e() {
        return this.f124261b;
    }

    /* renamed from: f */
    public int m131269f() {
        return this.f124266g;
    }

    /* renamed from: g */
    public int m131270g() {
        return this.f124267h;
    }

    /* renamed from: h */
    public ArrayList<String> m131271h() {
        return this.f124274o;
    }

    /* renamed from: i */
    public int m131272i() {
        return this.f124272m;
    }

    /* renamed from: j */
    public int m131273j() {
        return this.f124269j;
    }

    /* renamed from: k */
    public int m131274k() {
        return this.f124271l;
    }

    /* renamed from: l */
    public int m131275l() {
        return this.f124270k;
    }

    /* renamed from: m */
    public boolean m131276m() {
        return this.f124263d;
    }

    /* renamed from: n */
    public boolean m131277n() {
        return this.f124260a;
    }

    /* renamed from: o */
    public boolean m131278o() {
        return this.f124262c;
    }
}
