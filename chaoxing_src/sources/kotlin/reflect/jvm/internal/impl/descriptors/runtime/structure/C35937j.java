package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import h60.InterfaceC33558a;
import h60.InterfaceC33567f;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.Collection;
import kotlin.collections.C35381h0;
import kotlin.jvm.internal.C35645f0;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.AbstractC35951x;
import org.jetbrains.annotations.NotNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35937j extends AbstractC35951x implements InterfaceC33567f {

    /* renamed from: b */
    @NotNull
    public final Type f134519b;

    /* renamed from: c */
    @NotNull
    public final AbstractC35951x f134520c;

    /* renamed from: d */
    @NotNull
    public final Collection<InterfaceC33558a> f134521d;

    /* renamed from: e */
    public final boolean f134522e;

    public C35937j(@NotNull Type reflectType) {
        AbstractC35951x abstractC35951xM145847a;
        C35645f0.m144276p(reflectType, "reflectType");
        this.f134519b = reflectType;
        Type typeMo145815O = mo145815O();
        if (!(typeMo145815O instanceof GenericArrayType)) {
            if (typeMo145815O instanceof Class) {
                Class cls = (Class) typeMo145815O;
                if (cls.isArray()) {
                    AbstractC35951x.a aVar = AbstractC35951x.f134536a;
                    Class<?> componentType = cls.getComponentType();
                    C35645f0.m144275o(componentType, "getComponentType()");
                    abstractC35951xM145847a = aVar.m145847a(componentType);
                }
            }
            throw new IllegalArgumentException("Not an array type (" + mo145815O().getClass() + "): " + mo145815O());
        }
        AbstractC35951x.a aVar2 = AbstractC35951x.f134536a;
        Type genericComponentType = ((GenericArrayType) typeMo145815O).getGenericComponentType();
        C35645f0.m144275o(genericComponentType, "genericComponentType");
        abstractC35951xM145847a = aVar2.m145847a(genericComponentType);
        this.f134520c = abstractC35951xM145847a;
        this.f134521d = C35381h0.m142535J();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.AbstractC35951x
    @NotNull
    /* renamed from: O */
    public Type mo145815O() {
        return this.f134519b;
    }

    @Override // h60.InterfaceC33567f
    @NotNull
    /* renamed from: P, reason: merged with bridge method [inline-methods] */
    public AbstractC35951x mo135848h() {
        return this.f134520c;
    }

    @Override // h60.InterfaceC33564d
    @NotNull
    public Collection<InterfaceC33558a> getAnnotations() {
        return this.f134521d;
    }

    @Override // h60.InterfaceC33564d
    /* renamed from: v */
    public boolean mo135847v() {
        return this.f134522e;
    }
}
