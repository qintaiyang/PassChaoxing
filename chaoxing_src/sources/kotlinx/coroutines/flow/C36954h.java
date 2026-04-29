package kotlinx.coroutines.flow;

import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.C35645f0;
import kotlinx.coroutines.InterfaceC36798c2;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.C36969e;
import kotlinx.coroutines.flow.internal.InterfaceC36973i;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.flow.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final /* synthetic */ class C36954h {
    @InterfaceC35700o(level = DeprecationLevel.HIDDEN, message = "Since 1.4.0, binary compatibility with earlier versions")
    /* renamed from: a */
    public static final /* synthetic */ InterfaceC36951e m152235a(InterfaceC36951e interfaceC36951e, int i11) {
        return m152238d(interfaceC36951e, i11, null, 2, null);
    }

    @NotNull
    /* renamed from: b */
    public static final <T> InterfaceC36951e<T> m152236b(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, int i11, @NotNull BufferOverflow bufferOverflow) {
        int i12;
        if (i11 < 0 && i11 != -2 && i11 != -1) {
            throw new IllegalArgumentException(("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was " + i11).toString());
        }
        if (i11 == -1 && bufferOverflow != BufferOverflow.SUSPEND) {
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i11 == -1) {
            bufferOverflow = BufferOverflow.DROP_OLDEST;
            i12 = 0;
        } else {
            i12 = i11;
        }
        BufferOverflow bufferOverflow2 = bufferOverflow;
        if (interfaceC36951e instanceof InterfaceC36973i) {
            return InterfaceC36973i.a.m152281a((InterfaceC36973i) interfaceC36951e, null, i12, bufferOverflow2, 1, null);
        }
        return new C36969e(interfaceC36951e, null, i12, bufferOverflow2, 2, null);
    }

    @NotNull
    /* renamed from: g */
    public static final <T> InterfaceC36951e<T> m152241g(@NotNull InterfaceC36951e<? extends T> interfaceC36951e) {
        return m152238d(interfaceC36951e, -1, null, 2, null);
    }

    /* renamed from: c */
    public static /* synthetic */ InterfaceC36951e m152237c(InterfaceC36951e interfaceC36951e, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = -2;
        }
        return m152235a(interfaceC36951e, i11);
    }

    /* renamed from: d */
    public static /* synthetic */ InterfaceC36951e m152238d(InterfaceC36951e interfaceC36951e, int i11, BufferOverflow bufferOverflow, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = -2;
        }
        if ((i12 & 2) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        return C36953g.m152199o(interfaceC36951e, i11, bufferOverflow);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: e */
    public static final <T> InterfaceC36951e<T> m152239e(@NotNull InterfaceC36951e<? extends T> interfaceC36951e) {
        return interfaceC36951e instanceof InterfaceC36947a ? interfaceC36951e : new CancellableFlowImpl(interfaceC36951e);
    }

    /* renamed from: f */
    public static final void m152240f(InterfaceC35450i interfaceC35450i) {
        if (interfaceC35450i.get(InterfaceC36798c2.f136715y0) == null) {
            return;
        }
        throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + interfaceC35450i).toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    /* renamed from: h */
    public static final <T> InterfaceC36951e<T> m152242h(@NotNull InterfaceC36951e<? extends T> interfaceC36951e, @NotNull InterfaceC35450i interfaceC35450i) {
        m152240f(interfaceC35450i);
        if (C35645f0.m144267g(interfaceC35450i, EmptyCoroutineContext.INSTANCE)) {
            return interfaceC36951e;
        }
        if (interfaceC36951e instanceof InterfaceC36973i) {
            return InterfaceC36973i.a.m152281a((InterfaceC36973i) interfaceC36951e, interfaceC35450i, 0, null, 6, null);
        }
        return new C36969e(interfaceC36951e, interfaceC35450i, 0, null, 12, null);
    }
}
