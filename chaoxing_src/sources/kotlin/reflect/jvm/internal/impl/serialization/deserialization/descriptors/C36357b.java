package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35661n0;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.InterfaceC36574n;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35842c;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import kotlin.reflect.jvm.internal.impl.storage.C36413l;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36409h;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import q50.InterfaceC39199a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class C36357b implements InterfaceC35844e {

    /* renamed from: b */
    public static final /* synthetic */ InterfaceC36574n<Object>[] f135842b = {C35661n0.m144356u(new PropertyReference1Impl(C35661n0.m144339d(C36357b.class), "annotations", "getAnnotations()Ljava/util/List;"))};

    /* renamed from: a */
    @NotNull
    public final InterfaceC36409h f135843a;

    public C36357b(@NotNull InterfaceC36414m storageManager, @NotNull InterfaceC39199a<? extends List<? extends InterfaceC35842c>> compute) {
        C35645f0.m144276p(storageManager, "storageManager");
        C35645f0.m144276p(compute, "compute");
        this.f135843a = storageManager.mo148555d(compute);
    }

    /* renamed from: a */
    private final List<InterfaceC35842c> m148461a() {
        return (List) C36413l.m148597a(this.f135843a, this, f135842b[0]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e
    @Nullable
    /* renamed from: b */
    public InterfaceC35842c mo145390b(@NotNull C36203c c36203c) {
        return InterfaceC35844e.b.m145398a(this, c36203c);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e
    /* renamed from: f0 */
    public boolean mo145391f0(@NotNull C36203c c36203c) {
        return InterfaceC35844e.b.m145399b(this, c36203c);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.InterfaceC35844e
    public boolean isEmpty() {
        return m148461a().isEmpty();
    }

    @Override // java.lang.Iterable
    @NotNull
    public Iterator<InterfaceC35842c> iterator() {
        return m148461a().iterator();
    }
}
