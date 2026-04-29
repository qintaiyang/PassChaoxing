package androidx.core.util;

import android.annotation.SuppressLint;
import android.util.Range;
import androidx.annotation.RequiresApi;
import org.jetbrains.annotations.NotNull;
import y50.InterfaceC41563g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"ClassVerificationFailure"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class RangeKt {
    @RequiresApi(21)
    @NotNull
    public static final <T extends Comparable<? super T>> Range<T> plus(@NotNull Range<T> range, @NotNull T t11) {
        return range.extend((Range<T>) t11);
    }

    @RequiresApi(21)
    @NotNull
    public static final <T extends Comparable<? super T>> Range<T> plus(@NotNull Range<T> range, @NotNull Range<T> range2) {
        return range.extend(range2);
    }

    @RequiresApi(21)
    @NotNull
    public static final <T extends Comparable<? super T>> Range<T> rangeTo(@NotNull T t11, @NotNull T t12) {
        return new Range<>(t11, t12);
    }

    @RequiresApi(21)
    @NotNull
    public static final <T extends Comparable<? super T>> InterfaceC41563g<T> toClosedRange(@NotNull final Range<T> range) {
        return (InterfaceC41563g<T>) new InterfaceC41563g<T>() { // from class: androidx.core.util.RangeKt.toClosedRange.1
            /* JADX WARN: Incorrect return type in method signature: ()TT; */
            @Override // y50.InterfaceC41563g
            public Comparable getEndInclusive() {
                return range.getUpper();
            }

            /* JADX WARN: Incorrect return type in method signature: ()TT; */
            @Override // y50.InterfaceC41563g
            public Comparable getStart() {
                return range.getLower();
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)Z */
            @Override // y50.InterfaceC41563g
            public boolean contains(@NotNull Comparable comparable) {
                return InterfaceC41563g.a.m168201a(this, comparable);
            }

            @Override // y50.InterfaceC41563g
            public boolean isEmpty() {
                return InterfaceC41563g.a.m168202b(this);
            }
        };
    }

    @RequiresApi(21)
    @NotNull
    public static final <T extends Comparable<? super T>> Range<T> toRange(@NotNull InterfaceC41563g<T> interfaceC41563g) {
        return new Range<>(interfaceC41563g.getStart(), interfaceC41563g.getEndInclusive());
    }

    @RequiresApi(21)
    @NotNull
    public static final <T extends Comparable<? super T>> Range<T> and(@NotNull Range<T> range, @NotNull Range<T> range2) {
        return range.intersect(range2);
    }
}
