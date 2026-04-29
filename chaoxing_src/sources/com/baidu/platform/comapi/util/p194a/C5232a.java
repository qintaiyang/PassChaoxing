package com.baidu.platform.comapi.util.p194a;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.baidu.p201vi.VIContext;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.util.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5232a {

    /* renamed from: a */
    private int f15238a = -1;

    /* renamed from: b */
    private int f15239b = -1;

    /* renamed from: c */
    private float f15240c = -1.0f;

    /* renamed from: d */
    private int f15241d = -1;

    /* renamed from: e */
    private int f15242e = -1;

    /* renamed from: f */
    private int f15243f = -1;

    /* renamed from: g */
    private double f15244g = -1.0d;

    /* renamed from: a */
    public void m16549a(Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i11 = displayMetrics.widthPixels;
        this.f15238a = i11;
        int i12 = displayMetrics.heightPixels;
        this.f15239b = i12;
        if (i11 <= 0 || i12 <= 0) {
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            this.f15238a = displayMetrics.widthPixels;
            this.f15239b = displayMetrics.heightPixels;
        }
        this.f15240c = displayMetrics.density;
        this.f15241d = (int) displayMetrics.xdpi;
        this.f15242e = (int) displayMetrics.ydpi;
        int i13 = displayMetrics.densityDpi;
        this.f15243f = i13;
        if (i13 < 240) {
            this.f15243f = i13;
        }
        if (this.f15243f == 0) {
            this.f15243f = 160;
        }
        this.f15244g = this.f15243f / 240.0d;
    }

    /* renamed from: b */
    public int m16550b() {
        if (this.f15243f == -1) {
            m16549a(VIContext.getContext());
        }
        return this.f15243f;
    }

    /* renamed from: c */
    public int m16551c() {
        if (this.f15239b == -1) {
            m16549a(VIContext.getContext());
        }
        return this.f15239b;
    }

    /* renamed from: d */
    public int m16552d() {
        if (this.f15238a == -1) {
            m16549a(VIContext.getContext());
        }
        return this.f15238a;
    }

    /* renamed from: a */
    public float m16548a() {
        if (this.f15240c == -1.0f) {
            m16549a(VIContext.getContext());
        }
        return this.f15240c;
    }
}
