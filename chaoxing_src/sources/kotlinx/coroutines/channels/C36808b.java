package kotlinx.coroutines.channels;

import kotlin.C35487h2;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlinx.coroutines.AbstractC36777a;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.InterfaceC37110o0;
import kotlinx.coroutines.InterfaceC37127r2;
import kotlinx.coroutines.JobSupport;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39210l;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.channels.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36808b {
    /* renamed from: b */
    public static /* synthetic */ InterfaceC36825s m151472b(InterfaceC37110o0 interfaceC37110o0, InterfaceC35450i interfaceC35450i, int i11, CoroutineStart coroutineStart, InterfaceC39210l interfaceC39210l, InterfaceC39214p interfaceC39214p, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            interfaceC35450i = EmptyCoroutineContext.INSTANCE;
        }
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        if ((i12 & 4) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        if ((i12 & 8) != 0) {
            interfaceC39210l = null;
        }
        CoroutineStart coroutineStart2 = coroutineStart;
        return m151471a(interfaceC37110o0, interfaceC35450i, i11, coroutineStart2, interfaceC39210l, interfaceC39214p);
    }

    @InterfaceC37127r2
    @NotNull
    /* renamed from: a */
    public static final <E> InterfaceC36825s<E> m151471a(@NotNull InterfaceC37110o0 interfaceC37110o0, @NotNull InterfaceC35450i interfaceC35450i, int i11, @NotNull CoroutineStart coroutineStart, @Nullable InterfaceC39210l<? super Throwable, C35487h2> interfaceC39210l, @NotNull InterfaceC39214p<? super InterfaceC36809c<E>, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p) {
        C36807a c36807a;
        InterfaceC35450i interfaceC35450iM151012e = CoroutineContextKt.m151012e(interfaceC37110o0, interfaceC35450i);
        InterfaceC36813g interfaceC36813gM151497d = C36815i.m151497d(i11, null, null, 6, null);
        if (coroutineStart.isLazy()) {
            c36807a = new LazyActorCoroutine(interfaceC35450iM151012e, interfaceC36813gM151497d, interfaceC39214p);
        } else {
            c36807a = new C36807a(interfaceC35450iM151012e, interfaceC36813gM151497d, true);
        }
        if (interfaceC39210l != null) {
            ((JobSupport) c36807a).invokeOnCompletion(interfaceC39210l);
        }
        ((AbstractC36777a) c36807a).start(coroutineStart, c36807a, interfaceC39214p);
        return (InterfaceC36825s<E>) c36807a;
    }
}
