package com.umeng.message.proguard;

import android.graphics.Rect;
import android.os.SystemClock;
import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.f2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31090f2 {
    /* renamed from: a */
    public static synchronized ArrayList m126719a(View view) {
        boolean z11;
        boolean z12;
        try {
            ArrayList arrayList = new ArrayList();
            AtomicBoolean atomicBoolean = AbstractC31095f7.f119903a;
            if (!atomicBoolean.get() && SystemClock.elapsedRealtime() - AbstractC31095f7.f119905c >= 12000) {
                AbstractC31095f7.f119905c = SystemClock.elapsedRealtime();
                AbstractC31095f7.m126727a();
            }
            if (!atomicBoolean.get()) {
                arrayList.add(1);
            }
            C31063c8 c31063c8 = C31063c8.f119840g;
            if (c31063c8.m126695a() == null || !c31063c8.f119842b) {
                arrayList.add(2);
            }
            boolean z13 = false;
            if (view == null) {
                z11 = false;
            } else {
                z11 = view.getVisibility() == 0;
                if (z11) {
                    View view2 = view;
                    do {
                        Object parent = view2.getParent();
                        if (parent == null || !(parent instanceof View)) {
                            break;
                        }
                        view2 = (View) parent;
                        z11 = view2.getVisibility() == 0;
                    } while (z11);
                }
                if (!z11) {
                    C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Valid"), AbstractC31242t0.m126822a("expose invalid visible."));
                }
            }
            if (!z11) {
                arrayList.add(3);
            }
            if (view == null) {
                z12 = false;
            } else {
                z12 = view.getWidth() >= 20 && view.getHeight() >= 20;
                if (!z12) {
                    C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Valid"), AbstractC31242t0.m126822a("expose invalid: w:", Integer.valueOf(view.getWidth()), " h:", Integer.valueOf(view.getHeight())));
                }
            }
            if (!z12) {
                arrayList.add(4);
            }
            if (view != null && view.getVisibility() == 0 && view.getParent() != null) {
                Rect rect = new Rect();
                if (view.getGlobalVisibleRect(rect)) {
                    long jHeight = rect.height() * rect.width();
                    long height = view.getHeight() * view.getWidth();
                    boolean z14 = jHeight >= (50 * height) / 100;
                    if (!z14) {
                        C31295x9.f120368d.mo2398i(AbstractC31242t0.m126821a("Valid"), AbstractC31242t0.m126822a("expose invalid rect:", rect, " region:", Long.valueOf(jHeight), " size:", Long.valueOf(height)));
                    }
                    z13 = z14;
                }
            }
            if (z13) {
                return arrayList;
            }
            arrayList.add(5);
            return arrayList;
        } finally {
        }
    }
}
