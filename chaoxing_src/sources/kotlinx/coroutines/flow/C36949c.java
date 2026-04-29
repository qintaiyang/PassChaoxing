package kotlinx.coroutines.flow;

import kotlin.C35487h2;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.C35460b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.InterfaceC36823q;
import kotlinx.coroutines.flow.internal.ChannelFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.flow.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36949c<T> extends ChannelFlow<T> {

    /* renamed from: d */
    @NotNull
    public final InterfaceC39214p<InterfaceC36823q<? super T>, InterfaceC35446e<? super C35487h2>, Object> f137081d;

    public /* synthetic */ C36949c(InterfaceC39214p interfaceC39214p, InterfaceC35450i interfaceC35450i, int i11, BufferOverflow bufferOverflow, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC39214p, (i12 & 2) != 0 ? EmptyCoroutineContext.INSTANCE : interfaceC35450i, (i12 & 4) != 0 ? -2 : i11, (i12 & 8) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    /* renamed from: n */
    public static /* synthetic */ <T> Object m152070n(C36949c<T> c36949c, InterfaceC36823q<? super T> interfaceC36823q, InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        Object objInvoke = c36949c.f137081d.invoke(interfaceC36823q, interfaceC35446e);
        return objInvoke == C35460b.m143544l() ? objInvoke : C35487h2.f133515a;
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    @NotNull
    /* renamed from: i */
    public ChannelFlow<T> mo151790i(@NotNull InterfaceC35450i interfaceC35450i, int i11, @NotNull BufferOverflow bufferOverflow) {
        return new C36949c(this.f137081d, interfaceC35450i, i11, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    @NotNull
    public String toString() {
        return "block[" + this.f137081d + "] -> " + super.toString();
    }

    @Override // kotlinx.coroutines.flow.internal.ChannelFlow
    @Nullable
    /* renamed from: h */
    public Object mo151789h(@NotNull InterfaceC36823q<? super T> interfaceC36823q, @NotNull InterfaceC35446e<? super C35487h2> interfaceC35446e) {
        return m152070n(this, interfaceC36823q, interfaceC35446e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C36949c(@NotNull InterfaceC39214p<? super InterfaceC36823q<? super T>, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p, @NotNull InterfaceC35450i interfaceC35450i, int i11, @NotNull BufferOverflow bufferOverflow) {
        super(interfaceC35450i, i11, bufferOverflow);
        this.f137081d = interfaceC39214p;
    }
}
