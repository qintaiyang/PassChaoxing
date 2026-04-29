package com.chaoxing.reader.bookreader;

import android.app.Activity;
import android.util.DisplayMetrics;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.bookreader.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23518k {

    /* renamed from: c */
    public static final int f87500c = 0;

    /* renamed from: d */
    public static final int f87501d = 1;

    /* renamed from: a */
    public final double f87502a;

    /* renamed from: b */
    public a f87503b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.bookreader.k$a */
    public class a {

        /* renamed from: a */
        public final int f87504a;

        /* renamed from: b */
        public final int f87505b;

        /* renamed from: c */
        public final int f87506c;

        /* renamed from: d */
        public final int f87507d;

        public a() {
            if (C23518k.this.m94815d()) {
                this.f87504a = 20;
                this.f87505b = 45;
                this.f87506c = 20;
                this.f87507d = 36;
                return;
            }
            this.f87504a = 20;
            this.f87505b = 45;
            this.f87506c = 20;
            this.f87507d = 36;
        }
    }

    /* renamed from: a */
    public a m94812a() {
        return this.f87503b;
    }

    /* renamed from: b */
    public double m94813b() {
        return this.f87502a;
    }

    /* renamed from: d */
    public boolean m94815d() {
        return this.f87502a > 7.0d;
    }

    /* renamed from: e */
    public void m94816e(a epubMrginParam) {
        this.f87503b = epubMrginParam;
    }

    public C23518k(Activity context) {
        context.getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
        this.f87502a = Math.sqrt(Math.pow(r0.widthPixels / r0.densityDpi, 2.0d) + Math.pow(r0.heightPixels / r0.densityDpi, 2.0d));
        this.f87503b = new a();
    }

    /* renamed from: c */
    public int m94814c() {
        if (m94815d()) {
            return 1;
        }
        return 0;
    }
}
