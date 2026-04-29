package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import h60.InterfaceC33558a;
import h60.InterfaceC33583v;
import java.util.Collection;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.v */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35949v extends AbstractC35951x implements InterfaceC33583v {

    /* renamed from: b */
    @NotNull
    public final Class<?> f134532b;

    /* renamed from: c */
    @NotNull
    public final Collection<InterfaceC33558a> f134533c;

    /* renamed from: d */
    public final boolean f134534d;

    public C35949v(@NotNull Class<?> reflectType) {
        C35645f0.m144276p(reflectType, "reflectType");
        this.f134532b = reflectType;
        this.f134533c = C35381h0.m142535J();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.AbstractC35951x
    @NotNull
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public Class<?> mo145815O() {
        return this.f134532b;
    }

    @Override // h60.InterfaceC33564d
    @NotNull
    public Collection<InterfaceC33558a> getAnnotations() {
        return this.f134533c;
    }

    @Override // h60.InterfaceC33564d
    /* renamed from: v */
    public boolean mo135847v() {
        return this.f134534d;
    }

    @Override // h60.InterfaceC33583v
    @Nullable
    public PrimitiveType getType() {
        if (C35645f0.m144267g(mo145815O(), Void.TYPE)) {
            return null;
        }
        return JvmPrimitiveType.get(mo145815O().getName()).getPrimitiveType();
    }
}
