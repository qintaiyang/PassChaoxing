package kotlinx.coroutines.flow;

import java.util.List;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlinx.coroutines.InterfaceC36798c2;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.InterfaceC36973i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.flow.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36981k<T> implements InterfaceC36984n<T>, InterfaceC36947a<T>, InterfaceC36973i<T> {

    /* renamed from: a */
    @Nullable
    public final InterfaceC36798c2 f137134a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC36984n<T> f137135b;

    @Override // kotlinx.coroutines.flow.InterfaceC36984n
    @NotNull
    /* renamed from: a */
    public List<T> mo152049a() {
        return this.f137135b.mo152049a();
    }

    @Override // kotlinx.coroutines.flow.InterfaceC36984n, kotlinx.coroutines.flow.InterfaceC36951e
    @Nullable
    public Object collect(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        return this.f137135b.collect(interfaceC36952f, interfaceC35446e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C36981k(@NotNull InterfaceC36984n<? extends T> interfaceC36984n, @Nullable InterfaceC36798c2 interfaceC36798c2) {
        this.f137134a = interfaceC36798c2;
        this.f137135b = interfaceC36984n;
    }

    @Override // kotlinx.coroutines.flow.internal.InterfaceC36973i
    @NotNull
    /* renamed from: c */
    public InterfaceC36951e<T> mo152053c(@NotNull InterfaceC35450i interfaceC35450i, int i11, @NotNull BufferOverflow bufferOverflow) {
        return C36985o.m152288e(this, interfaceC35450i, i11, bufferOverflow);
    }
}
