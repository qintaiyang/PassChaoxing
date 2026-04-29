package androidx.test.internal.util;

import android.util.Log;
import androidx.annotation.RestrictTo;
import androidx.test.internal.util.ProcSummary;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class LogUtil {
    private static volatile String myProcName;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface Supplier<T> {
        T get();
    }

    public static void logDebug(String tag, final String message, Object... args) {
        logDebug(tag, (Supplier<String>) new Supplier() { // from class: androidx.test.internal.util.LogUtil$$ExternalSyntheticLambda1
            @Override // androidx.test.internal.util.LogUtil.Supplier
            public final Object get() {
                return LogUtil.lambda$logDebug$0(message);
            }
        }, args);
    }

    private static void logDebug(String tag, Supplier<String> msgSupplier, Object... args) {
        if (isLoggable(tag, 3)) {
            Log.d(tag, String.format(msgSupplier.get(), args));
        }
    }

    public static void logDebugWithProcess(String tag, final String message, Object... args) {
        logDebug(tag, (Supplier<String>) new Supplier() { // from class: androidx.test.internal.util.LogUtil$$ExternalSyntheticLambda0
            @Override // androidx.test.internal.util.LogUtil.Supplier
            public final Object get() {
                return LogUtil.lambda$logDebugWithProcess$1(message);
            }
        }, args);
    }

    private static final String procName() {
        String str;
        String str2 = myProcName;
        if (str2 != null) {
            return str2;
        }
        try {
            str = ProcSummary.summarize("self").cmdline;
        } catch (ProcSummary.SummaryException unused) {
            str = "unknown";
        }
        return (str.length() <= 64 || !str.contains("-classpath")) ? str : "robolectric";
    }

    private static boolean isLoggable(String tag, final int level) {
        if (tag.length() > 23) {
            tag = tag.substring(0, 22);
        }
        return Log.isLoggable(tag, level);
    }

    public static /* synthetic */ String lambda$logDebugWithProcess$1(String str) {
        return str + " in " + procName();
    }

    public static /* synthetic */ String lambda$logDebug$0(String str) {
        return str;
    }
}
