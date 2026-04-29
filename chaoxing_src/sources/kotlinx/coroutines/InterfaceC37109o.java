package kotlinx.coroutines;

import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC37109o<T> extends InterfaceC35446e<T> {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlinx.coroutines.o$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ boolean m152701a(InterfaceC37109o interfaceC37109o, Throwable th2, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i11 & 1) != 0) {
                th2 = null;
            }
            return interfaceC37109o.cancel(th2);
        }

        /* renamed from: b */
        public static /* synthetic */ Object m152702b(InterfaceC37109o interfaceC37109o, Object obj, Object obj2, int i11, Object obj3) {
            if (obj3 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryResume");
            }
            if ((i11 & 2) != 0) {
                obj2 = null;
            }
            return interfaceC37109o.tryResume(obj, obj2);
        }
    }

    boolean cancel(@Nullable Throwable th2);

    @InterfaceC37239y1
    void completeResume(@NotNull Object obj);

    @InterfaceC37239y1
    void initCancellability();

    void invokeOnCancellation(@NotNull InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l);

    boolean isActive();

    boolean isCancelled();

    boolean isCompleted();

    @InterfaceC37170s1
    void resume(T t11, @Nullable InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l);

    @InterfaceC37170s1
    void resumeUndispatched(@NotNull CoroutineDispatcher coroutineDispatcher, T t11);

    @InterfaceC37170s1
    void resumeUndispatchedWithException(@NotNull CoroutineDispatcher coroutineDispatcher, @NotNull Throwable th2);

    @InterfaceC37239y1
    @Nullable
    Object tryResume(T t11, @Nullable Object obj);

    @InterfaceC37239y1
    @Nullable
    Object tryResume(T t11, @Nullable Object obj, @Nullable InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l);

    @InterfaceC37239y1
    @Nullable
    Object tryResumeWithException(@NotNull Throwable th2);
}
