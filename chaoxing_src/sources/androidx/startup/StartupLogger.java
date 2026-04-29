package androidx.startup;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class StartupLogger {
    static final boolean DEBUG = false;
    private static final String TAG = "StartupLogger";

    /* renamed from: e */
    public static void m2150e(@NonNull String str, @Nullable Throwable th2) {
        Log.e(TAG, str, th2);
    }

    /* renamed from: i */
    public static void m2151i(@NonNull String str) {
        Log.i(TAG, str);
    }

    /* renamed from: w */
    public static void m2152w(@NonNull String str) {
        Log.w(TAG, str);
    }

    private StartupLogger() {
    }
}
