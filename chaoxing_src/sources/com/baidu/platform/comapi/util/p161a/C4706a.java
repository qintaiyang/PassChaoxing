package com.baidu.platform.comapi.util.p161a;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.baidu.p168vi.VIContext;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.util.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4706a {

    /* renamed from: a */
    private int f13511a = -1;

    /* renamed from: b */
    private int f13512b = -1;

    /* renamed from: c */
    private float f13513c = -1.0f;

    /* renamed from: d */
    private int f13514d = -1;

    /* renamed from: e */
    private int f13515e = -1;

    /* renamed from: f */
    private int f13516f = -1;

    /* renamed from: g */
    private double f13517g = -1.0d;

    /* renamed from: a */
    public void m13268a(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i9 = displayMetrics.widthPixels;
        this.f13511a = i9;
        int i10 = displayMetrics.heightPixels;
        this.f13512b = i10;
        if (i9 <= 0 || i10 <= 0) {
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            this.f13511a = displayMetrics.widthPixels;
            this.f13512b = displayMetrics.heightPixels;
        }
        this.f13513c = displayMetrics.density;
        this.f13514d = (int) displayMetrics.xdpi;
        this.f13515e = (int) displayMetrics.ydpi;
        int i11 = displayMetrics.densityDpi;
        this.f13516f = i11;
        if (i11 < 240) {
            this.f13516f = i11;
        }
        if (this.f13516f == 0) {
            this.f13516f = 160;
        }
        this.f13517g = this.f13516f / 240.0d;
    }

    /* renamed from: b */
    public int m13269b() {
        if (this.f13516f == -1) {
            m13268a(VIContext.getContext());
        }
        return this.f13516f;
    }

    /* renamed from: c */
    public int m13270c() {
        if (this.f13512b == -1) {
            m13268a(VIContext.getContext());
        }
        return this.f13512b;
    }

    /* renamed from: d */
    public int m13271d() {
        if (this.f13511a == -1) {
            m13268a(VIContext.getContext());
        }
        return this.f13511a;
    }

    /* renamed from: a */
    public float m13267a() {
        if (this.f13513c == -1.0f) {
            m13268a(VIContext.getContext());
        }
        return this.f13513c;
    }
}
