package androidx.test.services.events.internal;

import android.util.Log;
import androidx.annotation.VisibleForTesting;
import org.junit.runner.notification.Failure;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class StackTrimmer {

    @VisibleForTesting
    static final int MAX_TRACE_SIZE = 65536;
    private static final String TAG = "StackTrimmer";

    private StackTrimmer() {
    }

    public static String getTrimmedMessage(Failure failure) {
        String message = failure.getMessage();
        if (message != null && message.length() > 65536) {
            Log.w(TAG, String.format("Message too long, trimmed to first %s characters.", 65536));
            return message.substring(0, 65536) + "\n";
        }
        return message;
    }

    public static String getTrimmedStackTrace(Failure failure) {
        String trimmedStackTrace = Throwables.getTrimmedStackTrace(failure.getException());
        if (trimmedStackTrace.length() > 65536) {
            Log.w(TAG, String.format("Stack trace too long, trimmed to first %s characters.", 65536));
            return trimmedStackTrace.substring(0, 65536) + "\n";
        }
        return trimmedStackTrace;
    }
}
