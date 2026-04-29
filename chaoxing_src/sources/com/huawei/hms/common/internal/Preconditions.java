package com.huawei.hms.common.internal;

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class Preconditions {
    public static void checkHandlerThread(Handler handler) {
        checkHandlerThread(handler, "Must be called on the handler thread");
    }

    public static <O> O checkNotNull(O o11) {
        if (o11 != null) {
            return o11;
        }
        throw new NullPointerException("must not refer to a null object");
    }

    public static void checkArgument(boolean z11, Object obj) {
        if (!z11) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    public static void checkHandlerThread(Handler handler, String str) {
        if (Looper.myLooper() != handler.getLooper()) {
            throw new IllegalStateException(str);
        }
    }

    public static <O> O checkNotNull(O o11, Object obj) {
        if (o11 != null) {
            return o11;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    public static void checkState(boolean z11, Object obj) {
        if (!z11) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    private Preconditions() {
        throw new AssertionError("Cannot use constructor to make a new instance");
    }

    /* renamed from: a */
    private static boolean m109709a() {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            return true;
        }
        return false;
    }

    public static void checkMainThread(String str) {
        if (m109709a()) {
        } else {
            throw new IllegalStateException(str);
        }
    }

    public static void checkNotMainThread() {
        if (!m109709a()) {
        } else {
            throw new IllegalStateException("Must not be called on the main application thread");
        }
    }
}
