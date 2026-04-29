package p028c4;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collection;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c4.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C2669l {
    /* renamed from: a */
    public static void m2148a(boolean z9, @NonNull String str) {
        if (!z9) {
            throw new IllegalArgumentException(str);
        }
    }

    @NonNull
    /* renamed from: d */
    public static <T> T m2151d(@Nullable T t9) {
        return (T) m2152e(t9, "Argument must not be null");
    }

    @NonNull
    /* renamed from: e */
    public static <T> T m2152e(@Nullable T t9, @NonNull String str) {
        if (t9 != null) {
            return t9;
        }
        throw new NullPointerException(str);
    }

    @NonNull
    /* renamed from: b */
    public static String m2149b(@Nullable String str) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        throw new IllegalArgumentException("Must not be null or empty");
    }

    @NonNull
    /* renamed from: c */
    public static <T extends Collection<Y>, Y> T m2150c(@NonNull T t9) {
        if (!t9.isEmpty()) {
            return t9;
        }
        throw new IllegalArgumentException("Must not be empty.");
    }
}
