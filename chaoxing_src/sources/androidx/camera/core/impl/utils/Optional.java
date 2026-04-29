package androidx.camera.core.impl.utils;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.util.Preconditions;
import androidx.core.util.Supplier;
import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RequiresApi(21)
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public abstract class Optional<T> implements Serializable {
    private static final long serialVersionUID = 0;

    public abstract boolean equals(@Nullable Object obj);

    @NonNull
    public abstract T get();

    public abstract int hashCode();

    public abstract boolean isPresent();

    @NonNull
    /* renamed from: or */
    public abstract Optional<T> mo1342or(@NonNull Optional<? extends T> optional);

    @NonNull
    /* renamed from: or */
    public abstract T mo1343or(@NonNull Supplier<? extends T> supplier);

    @NonNull
    /* renamed from: or */
    public abstract T mo1344or(@NonNull T t11);

    @Nullable
    public abstract T orNull();

    @NonNull
    public abstract String toString();

    @NonNull
    public static <T> Optional<T> fromNullable(@Nullable T t11) {
        return t11 == null ? absent() : new Present(t11);
    }

    @NonNull
    /* renamed from: of */
    public static <T> Optional<T> m1345of(@NonNull T t11) {
        return new Present(Preconditions.checkNotNull(t11));
    }

    @NonNull
    public static <T> Optional<T> absent() {
        return Absent.withType();
    }
}
