package kotlinx.coroutines.sync;

import kotlin.C35487h2;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.coroutines.InterfaceC35446e;
import kotlinx.coroutines.selects.InterfaceC37201g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.sync.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC37214a {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.sync.a$a */
    public static final class a {
        /* renamed from: b */
        public static /* synthetic */ Object m153146b(InterfaceC37214a interfaceC37214a, Object obj, InterfaceC35446e interfaceC35446e, int i11, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lock");
            }
            if ((i11 & 1) != 0) {
                obj = null;
            }
            return interfaceC37214a.lock(obj, interfaceC35446e);
        }

        /* renamed from: c */
        public static /* synthetic */ boolean m153147c(InterfaceC37214a interfaceC37214a, Object obj, int i11, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryLock");
            }
            if ((i11 & 1) != 0) {
                obj = null;
            }
            return interfaceC37214a.tryLock(obj);
        }

        /* renamed from: d */
        public static /* synthetic */ void m153148d(InterfaceC37214a interfaceC37214a, Object obj, int i11, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: unlock");
            }
            if ((i11 & 1) != 0) {
                obj = null;
            }
            interfaceC37214a.unlock(obj);
        }

        @InterfaceC35700o(level = DeprecationLevel.WARNING, message = "Mutex.onLock deprecated without replacement. For additional details please refer to #2794")
        /* renamed from: a */
        public static /* synthetic */ void m153145a() {
        }
    }

    @NotNull
    InterfaceC37201g<Object, InterfaceC37214a> getOnLock();

    boolean holdsLock(@NotNull Object obj);

    boolean isLocked();

    @Nullable
    Object lock(@Nullable Object obj, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e);

    boolean tryLock(@Nullable Object obj);

    void unlock(@Nullable Object obj);
}
