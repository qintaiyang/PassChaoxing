package com.fanzhou.util;

import android.content.Context;
import android.view.MotionEvent;
import com.chaoxing.android.util.C6515e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.fanzhou.util.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C26106l extends GestureDetectorOnGestureListenerC26105k {

    /* renamed from: f */
    public static final int f100222f = 100;

    /* renamed from: g */
    public static final int f100223g = 0;

    /* renamed from: h */
    public static final int f100224h = 1;

    /* renamed from: e */
    public Context f100225e;

    @Override // com.fanzhou.util.GestureDetectorOnGestureListenerC26105k
    /* renamed from: i */
    public boolean mo106664i() {
        return false;
    }

    /* renamed from: k */
    public final int[] m106666k(Context context) {
        int[] iArr = new int[2];
        int height = C6515e.m23597b(C6515e.m23600e(context)).getHeight();
        int width = C6515e.m23597b(C6515e.m23600e(context)).getWidth();
        if (height > width) {
            iArr[0] = (width * 2) / 3;
            iArr[1] = height / 2;
            return iArr;
        }
        iArr[0] = (height * 2) / 3;
        iArr[1] = width / 2;
        return iArr;
    }

    /* renamed from: l */
    public final boolean m106667l(float x11, float y11) {
        int[] iArrM106666k = m106666k(this.f100225e);
        return x11 <= 0.0f || x11 >= ((float) iArrM106666k[0]) || y11 <= 0.0f || y11 >= ((float) iArrM106666k[1]);
    }

    public C26106l(Context context) {
        super(context);
        this.f100225e = context;
    }

    @Override // com.fanzhou.util.GestureDetectorOnGestureListenerC26105k
    /* renamed from: g */
    public void mo43977g() {
        super.mo43977g();
    }

    @Override // com.fanzhou.util.GestureDetectorOnGestureListenerC26105k, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent e11) {
        if (m106667l(e11.getX(), e11.getY())) {
            return mo106664i();
        }
        return super.onSingleTapUp(e11);
    }
}
