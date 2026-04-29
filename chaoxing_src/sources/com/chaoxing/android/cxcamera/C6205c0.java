package com.chaoxing.android.cxcamera;

import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.cxcamera.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6205c0 {

    /* renamed from: a */
    public C6212j f19098a;

    /* renamed from: b */
    public boolean f19099b;

    /* renamed from: c */
    public int f19100c;

    /* renamed from: d */
    public int f19101d;

    /* renamed from: e */
    public int f19102e;

    /* renamed from: f */
    public int f19103f;

    /* renamed from: a */
    public final boolean m22403a() {
        C6212j c6212j = this.f19098a;
        return c6212j != null && c6212j.m22438J() && this.f19098a.m22452Q();
    }

    /* renamed from: b */
    public void m22404b(C6212j c6212j) {
        this.f19098a = c6212j;
    }

    /* renamed from: c */
    public final void m22405c(int i11) {
        if (i11 != this.f19098a.m22426D()) {
            this.f19098a.m22435H0(i11);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00f5  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m22406d(@NonNull View view, @NonNull MotionEvent motionEvent) {
        int i11 = 0;
        if (!m22403a()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    if (actionMasked == 5 && motionEvent.getPointerCount() == 2) {
                        this.f19099b = true;
                        this.f19100c = this.f19098a.m22426D();
                        float x11 = motionEvent.getX(0);
                        float y11 = motionEvent.getY(0);
                        float x12 = x11 - motionEvent.getX(1);
                        float y12 = y11 - motionEvent.getY(1);
                        this.f19101d = (int) Math.sqrt((x12 * x12) + (y12 * y12));
                        float fM22426D = this.f19098a.m22426D() / this.f19098a.m22497v();
                        this.f19102e = (int) (this.f19101d - (view.getHeight() * fM22426D));
                        this.f19103f = (int) (((1.0f - fM22426D) * view.getHeight()) + this.f19101d);
                    }
                }
            } else if (motionEvent.getPointerCount() == 2 && this.f19099b) {
                float x13 = motionEvent.getX(0);
                float y13 = motionEvent.getY(0);
                float x14 = x13 - motionEvent.getX(1);
                float y14 = y13 - motionEvent.getY(1);
                int iSqrt = (int) Math.sqrt((x14 * x14) + (y14 * y14));
                int i12 = this.f19102e;
                if (iSqrt < i12) {
                    int i13 = i12 - iSqrt;
                    this.f19102e = iSqrt;
                    this.f19101d -= i13;
                    this.f19103f -= i13;
                    m22405c(0);
                } else {
                    int i14 = this.f19103f;
                    if (iSqrt > i14) {
                        int i15 = iSqrt - i14;
                        this.f19103f = i14 + i15;
                        this.f19101d += i15;
                        this.f19102e = i12 + i15;
                        m22405c(this.f19098a.m22497v());
                    } else {
                        float height = (iSqrt - this.f19101d) / view.getHeight();
                        int iM22497v = this.f19098a.m22497v();
                        int i16 = (int) ((height * iM22497v) + this.f19100c);
                        if (i16 >= 0) {
                            if (i16 > iM22497v) {
                                i11 = iM22497v;
                            } else {
                                i11 = i16;
                            }
                        }
                        m22405c(i11);
                    }
                }
            }
        } else {
            this.f19099b = false;
        }
        return this.f19099b;
    }
}
