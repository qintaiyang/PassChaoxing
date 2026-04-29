package com.chaoxing.videoplayer.playermanager;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.chaoxing.videoplayer.C24946R;
import com.chaoxing.videoplayer.base.ABSVideoPlayer;
import p791nt.InterfaceC38009b;
import yt.C41763a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.videoplayer.playermanager.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C25003e extends AbstractC24999a {

    /* renamed from: B */
    public static C25003e f95353B;

    /* renamed from: y */
    public static final int f95354y = C24946R.id.small_id;

    /* renamed from: z */
    public static final int f95355z = C24946R.id.full_id;

    /* renamed from: A */
    public static String f95352A = "GSYVideoManager";

    /* renamed from: b0 */
    public static synchronized void m102581b0(C25003e videoManager) {
        f95353B = videoManager;
    }

    /* renamed from: c0 */
    public static synchronized C25003e m102582c0() {
        try {
            if (f95353B == null) {
                f95353B = new C25003e();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f95353B;
    }

    /* renamed from: i0 */
    public static synchronized C25003e m102588i0(InterfaceC38009b listener) {
        C25003e c25003e;
        c25003e = new C25003e();
        C25003e c25003e2 = f95353B;
        c25003e.f95340n = c25003e2.f95340n;
        c25003e.f95332f = c25003e2.f95332f;
        c25003e.f95333g = c25003e2.f95333g;
        c25003e.f95336j = c25003e2.f95336j;
        c25003e.f95337k = c25003e2.f95337k;
        c25003e.f95327a = c25003e2.f95327a;
        c25003e.f95338l = c25003e2.f95338l;
        c25003e.f95339m = c25003e2.f95339m;
        c25003e.f95341o = c25003e2.f95341o;
        c25003e.f95342p = c25003e2.f95342p;
        c25003e.f95343q = c25003e2.f95343q;
        c25003e.mo102352q(listener);
        return c25003e;
    }

    public C25003e() {
        m102549O();
    }

    /* renamed from: a0 */
    public static boolean m102580a0(Context context) {
        if (((ViewGroup) C41763a.m168892r(context).findViewById(R.id.content)).findViewById(f95355z) != null) {
            C41763a.m168886l(context);
            if (m102582c0().f95331e != null) {
                m102582c0().mo102346k().mo90101f();
            }
            return true;
        }
        return false;
    }

    /* renamed from: d0 */
    public static boolean m102583d0(Activity activity) {
        ABSVideoPlayer aBSVideoPlayer;
        View viewFindViewById = ((ViewGroup) C41763a.m168892r(activity).findViewById(R.id.content)).findViewById(f95355z);
        if (viewFindViewById != null) {
            aBSVideoPlayer = (ABSVideoPlayer) viewFindViewById;
        } else {
            aBSVideoPlayer = null;
        }
        if (aBSVideoPlayer != null) {
            return true;
        }
        return false;
    }

    /* renamed from: e0 */
    public static void m102584e0() {
        if (m102582c0().mo102359x() != null) {
            m102582c0().mo102359x().mo81229a();
        }
    }

    /* renamed from: f0 */
    public static void m102585f0() {
        if (m102582c0().mo102359x() != null) {
            m102582c0().mo102359x().mo81239n();
        }
    }

    /* renamed from: g0 */
    public static void m102586g0(boolean seek) {
        if (m102582c0().mo102359x() != null) {
            m102582c0().mo102359x().mo81235j(seek);
        }
    }

    /* renamed from: h0 */
    public static void m102587h0() {
        if (m102582c0().mo102359x() != null) {
            m102582c0().mo102359x().mo81232h(true);
        }
        m102582c0().mo102360y();
    }
}
