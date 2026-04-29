package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import h60.InterfaceC33558a;
import h60.InterfaceC33570i;
import h60.InterfaceC33571j;
import h60.InterfaceC33585x;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C35381h0;
import kotlin.collections.C35384i0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.AbstractC35951x;
import kotlin.reflect.jvm.internal.impl.name.C36203c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@InterfaceC35673t0({"SMAP\nReflectJavaClassifierType.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReflectJavaClassifierType.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaClassifierType\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,64:1\n1#2:65\n1549#3:66\n1620#3,3:67\n*S KotlinDebug\n*F\n+ 1 ReflectJavaClassifierType.kt\norg/jetbrains/kotlin/descriptors/runtime/structure/ReflectJavaClassifierType\n*L\n50#1:66\n50#1:67,3\n*E\n"})
/* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C35939l extends AbstractC35951x implements InterfaceC33571j {

    /* renamed from: b */
    @NotNull
    public final Type f134524b;

    /* renamed from: c */
    @NotNull
    public final InterfaceC33570i f134525c;

    @Override // h60.InterfaceC33564d
    /* renamed from: v */
    public boolean mo135847v() {
        return false;
    }

    public C35939l(@NotNull Type reflectType) {
        InterfaceC33570i reflectJavaClass;
        C35645f0.m144276p(reflectType, "reflectType");
        this.f134524b = reflectType;
        Type typeMo145815O = mo145815O();
        if (typeMo145815O instanceof Class) {
            reflectJavaClass = new ReflectJavaClass((Class) typeMo145815O);
        } else if (typeMo145815O instanceof TypeVariable) {
            reflectJavaClass = new C35952y((TypeVariable) typeMo145815O);
        } else {
            if (!(typeMo145815O instanceof ParameterizedType)) {
                throw new IllegalStateException("Not a classifier type (" + typeMo145815O.getClass() + "): " + typeMo145815O);
            }
            Type rawType = ((ParameterizedType) typeMo145815O).getRawType();
            C35645f0.m144274n(rawType, "null cannot be cast to non-null type java.lang.Class<*>");
            reflectJavaClass = new ReflectJavaClass((Class) rawType);
        }
        this.f134525c = reflectJavaClass;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.AbstractC35951x
    @NotNull
    /* renamed from: O */
    public Type mo145815O() {
        return this.f134524b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.AbstractC35951x, h60.InterfaceC33564d
    @Nullable
    /* renamed from: b */
    public InterfaceC33558a mo135846b(@NotNull C36203c fqName) {
        C35645f0.m144276p(fqName, "fqName");
        return null;
    }

    @Override // h60.InterfaceC33571j
    @NotNull
    /* renamed from: n */
    public InterfaceC33570i mo135867n() {
        return this.f134525c;
    }

    @Override // h60.InterfaceC33571j
    @NotNull
    /* renamed from: y */
    public String mo135870y() {
        throw new UnsupportedOperationException("Type not found: " + mo145815O());
    }

    @Override // h60.InterfaceC33571j
    /* renamed from: G */
    public boolean mo135866G() {
        boolean z11;
        Type typeMo145815O = mo145815O();
        if (typeMo145815O instanceof Class) {
            TypeVariable[] typeParameters = ((Class) typeMo145815O).getTypeParameters();
            C35645f0.m144275o(typeParameters, "getTypeParameters()");
            if (typeParameters.length == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!z11) {
                return true;
            }
        }
        return false;
    }

    @Override // h60.InterfaceC33564d
    @NotNull
    public Collection<InterfaceC33558a> getAnnotations() {
        return C35381h0.m142535J();
    }

    @Override // h60.InterfaceC33571j
    @NotNull
    /* renamed from: r */
    public List<InterfaceC33585x> mo135868r() {
        List<Type> listM145795d = ReflectClassUtilKt.m145795d(mo145815O());
        AbstractC35951x.a aVar = AbstractC35951x.f134536a;
        ArrayList arrayList = new ArrayList(C35384i0.m142570d0(listM145795d, 10));
        Iterator<T> it = listM145795d.iterator();
        while (it.hasNext()) {
            arrayList.add(aVar.m145847a((Type) it.next()));
        }
        return arrayList;
    }

    @Override // h60.InterfaceC33571j
    @NotNull
    /* renamed from: w */
    public String mo135869w() {
        return mo145815O().toString();
    }
}
