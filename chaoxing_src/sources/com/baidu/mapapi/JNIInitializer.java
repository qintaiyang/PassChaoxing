package com.baidu.mapapi;

import android.app.Application;
import android.content.Context;
import com.baidu.p201vi.VIContext;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class JNIInitializer {

    /* renamed from: a */
    private static Context f12306a;

    public static Context getCachedContext() {
        return f12306a;
    }

    public static void setContext(Application application) {
        if (application == null) {
            throw new RuntimeException();
        }
        if (f12306a == null) {
            f12306a = application;
        }
        VIContext.init(application);
    }
}
