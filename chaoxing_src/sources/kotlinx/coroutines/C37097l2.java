package kotlinx.coroutines;

import f70.C32987a;
import kotlin.C35487h2;
import kotlin.coroutines.InterfaceC35446e;
import kotlin.coroutines.InterfaceC35450i;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39214p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlinx.coroutines.l2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C37097l2 extends C37240y2 {

    /* renamed from: a */
    @NotNull
    public final InterfaceC35446e<C35487h2> f137290a;

    public C37097l2(@NotNull InterfaceC35450i interfaceC35450i, @NotNull InterfaceC39214p<? super InterfaceC37110o0, ? super InterfaceC35446e<? super C35487h2>, ? extends Object> interfaceC39214p) {
        super(interfaceC35450i, false);
        this.f137290a = IntrinsicsKt__IntrinsicsJvmKt.m143535c(interfaceC39214p, this, this);
    }

    @Override // kotlinx.coroutines.JobSupport
    public void onStart() throws Throwable {
        C32987a.m134057c(this.f137290a, this);
    }
}
