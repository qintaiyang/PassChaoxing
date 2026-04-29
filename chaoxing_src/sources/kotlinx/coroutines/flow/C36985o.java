package kotlinx.coroutines.flow;

import kotlin.coroutines.InterfaceC35450i;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.C36969e;
import kotlinx.coroutines.internal.C37063p0;
import org.jetbrains.annotations.NotNull;
import p50.InterfaceC38922g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nSharedFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedFlow.kt\nkotlinx/coroutines/flow/SharedFlowKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,731:1\n1#2:732\n*E\n"})
/* renamed from: kotlinx.coroutines.flow.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36985o {

    /* renamed from: a */
    @InterfaceC38922g
    @NotNull
    public static final C37063p0 f137139a = new C37063p0("NO_VALUE");

    /* renamed from: f */
    public static final Object m152289f(Object[] objArr, long j11) {
        return objArr[(objArr.length - 1) & ((int) j11)];
    }

    /* renamed from: g */
    public static final void m152290g(Object[] objArr, long j11, Object obj) {
        objArr[(objArr.length - 1) & ((int) j11)] = obj;
    }

    @NotNull
    /* renamed from: a */
    public static final <T> InterfaceC36955i<T> m152284a(int i11, int i12, @NotNull BufferOverflow bufferOverflow) {
        if (i11 < 0) {
            throw new IllegalArgumentException(("replay cannot be negative, but was " + i11).toString());
        }
        if (i12 < 0) {
            throw new IllegalArgumentException(("extraBufferCapacity cannot be negative, but was " + i12).toString());
        }
        if (i11 > 0 || i12 > 0 || bufferOverflow == BufferOverflow.SUSPEND) {
            int i13 = i12 + i11;
            if (i13 < 0) {
                i13 = Integer.MAX_VALUE;
            }
            return new SharedFlowImpl(i11, i13, bufferOverflow);
        }
        throw new IllegalArgumentException(("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy " + bufferOverflow).toString());
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC36955i m152285b(int i11, int i12, BufferOverflow bufferOverflow, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = 0;
        }
        if ((i13 & 2) != 0) {
            i12 = 0;
        }
        if ((i13 & 4) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        return m152284a(i11, i12, bufferOverflow);
    }

    @NotNull
    /* renamed from: e */
    public static final <T> InterfaceC36951e<T> m152288e(@NotNull InterfaceC36984n<? extends T> interfaceC36984n, @NotNull InterfaceC35450i interfaceC35450i, int i11, @NotNull BufferOverflow bufferOverflow) {
        return ((i11 == 0 || i11 == -3) && bufferOverflow == BufferOverflow.SUSPEND) ? interfaceC36984n : new C36969e(interfaceC36984n, interfaceC35450i, i11, bufferOverflow);
    }
}
