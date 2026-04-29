package com.toofifi.mobile.component.mark;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.util.Log;
import android.view.MotionEvent;
import androidx.core.internal.view.SupportMenu;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.toofifi.mobile.component.mark.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30500a {

    /* renamed from: m */
    public static final Object f116110m = new Object();

    /* renamed from: g */
    public float f116117g;

    /* renamed from: h */
    public float f116118h;

    /* renamed from: l */
    public C30501b f116122l;

    /* renamed from: a */
    public int f116111a = SupportMenu.CATEGORY_MASK;

    /* renamed from: b */
    public float f116112b = 2.0f;

    /* renamed from: d */
    public boolean f116114d = false;

    /* renamed from: f */
    public boolean[] f116116f = new boolean[20];

    /* renamed from: i */
    public int f116119i = 0;

    /* renamed from: j */
    public float[] f116120j = new float[20];

    /* renamed from: k */
    public float[] f116121k = new float[20];

    /* renamed from: c */
    public C30502c[] f116113c = new C30502c[10];

    /* renamed from: e */
    public ArrayList<C30502c> f116115e = new ArrayList<>();

    /* renamed from: a */
    public void m123687a(float f11, float f12) {
        this.f116117g = f11;
        this.f116118h = f12;
        int i11 = this.f116119i;
        this.f116113c[i11] = new C30502c(this.f116111a, this.f116112b);
        C30502c c30502c = this.f116113c[i11];
        c30502c.f116148h = f11;
        c30502c.f116149i = f12;
        c30502c.f116146f = f11;
        c30502c.f116147g = f12;
        c30502c.f116144d = new Path();
        Path path = new Path();
        c30502c.f116145e = path;
        path.moveTo(f11, f12);
        synchronized (f116110m) {
            this.f116115e.add(this.f116113c[i11]);
        }
        this.f116120j[i11] = f11;
        this.f116121k[i11] = f12;
        this.f116116f[i11] = false;
    }

    public C30500a(C30501b c30501b) {
        this.f116122l = c30501b;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0072  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m123688b(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        int x11 = (int) motionEvent.getX(actionIndex);
        int y11 = (int) motionEvent.getY(actionIndex);
        motionEvent.getPressure(actionIndex);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2 && this.f116114d) {
                    float f11 = x11;
                    float f12 = y11;
                    C30502c[] c30502cArr = this.f116113c;
                    if (c30502cArr != null && c30502cArr[0] != null) {
                        int i11 = this.f116119i;
                        float[] fArr = this.f116120j;
                        float f13 = f11 - fArr[i11];
                        float[] fArr2 = this.f116121k;
                        float f14 = f12 - fArr2[i11];
                        fArr[i11] = f11;
                        fArr2[i11] = f12;
                        float fSqrt = (float) Math.sqrt((f13 * f13) + (f14 * f14));
                        if (this.f116116f[i11]) {
                            if (fSqrt - 2.0f >= 0.0f || Math.abs(r3) <= Math.abs(2.0f) * 0.8d) {
                                this.f116116f[i11] = true;
                                Rect rectM123699b = this.f116113c[i11].m123699b(f11, f12);
                                C30502c c30502c = this.f116113c[i11];
                                Canvas canvasM123693b = this.f116122l.m123693b();
                                c30502c.getClass();
                                if (canvasM123693b == null) {
                                    Log.e("drawCurrentPath", "pCanvas  is  null !!!");
                                } else {
                                    Path path = c30502c.f116144d;
                                    if (path != null) {
                                        canvasM123693b.drawPath(path, c30502c.f116143c);
                                    }
                                }
                                this.f116122l.f116135l.offer(rectM123699b);
                            }
                        }
                    } else {
                        m123687a(f11, f12);
                    }
                }
            } else {
                if (this.f116114d) {
                    float f15 = x11;
                    float f16 = y11;
                    this.f116117g = f15;
                    this.f116118h = f16;
                    C30502c[] c30502cArr2 = this.f116113c;
                    int i12 = this.f116119i;
                    C30502c c30502c2 = c30502cArr2[i12];
                    if (c30502c2 != null && !c30502c2.f116142b) {
                        boolean[] zArr = this.f116116f;
                        if (zArr[i12]) {
                            zArr[i12] = false;
                        }
                        if (c30502c2.f116148h == f15 && c30502c2.f116149i == f16) {
                            f15 += 0.1f;
                        }
                        c30502c2.f116144d.reset();
                        c30502c2.f116144d.moveTo(c30502c2.f116146f, c30502c2.f116147g);
                        c30502c2.f116144d.lineTo(f15, f16);
                        c30502c2.f116145e.moveTo(c30502c2.f116146f, c30502c2.f116147g);
                        c30502c2.f116145e.lineTo(f15, f16);
                        c30502c2.m123698a();
                        C30502c c30502c3 = this.f116113c[i12];
                        Canvas canvasM123693b2 = this.f116122l.m123693b();
                        c30502c3.getClass();
                        if (canvasM123693b2 == null) {
                            Log.e("drawCurrentPath", "pCanvas  is  null !!!");
                        } else {
                            Path path2 = c30502c3.f116144d;
                            if (path2 != null) {
                                canvasM123693b2.drawPath(path2, c30502c3.f116143c);
                            }
                        }
                        this.f116113c[i12].f116142b = true;
                        Rect rect = new Rect();
                        synchronized (f116110m) {
                            try {
                                if (this.f116115e.isEmpty()) {
                                    this.f116122l.m123695g(null, true);
                                } else {
                                    Iterator<C30502c> it = this.f116115e.iterator();
                                    while (it.hasNext()) {
                                        rect.union(it.next().m123698a());
                                    }
                                    Iterator<C30502c> it2 = this.f116115e.iterator();
                                    while (it2.hasNext()) {
                                        C30501b c30501b = this.f116122l;
                                        C30502c next = it2.next();
                                        if (c30501b.f116131h == null) {
                                            c30501b.f116131h = new ArrayList();
                                        }
                                        c30501b.f116131h.add(next);
                                    }
                                    this.f116115e.clear();
                                    this.f116122l.m123695g(rect, true);
                                }
                            } finally {
                            }
                        }
                    }
                }
                this.f116114d = false;
            }
        } else {
            this.f116114d = true;
            m123687a(x11, y11);
        }
        return true;
    }
}
