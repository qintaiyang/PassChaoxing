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
/* renamed from: kotlinx.coroutines.flow.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36982l<T> implements InterfaceC36991u<T>, InterfaceC36947a<T>, InterfaceC36973i<T> {

    /* renamed from: a */
    @Nullable
    public final InterfaceC36798c2 f137136a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC36991u<T> f137137b;

    @Override // kotlinx.coroutines.flow.InterfaceC36984n
    @NotNull
    /* renamed from: a */
    public List<T> mo152049a() {
        return this.f137137b.mo152049a();
    }

    @Override // kotlinx.coroutines.flow.InterfaceC36984n, kotlinx.coroutines.flow.InterfaceC36951e
    @Nullable
    public Object collect(@NotNull InterfaceC36952f<? super T> interfaceC36952f, @NotNull InterfaceC35446e<?> interfaceC35446e) {
        return this.f137137b.collect(interfaceC36952f, interfaceC35446e);
    }

    @Override // kotlinx.coroutines.flow.InterfaceC36991u
    public T getValue() {
        return this.f137137b.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C36982l(@NotNull InterfaceC36991u<? extends T> interfaceC36991u, @Nullable InterfaceC36798c2 interfaceC36798c2) {
        this.f137136a = interfaceC36798c2;
        this.f137137b = interfaceC36991u;
    }

    @Override // kotlinx.coroutines.flow.internal.InterfaceC36973i
    @NotNull
    /* renamed from: c */
    public InterfaceC36951e<T> mo152053c(@NotNull InterfaceC35450i interfaceC35450i, int i11, @NotNull BufferOverflow bufferOverflow) {
        return C36992v.m152302d(this, interfaceC35450i, i11, bufferOverflow);
    }
}
