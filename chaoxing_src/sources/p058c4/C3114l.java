package p058c4;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Collection;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c4.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3114l {
    /* renamed from: a */
    public static void m5079a(boolean z11, @NonNull String str) {
        if (!z11) {
            throw new IllegalArgumentException(str);
        }
    }

    @NonNull
    /* renamed from: d */
    public static <T> T m5082d(@Nullable T t11) {
        return (T) m5083e(t11, "Argument must not be null");
    }

    @NonNull
    /* renamed from: e */
    public static <T> T m5083e(@Nullable T t11, @NonNull String str) {
        if (t11 != null) {
            return t11;
        }
        throw new NullPointerException(str);
    }

    @NonNull
    /* renamed from: b */
    public static String m5080b(@Nullable String str) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        throw new IllegalArgumentException("Must not be null or empty");
    }

    @NonNull
    /* renamed from: c */
    public static <T extends Collection<Y>, Y> T m5081c(@NonNull T t11) {
        if (!t11.isEmpty()) {
            return t11;
        }
        throw new IllegalArgumentException("Must not be empty.");
    }
}
