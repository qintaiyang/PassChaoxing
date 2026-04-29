package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36409h;
import kotlin.reflect.jvm.internal.impl.storage.InterfaceC36414m;
import kotlin.reflect.jvm.internal.impl.types.checker.AbstractC36448f;
import org.jetbrains.annotations.NotNull;
import q50.InterfaceC39199a;
import v60.InterfaceC40669g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class LazyWrappedType extends AbstractC36494m1 {

    /* renamed from: b */
    @NotNull
    public final InterfaceC36414m f136005b;

    /* renamed from: c */
    @NotNull
    public final InterfaceC39199a<AbstractC36466d0> f136006c;

    /* renamed from: d */
    @NotNull
    public final InterfaceC36409h<AbstractC36466d0> f136007d;

    /* JADX WARN: Multi-variable type inference failed */
    public LazyWrappedType(@NotNull InterfaceC36414m storageManager, @NotNull InterfaceC39199a<? extends AbstractC36466d0> computation) {
        C35645f0.m144276p(storageManager, "storageManager");
        C35645f0.m144276p(computation, "computation");
        this.f136005b = storageManager;
        this.f136006c = computation;
        this.f136007d = storageManager.mo148555d(computation);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36494m1
    @NotNull
    /* renamed from: N0 */
    public AbstractC36466d0 mo148658N0() {
        return this.f136007d.invoke();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36494m1
    /* renamed from: O0 */
    public boolean mo148659O0() {
        return this.f136007d.m148593c();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.AbstractC36466d0
    @NotNull
    /* renamed from: Q0, reason: merged with bridge method [inline-methods] */
    public LazyWrappedType mo148718T0(@NotNull final AbstractC36448f kotlinTypeRefiner) {
        C35645f0.m144276p(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new LazyWrappedType(this.f136005b, new InterfaceC39199a<AbstractC36466d0>() { // from class: kotlin.reflect.jvm.internal.impl.types.LazyWrappedType$refine$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // q50.InterfaceC39199a
            @NotNull
            public final AbstractC36466d0 invoke() {
                return kotlinTypeRefiner.mo148847a((InterfaceC40669g) this.f136006c.invoke());
            }
        });
    }
}
