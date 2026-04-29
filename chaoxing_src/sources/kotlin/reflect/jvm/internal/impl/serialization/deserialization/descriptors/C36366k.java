package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36366k extends C36357b {
    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.C36357b, kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e
    public boolean isEmpty() {
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36366k(@NotNull InterfaceC36414m storageManager, @NotNull InterfaceC39199a<? extends List<? extends InterfaceC35842c>> compute) {
        super(storageManager, compute);
        C35645f0.m144276p(storageManager, "storageManager");
        C35645f0.m144276p(compute, "compute");
    }
}
