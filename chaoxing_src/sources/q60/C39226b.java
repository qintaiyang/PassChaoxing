package q60;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC35854d;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36403b;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import kotlin.reflect.jvm.internal.impl.types.AbstractC36484j0;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: q60.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C39226b implements InterfaceC39225a {

    /* renamed from: a */
    @NotNull
    public final Iterable<Object> f142540a;

    /* renamed from: b */
    @NotNull
    public final InterfaceC36403b<InterfaceC35854d, AbstractC36484j0> f142541b;

    public C39226b(@NotNull InterfaceC36414m storageManager, @NotNull Iterable<? extends Object> samWithReceiverResolvers) {
        C35645f0.m144276p(storageManager, "storageManager");
        C35645f0.m144276p(samWithReceiverResolvers, "samWithReceiverResolvers");
        this.f142540a = samWithReceiverResolvers;
        this.f142541b = storageManager.mo148559h();
    }
}
