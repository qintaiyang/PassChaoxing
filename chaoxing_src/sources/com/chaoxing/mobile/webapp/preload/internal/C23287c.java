package com.chaoxing.mobile.webapp.preload.internal;

import android.app.Application;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.webapp.preload.PreloadTask;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.webapp.preload.internal.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23287c {
    /* renamed from: a */
    public static String m93286a(PreloadTask.PreloadType preloadType, String preloadId) {
        if (preloadType == null || !C33960f.m137137m(preloadId)) {
            return null;
        }
        return preloadType.value() + "_" + preloadId;
    }

    /* renamed from: b */
    public static String m93287b(PreloadTask task) {
        if (task != null) {
            return m93286a(task.mo93279c(), task.mo93278b());
        }
        return null;
    }

    /* renamed from: c */
    public static boolean m93288c() {
        Application applicationM30979m = C8104e.m30969l().m30979m();
        if (applicationM30979m != null) {
            return C33960f.m137136l(applicationM30979m);
        }
        return false;
    }
}
