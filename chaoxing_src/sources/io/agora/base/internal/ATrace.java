package io.agora.base.internal;

import android.annotation.SuppressLint;
import androidx.annotation.Nullable;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class ATrace {
    public static final boolean ENABLE_TRACE = false;
    private static final String TAG = "ATrace";
    private static final long TRACE_TAG_APP = 4096;
    public static final boolean VERBOSE_LOG = false;

    @Nullable
    private static Method traceCounterMethod;
    private static boolean traceCounterMethodFailed;

    public static void endSection() {
    }

    public static void beginSection(String str) {
    }

    @SuppressLint({"PrivateApi"})
    public static void traceCounter(String str, int i11) {
    }
}
