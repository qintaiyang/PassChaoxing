package kotlinx.coroutines;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class InterruptibleKt {

    /* renamed from: a */
    public static final int f136671a = 0;

    /* renamed from: b */
    public static final int f136672b = 1;

    /* renamed from: c */
    public static final int f136673c = 2;

    /* renamed from: d */
    public static final int f136674d = 3;

    @Nullable
    /* renamed from: b */
    public static final <T> Object m151024b(@NotNull InterfaceC35450i interfaceC35450i, @NotNull InterfaceC39199a<? extends T> interfaceC39199a, @NotNull InterfaceC35446e<? super T> interfaceC35446e) {
        return C37017h.m152350h(interfaceC35450i, new InterruptibleKt$runInterruptible$2(interfaceC39199a, null), interfaceC35446e);
    }

    /* renamed from: c */
    public static /* synthetic */ Object m151025c(InterfaceC35450i interfaceC35450i, InterfaceC39199a interfaceC39199a, InterfaceC35446e interfaceC35446e, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            interfaceC35450i = EmptyCoroutineContext.INSTANCE;
        }
        return m151024b(interfaceC35450i, interfaceC39199a, interfaceC35446e);
    }

    /* renamed from: d */
    public static final <T> T m151026d(InterfaceC35450i interfaceC35450i, InterfaceC39199a<? extends T> interfaceC39199a) throws Throwable {
        try {
            C37088j3 c37088j3 = new C37088j3(C36859f2.m151758B(interfaceC35450i));
            c37088j3.m152666g();
            try {
                return interfaceC39199a.invoke();
            } finally {
                c37088j3.m152663a();
            }
        } catch (InterruptedException e11) {
            throw new CancellationException("Blocking call was interrupted due to parent cancellation").initCause(e11);
        }
    }
}
