package kotlin.reflect.jvm.internal.impl.storage;

import kotlin.C35487h2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.storage.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public interface InterfaceC36411j {

    /* renamed from: a */
    @NotNull
    public static final a f135982a = a.f135983a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: kotlin.reflect.jvm.internal.impl.storage.j$a */
    public static final class a {

        /* renamed from: a */
        public static final /* synthetic */ a f135983a = new a();

        @NotNull
        /* renamed from: a */
        public final C36405d m148594a(@Nullable Runnable runnable, @Nullable InterfaceC39210l<? super InterruptedException, C35487h2> interfaceC39210l) {
            return (runnable == null || interfaceC39210l == null) ? new C36405d(null, 1, null) : new C36404c(runnable, interfaceC39210l);
        }
    }

    void lock();

    void unlock();
}
