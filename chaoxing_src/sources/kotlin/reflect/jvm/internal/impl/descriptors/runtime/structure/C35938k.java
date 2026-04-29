package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import h60.InterfaceC33569h;
import h60.InterfaceC33585x;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.name.C36206f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35938k extends AbstractC35932e implements InterfaceC33569h {

    /* renamed from: c */
    @NotNull
    public final Class<?> f134523c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C35938k(@Nullable C36206f c36206f, @NotNull Class<?> klass) {
        super(c36206f, null);
        C35645f0.m144276p(klass, "klass");
        this.f134523c = klass;
    }

    @Override // h60.InterfaceC33569h
    @NotNull
    /* renamed from: b */
    public InterfaceC33585x mo135865b() {
        return AbstractC35951x.f134536a.m145847a(this.f134523c);
    }
}
