package kotlinx.coroutines.debug.internal;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.debug.internal.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36848g<T> extends WeakReference<T> {

    /* renamed from: a */
    @InterfaceC38922g
    public final int f136875a;

    public C36848g(T t11, @Nullable ReferenceQueue<T> referenceQueue) {
        int iHashCode;
        super(t11, referenceQueue);
        if (t11 != null) {
            iHashCode = t11.hashCode();
        } else {
            iHashCode = 0;
        }
        this.f136875a = iHashCode;
    }
}
