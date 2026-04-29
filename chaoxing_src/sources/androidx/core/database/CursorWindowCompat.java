package androidx.core.database;

import android.database.CursorWindow;
import android.os.Build;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class CursorWindowCompat {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @RequiresApi(28)
    public static class Api28Impl {
        @DoNotInline
        public static CursorWindow createCursorWindow(String str, long j11) {
            return new CursorWindow(str, j11);
        }

        private Api28Impl() {
        }
    }

    @NonNull
    public static CursorWindow create(@Nullable String str, long j11) {
        return Build.VERSION.SDK_INT >= 28 ? Api28Impl.createCursorWindow(str, j11) : new CursorWindow(str);
    }

    private CursorWindowCompat() {
    }
}
